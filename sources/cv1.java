// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                h41.b0(qv1Var.a).Q(R.raw.contact_check, 36, fg6.a0(null, null, 2131742336, chat.title)).k(true);
                break;
            case 1:
                qv1Var.l(chat);
                break;
            case 2:
                qv1Var.a(chat);
                break;
            default:
                qv1Var.a.Aa(chat);
                break;
        }
    }
}
