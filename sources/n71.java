// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class n71 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p71 b;

    public /* synthetic */ n71(p71 p71Var, byte b) {
        this.a = b;
        this.b = p71Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p71 p71Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                cn.g3(new Runnable() { // from class: m71
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        p71 p71Var2 = p71Var;
                        switch (b3) {
                            case 0:
                                int i = p71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    p71Var2.b.add(tL_businessChatLink);
                                    v28.f(i).k(128, new Object[0]);
                                    v28.f(i).k(v28.M1, tL_businessChatLink);
                                    p71Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = p71Var2.b;
                                int i2 = p71Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    cq7.w1(i2).p4(businesschatlinks.users, false);
                                    cq7.w1(i2).i4(businesschatlinks.chats, false);
                                    qs7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    v28.f(i2).k(128, new Object[0]);
                                    p71Var2.f();
                                } else {
                                    rk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                p71Var2.c = false;
                                p71Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                cn.g3(new Runnable() { // from class: m71
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        p71 p71Var2 = p71Var;
                        switch (b32) {
                            case 0:
                                int i = p71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    p71Var2.b.add(tL_businessChatLink);
                                    v28.f(i).k(128, new Object[0]);
                                    v28.f(i).k(v28.M1, tL_businessChatLink);
                                    p71Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = p71Var2.b;
                                int i2 = p71Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    cq7.w1(i2).p4(businesschatlinks.users, false);
                                    cq7.w1(i2).i4(businesschatlinks.chats, false);
                                    qs7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    v28.f(i2).k(128, new Object[0]);
                                    p71Var2.f();
                                } else {
                                    rk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                p71Var2.c = false;
                                p71Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
