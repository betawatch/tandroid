// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class tbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xbc b;

    public /* synthetic */ tbc(xbc xbcVar, byte b) {
        this.a = b;
        this.b = xbcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        hm.c3(new tbc(r3, 3));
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
        xbc xbcVar = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = xbcVar.b;
                while (i < arrayList.size()) {
                    if (((wbc) arrayList.get(i)).a() <= 0) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                xbcVar.d();
                return;
            case 1:
                SQLiteDatabase sQLiteDatabase = nh7.a0(xbcVar.a).b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM unconfirmed_auth WHERE 1").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO unconfirmed_auth VALUES(?)");
                        ArrayList arrayList2 = xbcVar.b;
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            wbc wbcVar = (wbc) obj;
                            sQLitePreparedStatement.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(wbcVar.getObjectSize());
                            wbcVar.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.step();
                        }
                        break;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        break;
                    }
                } finally {
                }
            case 2:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                xbc xbcVar2 = this.b;
                int i2 = xbcVar2.a;
                SQLiteDatabase sQLiteDatabase2 = nh7.a0(i2).b;
                try {
                    try {
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data FROM unconfirmed_auth", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                try {
                                    wbc wbcVar2 = new wbc(xbcVar2, byteBufferValue);
                                    long j = wbcVar2.c;
                                    arrayList5.add(wbcVar2);
                                    hashSet.add(Long.valueOf(wbcVar2.b));
                                    if (wbcVar2.a && !arrayList4.contains(Long.valueOf(j))) {
                                        arrayList4.add(Long.valueOf(j));
                                    }
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                }
                            }
                        }
                        nh7.a0(i2).m0(arrayList4, arrayList3, false);
                    } catch (Exception e3) {
                        fd4.g(e3, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    hm.c3(new gwa((Object) xbcVar2, arrayList3, (Object) hashSet, (Object) arrayList5, (byte) 20));
                    return;
                } finally {
                }
            default:
                xbcVar.g = false;
                return;
        }
    }
}
