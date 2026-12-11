// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv1 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ dv1(rv1 rv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = rv1Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        rv1 rv1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(rv1Var.a).Q(R.raw.contact_check, 36, jh6.a0(null, null, 2131742313, chat.title)).k(true);
                break;
            case 1:
                rv1Var.l(chat);
                break;
            case 2:
                rv1Var.a(chat);
                break;
            default:
                rv1Var.a.Ba(chat);
                break;
        }
    }
}
