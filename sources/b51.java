// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b51 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d51 b;

    public /* synthetic */ b51(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d51 d51Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: a51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        d51 d51Var2 = d51Var;
                        switch (b3) {
                            case 0:
                                int i = d51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    d51Var2.b.add(tL_businessChatLink);
                                    or7.f(i).k(or7.J1, new Object[0]);
                                    or7.f(i).k(or7.K1, tL_businessChatLink);
                                    d51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = d51Var2.b;
                                int i2 = d51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    fg7.s1(i2).j4(businesschatlinks.users, false);
                                    fg7.s1(i2).c4(businesschatlinks.chats, false);
                                    vi7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    or7.f(i2).k(or7.J1, new Object[0]);
                                    d51Var2.f();
                                } else {
                                    zd4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                d51Var2.c = false;
                                d51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: a51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        d51 d51Var2 = d51Var;
                        switch (b32) {
                            case 0:
                                int i = d51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    d51Var2.b.add(tL_businessChatLink);
                                    or7.f(i).k(or7.J1, new Object[0]);
                                    or7.f(i).k(or7.K1, tL_businessChatLink);
                                    d51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = d51Var2.b;
                                int i2 = d51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    fg7.s1(i2).j4(businesschatlinks.users, false);
                                    fg7.s1(i2).c4(businesschatlinks.chats, false);
                                    vi7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    or7.f(i2).k(or7.J1, new Object[0]);
                                    d51Var2.f();
                                } else {
                                    zd4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                d51Var2.c = false;
                                d51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
