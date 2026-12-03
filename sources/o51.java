// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o51 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q51 b;

    public /* synthetic */ o51(q51 q51Var, byte b) {
        this.a = b;
        this.b = q51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final q51 q51Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                pl.e3(new Runnable() { // from class: n51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        q51 q51Var2 = q51Var;
                        switch (b3) {
                            case 0:
                                int i = q51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    q51Var2.b.add(tL_businessChatLink);
                                    es7.f(i).k(es7.J1, new Object[0]);
                                    es7.f(i).k(es7.K1, tL_businessChatLink);
                                    q51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = q51Var2.b;
                                int i2 = q51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ah7.s1(i2).k4(businesschatlinks.users, false);
                                    ah7.s1(i2).d4(businesschatlinks.chats, false);
                                    pj7.a0(i2).o1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    es7.f(i2).k(es7.J1, new Object[0]);
                                    q51Var2.f();
                                } else {
                                    ve4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                q51Var2.c = false;
                                q51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pl.e3(new Runnable() { // from class: n51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        q51 q51Var2 = q51Var;
                        switch (b32) {
                            case 0:
                                int i = q51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    q51Var2.b.add(tL_businessChatLink);
                                    es7.f(i).k(es7.J1, new Object[0]);
                                    es7.f(i).k(es7.K1, tL_businessChatLink);
                                    q51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = q51Var2.b;
                                int i2 = q51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ah7.s1(i2).k4(businesschatlinks.users, false);
                                    ah7.s1(i2).d4(businesschatlinks.chats, false);
                                    pj7.a0(i2).o1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    es7.f(i2).k(es7.J1, new Object[0]);
                                    q51Var2.f();
                                } else {
                                    ve4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                q51Var2.c = false;
                                q51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
