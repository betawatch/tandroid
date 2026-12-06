// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ngc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rgc b;

    public /* synthetic */ ngc(rgc rgcVar, byte b) {
        this.a = b;
        this.b = rgcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e2, code lost:
    
        ul.e3(new ngc(r3, 3));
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
        rgc rgcVar = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ArrayList arrayList = rgcVar.b;
                while (i < arrayList.size()) {
                    if (((qgc) arrayList.get(i)).a() <= 0) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                rgcVar.d();
                return;
            case 1:
                SQLiteDatabase sQLiteDatabase = gk7.a0(rgcVar.a).b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM unconfirmed_auth WHERE 1").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO unconfirmed_auth VALUES(?)");
                        ArrayList arrayList2 = rgcVar.b;
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            qgc qgcVar = (qgc) obj;
                            sQLitePreparedStatement.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(qgcVar.getObjectSize());
                            qgcVar.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.step();
                        }
                        break;
                    } catch (Exception e) {
                        if4.g(e, true);
                        break;
                    }
                } finally {
                }
            case 2:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                rgc rgcVar2 = this.b;
                int i2 = rgcVar2.a;
                SQLiteDatabase sQLiteDatabase2 = gk7.a0(i2).b;
                try {
                    try {
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data FROM unconfirmed_auth", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                try {
                                    qgc qgcVar2 = new qgc(rgcVar2, byteBufferValue);
                                    long j = qgcVar2.c;
                                    arrayList5.add(qgcVar2);
                                    hashSet.add(Long.valueOf(qgcVar2.b));
                                    if (qgcVar2.a && !arrayList4.contains(Long.valueOf(j))) {
                                        arrayList4.add(Long.valueOf(j));
                                    }
                                } catch (Exception e2) {
                                    if4.g(e2, true);
                                }
                            }
                        }
                        gk7.a0(i2).m0(arrayList4, arrayList3, false);
                    } catch (Exception e3) {
                        if4.g(e3, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    ul.e3(new zza(rgcVar2, arrayList3, hashSet, arrayList5, (byte) 21));
                    return;
                } finally {
                }
            default:
                rgcVar.g = false;
                return;
        }
    }
}
