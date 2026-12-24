// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class nlc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlc b;

    public /* synthetic */ nlc(rlc rlcVar, byte b) {
        this.a = b;
        this.b = rlcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        bm.g3(new nlc(r3, 3));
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
        rlc rlcVar = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = rlcVar.b;
                while (i < arrayList.size()) {
                    if (((qlc) arrayList.get(i)).a() <= 0) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                rlcVar.d();
                return;
            case 1:
                SQLiteDatabase sQLiteDatabase = en7.a0(rlcVar.a).b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM unconfirmed_auth WHERE 1").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO unconfirmed_auth VALUES(?)");
                        ArrayList arrayList2 = rlcVar.b;
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            qlc qlcVar = (qlc) obj;
                            sQLitePreparedStatement.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(qlcVar.getObjectSize());
                            qlcVar.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.step();
                        }
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        break;
                    }
                } finally {
                }
            case 2:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                rlc rlcVar2 = this.b;
                int i2 = rlcVar2.a;
                SQLiteDatabase sQLiteDatabase2 = en7.a0(i2).b;
                try {
                    try {
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data FROM unconfirmed_auth", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                try {
                                    qlc qlcVar2 = new qlc(rlcVar2, byteBufferValue);
                                    long j = qlcVar2.c;
                                    arrayList5.add(qlcVar2);
                                    hashSet.add(Long.valueOf(qlcVar2.b));
                                    if (qlcVar2.a && !arrayList4.contains(Long.valueOf(j))) {
                                        arrayList4.add(Long.valueOf(j));
                                    }
                                } catch (Exception e2) {
                                    zf4.g(e2, true);
                                }
                            }
                        }
                        en7.a0(i2).m0(arrayList4, arrayList3, false);
                    } catch (Exception e3) {
                        zf4.g(e3, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    bm.g3(new x3b(rlcVar2, arrayList3, hashSet, arrayList5, (byte) 22));
                    return;
                } finally {
                }
            default:
                rlcVar.g = false;
                return;
        }
    }
}
