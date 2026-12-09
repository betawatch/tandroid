// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class hhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhc b;

    public /* synthetic */ hhc(lhc lhcVar, byte b) {
        this.a = b;
        this.b = lhcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        bm.f3(new hhc(r3, 3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00eb, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00df, code lost:
    
        r1.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00dd, code lost:
    
        if (r1 == null) goto L46;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r1 = null;
        SQLiteCursor sQLiteCursor = null;
        sQLitePreparedStatement = null;
        lhc lhcVar = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = lhcVar.b;
                while (i < arrayList.size()) {
                    if (((khc) arrayList.get(i)).a() <= 0) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                lhcVar.d();
                return;
            case 1:
                SQLiteDatabase sQLiteDatabase = ml7.a0(lhcVar.a).b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM unconfirmed_auth WHERE 1").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO unconfirmed_auth VALUES(?)");
                        ArrayList arrayList2 = lhcVar.b;
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            khc khcVar = (khc) obj;
                            sQLitePreparedStatement.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(khcVar.getObjectSize());
                            khcVar.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.step();
                        }
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        break;
                    }
                } finally {
                }
            case 2:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                lhc lhcVar2 = this.b;
                int i2 = lhcVar2.a;
                SQLiteDatabase sQLiteDatabase2 = ml7.a0(i2).b;
                try {
                    try {
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data FROM unconfirmed_auth", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                try {
                                    khc khcVar2 = new khc(lhcVar2, byteBufferValue);
                                    long j = khcVar2.c;
                                    arrayList5.add(khcVar2);
                                    hashSet.add(Long.valueOf(khcVar2.b));
                                    if (khcVar2.a && !arrayList4.contains(Long.valueOf(j))) {
                                        arrayList4.add(Long.valueOf(j));
                                    }
                                } catch (Exception e2) {
                                    mf4.g(e2, true);
                                }
                            }
                        }
                        ml7.a0(i2).m0(arrayList4, arrayList3, false);
                    } catch (Exception e3) {
                        mf4.g(e3, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    bm.f3(new x0b(lhcVar2, arrayList3, hashSet, arrayList5, (byte) 21));
                    return;
                } finally {
                }
            default:
                lhcVar.g = false;
                return;
        }
    }
}
