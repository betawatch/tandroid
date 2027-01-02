// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class k5f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5f b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ long f;

    public /* synthetic */ k5f(t5f t5fVar, long j, ArrayList arrayList, boolean z, long j2, byte b) {
        this.a = b;
        this.b = t5fVar;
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
                t5f t5fVar = this.b;
                t5fVar.getMessagesStorage().a.b(new k5f(t5fVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                long j = this.c;
                ArrayList arrayList3 = this.d;
                long j2 = this.f;
                t5f t5fVar2 = this.b;
                xj6 xj6Var = t5fVar2.e;
                try {
                    SQLiteDatabase sQLiteDatabase = t5fVar2.getMessagesStorage().b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT topic_id, top_message FROM topics WHERE did = " + j + " AND top_message IN (" + TextUtils.join(",", arrayList3) + ")", new Object[0]);
                    ArrayList arrayList4 = null;
                    while (queryFinalized.next()) {
                        try {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            yvb yvbVar = new yvb();
                            yvbVar.id = queryFinalized.intValue(0);
                            yvbVar.top_message = queryFinalized.intValue(1);
                            if (this.e) {
                                yvbVar.from_id = t5fVar2.getMessagesController().C1(yvbVar.id);
                            } else {
                                yvbVar.from_id = t5fVar2.getMessagesController().C1(t5fVar2.getUserConfig().e());
                            }
                            yvbVar.notify_settings = new imc();
                            arrayList4.add(yvbVar);
                        } catch (Exception e) {
                            e = e;
                            arrayList = arrayList4;
                            e.printStackTrace();
                            arrayList2 = arrayList;
                            t5fVar2.getMessagesStorage().O0(arrayList2, j);
                            if (arrayList2 == null) {
                                return;
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (arrayList4 != null) {
                        for (int i = 0; i < arrayList4.size(); i++) {
                            xvb xvbVar = (xvb) arrayList4.get(i);
                            SQLiteDatabase sQLiteDatabase2 = t5fVar2.getMessagesStorage().b;
                            Locale locale2 = Locale.US;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = " + j + " AND topic_id = " + xvbVar.id + " ORDER BY mid DESC LIMIT 1", new Object[0]);
                            if (queryFinalized2.next() && (byteBufferValue = queryFinalized2.byteBufferValue(1)) != null) {
                                a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                pvd.b(TLdeserialize, byteBufferValue, t5fVar2.getUserConfig().n);
                                byteBufferValue.reuse();
                                xj6Var.l(t5f.q(xvbVar.top_message, j2));
                                int i2 = TLdeserialize.id;
                                xvbVar.top_message = i2;
                                xvbVar.topMessage = TLdeserialize;
                                xvbVar.groupedMessages = null;
                                xj6Var.k(t5f.q(i2, j2), xvbVar);
                            }
                            queryFinalized2.dispose();
                        }
                        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                            SQLiteDatabase sQLiteDatabase3 = t5fVar2.getMessagesStorage().b;
                            Locale locale3 = Locale.US;
                            sQLiteDatabase3.executeFast("UPDATE topics SET top_message = " + ((xvb) arrayList4.get(i3)).top_message + " WHERE did = " + j + " AND topic_id = " + ((xvb) arrayList4.get(i3)).id).stepThis().dispose();
                        }
                    }
                    arrayList2 = arrayList4;
                } catch (Exception e2) {
                    e = e2;
                    arrayList = null;
                }
                t5fVar2.getMessagesStorage().O0(arrayList2, j);
                if (arrayList2 == null) {
                    pm.h3(new ft9(t5fVar2, arrayList2, j2, (byte) 13));
                    break;
                }
                break;
        }
    }
}
