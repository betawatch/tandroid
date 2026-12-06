// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ig7 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;

    public /* synthetic */ ig7(qh7 qh7Var, byte b) {
        this.a = b;
        this.b = qh7Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (qh7Var.b5 != messages_availableeffects) {
                    qh7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        jm.g(qh7Var.currentAccount).f(qh7Var.b5.documents);
                    }
                    qh7Var.getNotificationCenter().k(yt7.x3, new Object[0]);
                }
                qh7Var.a5 = false;
                break;
            case 1:
                ul.e3(new od7(qh7Var, (TLRPC.TL_help_appConfig) obj, (byte) 2));
                break;
            default:
                ul.e3(new id7(qh7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                break;
        }
    }
}
