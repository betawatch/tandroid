// default package

import android.content.Context;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qh7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ qh7(lj7 lj7Var, long j, int i, int i2, long j2, boolean z, oo1 oo1Var) {
        this.b = lj7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = j2;
        this.g = z;
        this.h = oo1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 4;
        Object obj = this.h;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                lj7 lj7Var = (lj7) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                long j = this.c;
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                }
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j2 = this.f;
                    if (i > 0) {
                        lj7Var.W(j2, 0, this.d, this.e, this.g, inputPeer, 0L);
                    }
                    lj7Var.X3(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    zl7 messagesStorage = lj7Var.getMessagesStorage();
                    messagesStorage.a.b(new bl7(messagesStorage, j2, b2));
                    break;
                }
                break;
            case 1:
                lj7 lj7Var2 = (lj7) obj2;
                oo1 oo1Var = (oo1) obj;
                if (tL_error != null) {
                    bm.f3(new ca7(oo1Var, (byte) 4));
                    break;
                } else {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory2 = (TLRPC.TL_messages_affectedHistory) tLObject;
                    lj7Var2.X3(tL_messages_affectedHistory2.pts, -1, tL_messages_affectedHistory2.pts_count);
                    lj7Var2.getMessagesStorage().a.b(new yh7(lj7Var2, this.c, this.d, this.e, this.f, tL_messages_affectedHistory2, this.g, oo1Var));
                    break;
                }
            default:
                VoIPGroupNotification.lambda$request$1(this.d, this.c, this.f, this.e, this.g, (Context) obj2, (String) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ qh7(lj7 lj7Var, long j, long j2, int i, int i2, boolean z, TLRPC.InputPeer inputPeer) {
        this.b = lj7Var;
        this.c = j;
        this.f = j2;
        this.d = i;
        this.e = i2;
        this.g = z;
        this.h = inputPeer;
    }

    public /* synthetic */ qh7(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        this.d = i;
        this.c = j;
        this.f = j2;
        this.e = i2;
        this.g = z;
        this.b = context;
        this.h = str;
    }
}
