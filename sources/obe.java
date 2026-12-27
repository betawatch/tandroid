// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class obe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sbe b;

    public /* synthetic */ obe(sbe sbeVar, byte b) {
        this.a = b;
        this.b = sbeVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        an.h3(new obe(r3, 3));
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
        sbe sbeVar = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = sbeVar.b;
                while (i < arrayList.size()) {
                    if (((rbe) arrayList.get(i)).a() <= 0) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                sbeVar.d();
                return;
            case 1:
                SQLiteDatabase sQLiteDatabase = ms7.b0(sbeVar.a).b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM unconfirmed_auth WHERE 1").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO unconfirmed_auth VALUES(?)");
                        ArrayList arrayList2 = sbeVar.b;
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            rbe rbeVar = (rbe) obj;
                            sQLitePreparedStatement.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(rbeVar.getObjectSize());
                            rbeVar.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.step();
                        }
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        break;
                    }
                } finally {
                }
            case 2:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                sbe sbeVar2 = this.b;
                int i2 = sbeVar2.a;
                SQLiteDatabase sQLiteDatabase2 = ms7.b0(i2).b;
                try {
                    try {
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data FROM unconfirmed_auth", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                try {
                                    rbe rbeVar2 = new rbe(sbeVar2, byteBufferValue);
                                    long j = rbeVar2.c;
                                    arrayList5.add(rbeVar2);
                                    hashSet.add(Long.valueOf(rbeVar2.b));
                                    if (rbeVar2.a && !arrayList4.contains(Long.valueOf(j))) {
                                        arrayList4.add(Long.valueOf(j));
                                    }
                                } catch (Exception e2) {
                                    lk4.g(e2, true);
                                }
                            }
                        }
                        ms7.b0(i2).n0(arrayList4, arrayList3, false);
                    } catch (Exception e3) {
                        lk4.g(e3, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    an.h3(new nab(sbeVar2, arrayList3, hashSet, arrayList5, (byte) 22));
                    return;
                } finally {
                }
            default:
                sbeVar.g = false;
                return;
        }
    }
}
