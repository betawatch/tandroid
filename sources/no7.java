// default package

import android.content.Context;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class no7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ no7(kq7 kq7Var, long j, int i, int i2, long j2, boolean z, bq1 bq1Var) {
        this.b = kq7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = j2;
        this.g = z;
        this.h = bq1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                long j = this.c;
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                }
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j2 = this.f;
                    if (i > 0) {
                        kq7Var.W(j2, 0, this.d, this.e, this.g, inputPeer, 0L);
                    }
                    kq7Var.d4(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    at7 messagesStorage = kq7Var.getMessagesStorage();
                    messagesStorage.a.b(new bs7(messagesStorage, j2, (byte) 4));
                    break;
                }
                break;
            case 1:
                kq7 kq7Var2 = (kq7) obj2;
                bq1 bq1Var = (bq1) obj;
                if (tL_error != null) {
                    an.h3(new c57(bq1Var, (byte) 10));
                    break;
                } else {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory2 = (TLRPC.TL_messages_affectedHistory) tLObject;
                    kq7Var2.d4(tL_messages_affectedHistory2.pts, -1, tL_messages_affectedHistory2.pts_count);
                    kq7Var2.getMessagesStorage().a.b(new zo7(kq7Var2, this.c, this.d, this.e, this.f, tL_messages_affectedHistory2, this.g, bq1Var));
                    break;
                }
            default:
                VoIPGroupNotification.lambda$request$1(this.d, this.c, this.f, this.e, this.g, (Context) obj2, (String) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ no7(kq7 kq7Var, long j, long j2, int i, int i2, boolean z, TLRPC.InputPeer inputPeer) {
        this.b = kq7Var;
        this.c = j;
        this.f = j2;
        this.d = i;
        this.e = i2;
        this.g = z;
        this.h = inputPeer;
    }

    public /* synthetic */ no7(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        this.d = i;
        this.c = j;
        this.f = j2;
        this.e = i2;
        this.g = z;
        this.b = context;
        this.h = str;
    }
}
