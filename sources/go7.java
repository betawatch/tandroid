// default package

import android.content.Context;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class go7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ go7(cq7 cq7Var, long j, int i, int i2, long j2, boolean z, fq1 fq1Var) {
        this.b = cq7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = j2;
        this.g = z;
        this.h = fq1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                cq7 cq7Var = (cq7) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                long j = this.c;
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                }
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    int i = tL_messages_affectedHistory.offset;
                    long j2 = this.f;
                    if (i > 0) {
                        cq7Var.W(j2, 0, this.d, this.e, this.g, inputPeer, 0L);
                    }
                    cq7Var.c4(tL_messages_affectedHistory.pts, -1, tL_messages_affectedHistory.pts_count);
                    qs7 messagesStorage = cq7Var.getMessagesStorage();
                    messagesStorage.a.b(new tr7(messagesStorage, j2, (byte) 4));
                    break;
                }
                break;
            case 1:
                cq7 cq7Var2 = (cq7) obj2;
                fq1 fq1Var = (fq1) obj;
                if (tL_error != null) {
                    cn.g3(new r17(fq1Var, (byte) 12));
                    break;
                } else {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory2 = (TLRPC.TL_messages_affectedHistory) tLObject;
                    cq7Var2.c4(tL_messages_affectedHistory2.pts, -1, tL_messages_affectedHistory2.pts_count);
                    cq7Var2.getMessagesStorage().a.b(new qo7(cq7Var2, this.c, this.d, this.e, this.f, tL_messages_affectedHistory2, this.g, fq1Var));
                    break;
                }
            default:
                VoIPGroupNotification.lambda$request$1(this.d, this.c, this.f, this.e, this.g, (Context) obj2, (String) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ go7(cq7 cq7Var, long j, long j2, int i, int i2, boolean z, TLRPC.InputPeer inputPeer) {
        this.b = cq7Var;
        this.c = j;
        this.f = j2;
        this.d = i;
        this.e = i2;
        this.g = z;
        this.h = inputPeer;
    }

    public /* synthetic */ go7(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        this.d = i;
        this.c = j;
        this.f = j2;
        this.e = i2;
        this.g = z;
        this.b = context;
        this.h = str;
    }
}
