// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class nsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsc b;

    public /* synthetic */ nsc(rsc rscVar, byte b) {
        this.a = b;
        this.b = rscVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        cn.g3(new nsc(r3, 3));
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
        rsc rscVar = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = rscVar.b;
                while (i < arrayList.size()) {
                    if (((qsc) arrayList.get(i)).a() <= 0) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                rscVar.d();
                return;
            case 1:
                SQLiteDatabase sQLiteDatabase = qs7.a0(rscVar.a).b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM unconfirmed_auth WHERE 1").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO unconfirmed_auth VALUES(?)");
                        ArrayList arrayList2 = rscVar.b;
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            qsc qscVar = (qsc) obj;
                            sQLitePreparedStatement.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(qscVar.getObjectSize());
                            qscVar.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.step();
                        }
                        break;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        break;
                    }
                } finally {
                }
            case 2:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                rsc rscVar2 = this.b;
                int i2 = rscVar2.a;
                SQLiteDatabase sQLiteDatabase2 = qs7.a0(i2).b;
                try {
                    try {
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data FROM unconfirmed_auth", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                try {
                                    qsc qscVar2 = new qsc(rscVar2, byteBufferValue);
                                    long j = qscVar2.c;
                                    arrayList5.add(qscVar2);
                                    hashSet.add(Long.valueOf(qscVar2.b));
                                    if (qscVar2.a && !arrayList4.contains(Long.valueOf(j))) {
                                        arrayList4.add(Long.valueOf(j));
                                    }
                                } catch (Exception e2) {
                                    rk4.g(e2, true);
                                }
                            }
                        }
                        qs7.a0(i2).m0(arrayList4, arrayList3, false);
                    } catch (Exception e3) {
                        rk4.g(e3, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    cn.g3(new bab(rscVar2, arrayList3, hashSet, arrayList5, (byte) 23));
                    return;
                } finally {
                }
            default:
                rscVar.g = false;
                return;
        }
    }
}
