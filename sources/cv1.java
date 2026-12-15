// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ cv1(qv1 qv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = qv1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        qv1 qv1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(qv1Var.a).Q(R.raw.contact_check, 36, hi6.a0(null, null, 2131742293, chat.title)).k(true);
                break;
            case 1:
                qv1Var.i(chat);
                break;
            case 2:
                qv1Var.a(chat);
                break;
            default:
                qv1Var.a.xa(chat);
                break;
        }
    }
}
