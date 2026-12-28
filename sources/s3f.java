// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class s3f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3f b;

    public /* synthetic */ s3f(w3f w3fVar, byte b) {
        this.a = b;
        this.b = w3fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        nm.h3(new s3f(r3, 3));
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
        w3f w3fVar = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = w3fVar.b;
                while (i < arrayList.size()) {
                    if (((v3f) arrayList.get(i)).a() <= 0) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                w3fVar.d();
                return;
            case 1:
                SQLiteDatabase sQLiteDatabase = xl7.b0(w3fVar.a).b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM unconfirmed_auth WHERE 1").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO unconfirmed_auth VALUES(?)");
                        ArrayList arrayList2 = w3fVar.b;
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            v3f v3fVar = (v3f) obj;
                            sQLitePreparedStatement.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(v3fVar.getObjectSize());
                            v3fVar.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.step();
                        }
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        break;
                    }
                } finally {
                }
            case 2:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                w3f w3fVar2 = this.b;
                int i2 = w3fVar2.a;
                SQLiteDatabase sQLiteDatabase2 = xl7.b0(i2).b;
                try {
                    try {
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data FROM unconfirmed_auth", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                try {
                                    v3f v3fVar2 = new v3f(w3fVar2, byteBufferValue);
                                    long j = v3fVar2.c;
                                    arrayList5.add(v3fVar2);
                                    hashSet.add(Long.valueOf(v3fVar2.b));
                                    if (v3fVar2.a && !arrayList4.contains(Long.valueOf(j))) {
                                        arrayList4.add(Long.valueOf(j));
                                    }
                                } catch (Exception e2) {
                                    tg4.g(e2, true);
                                }
                            }
                        }
                        xl7.b0(i2).n0(arrayList4, arrayList3, false);
                    } catch (Exception e3) {
                        tg4.g(e3, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    nm.h3(new k0b(w3fVar2, arrayList3, hashSet, arrayList5, (byte) 22));
                    return;
                } finally {
                }
            default:
                w3fVar.g = false;
                return;
        }
    }
}
