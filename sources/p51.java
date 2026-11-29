// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p51 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r51 b;

    public /* synthetic */ p51(r51 r51Var, byte b) {
        this.a = b;
        this.b = r51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final r51 r51Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                hm.c3(new Runnable() { // from class: o51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        r51 r51Var2 = r51Var;
                        switch (b3) {
                            case 0:
                                int i = r51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    r51Var2.b.add(tL_businessChatLink);
                                    op7.f(i).k(op7.J1, new Object[0]);
                                    op7.f(i).k(op7.K1, tL_businessChatLink);
                                    r51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = r51Var2.b;
                                int i2 = r51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ye7.t1(i2).k4(businesschatlinks.users, false);
                                    ye7.t1(i2).d4(businesschatlinks.chats, false);
                                    nh7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    op7.f(i2).k(op7.J1, new Object[0]);
                                    r51Var2.f();
                                } else {
                                    fd4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                r51Var2.c = false;
                                r51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                hm.c3(new Runnable() { // from class: o51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        r51 r51Var2 = r51Var;
                        switch (b32) {
                            case 0:
                                int i = r51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    r51Var2.b.add(tL_businessChatLink);
                                    op7.f(i).k(op7.J1, new Object[0]);
                                    op7.f(i).k(op7.K1, tL_businessChatLink);
                                    r51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = r51Var2.b;
                                int i2 = r51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ye7.t1(i2).k4(businesschatlinks.users, false);
                                    ye7.t1(i2).d4(businesschatlinks.chats, false);
                                    nh7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    op7.f(i2).k(op7.J1, new Object[0]);
                                    r51Var2.f();
                                } else {
                                    fd4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                r51Var2.c = false;
                                r51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
