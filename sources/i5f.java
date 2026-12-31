// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class i5f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5f b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;

    public /* synthetic */ i5f(r5f r5fVar, long j, ArrayList arrayList, boolean z, long j2, byte b) {
        this.a = b;
        this.b = r5fVar;
        this.c = j;
        this.d = arrayList;
        this.e = z;
        this.f = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0173  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        NativeByteBuffer byteBufferValue;
        switch (this.a) {
            case 0:
                r5f r5fVar = this.b;
                r5fVar.getMessagesStorage().a.b(new i5f(r5fVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                long j = this.c;
                ArrayList arrayList3 = this.d;
                long j2 = this.f;
                r5f r5fVar2 = this.b;
                bm6 bm6Var = r5fVar2.e;
                try {
                    SQLiteDatabase sQLiteDatabase = r5fVar2.getMessagesStorage().b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT topic_id, top_message FROM topics WHERE did = " + j + " AND top_message IN (" + TextUtils.join(",", arrayList3) + ")", new Object[0]);
                    ArrayList arrayList4 = null;
                    while (queryFinalized.next()) {
                        try {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            gyb gybVar = new gyb();
                            gybVar.id = queryFinalized.intValue(0);
                            gybVar.top_message = queryFinalized.intValue(1);
                            if (this.e) {
                                gybVar.from_id = r5fVar2.getMessagesController().C1(gybVar.id);
                            } else {
                                gybVar.from_id = r5fVar2.getMessagesController().C1(r5fVar2.getUserConfig().e());
                            }
                            gybVar.notify_settings = new lnc();
                            arrayList4.add(gybVar);
                        } catch (Exception e) {
                            e = e;
                            arrayList = arrayList4;
                            e.printStackTrace();
                            arrayList2 = arrayList;
                            r5fVar2.getMessagesStorage().O0(arrayList2, j);
                            if (arrayList2 == null) {
                                return;
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (arrayList4 != null) {
                        for (int i = 0; i < arrayList4.size(); i++) {
                            fyb fybVar = (fyb) arrayList4.get(i);
                            SQLiteDatabase sQLiteDatabase2 = r5fVar2.getMessagesStorage().b;
                            Locale locale2 = Locale.US;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = " + j + " AND topic_id = " + fybVar.id + " ORDER BY mid DESC LIMIT 1", new Object[0]);
                            if (queryFinalized2.next() && (byteBufferValue = queryFinalized2.byteBufferValue(1)) != null) {
                                fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                kvd.b(TLdeserialize, byteBufferValue, r5fVar2.getUserConfig().n);
                                byteBufferValue.reuse();
                                bm6Var.l(r5f.q(fybVar.top_message, j2));
                                int i2 = TLdeserialize.id;
                                fybVar.top_message = i2;
                                fybVar.topMessage = TLdeserialize;
                                fybVar.groupedMessages = null;
                                bm6Var.k(r5f.q(i2, j2), fybVar);
                            }
                            queryFinalized2.dispose();
                        }
                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                            SQLiteDatabase sQLiteDatabase3 = r5fVar2.getMessagesStorage().b;
                            Locale locale3 = Locale.US;
                            sQLiteDatabase3.executeFast("UPDATE topics SET top_message = " + ((fyb) arrayList4.get(i3)).top_message + " WHERE did = " + j + " AND topic_id = " + ((fyb) arrayList4.get(i3)).id).stepThis().dispose();
                        }
                    }
                    arrayList2 = arrayList4;
                } catch (Exception e2) {
                    e = e2;
                    arrayList = null;
                }
                r5fVar2.getMessagesStorage().O0(arrayList2, j);
                if (arrayList2 == null) {
                    pm.h3(new nx9(r5fVar2, arrayList2, j2, (byte) 13));
                    break;
                }
                break;
        }
    }
}
