// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n51 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p51 b;

    public /* synthetic */ n51(p51 p51Var, byte b) {
        this.a = b;
        this.b = p51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p51 p51Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                ol.d3(new Runnable() { // from class: m51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        p51 p51Var2 = p51Var;
                        switch (b3) {
                            case 0:
                                int i = p51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    p51Var2.b.add(tL_businessChatLink);
                                    es7.f(i).k(es7.J1, new Object[0]);
                                    es7.f(i).k(es7.K1, tL_businessChatLink);
                                    p51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = p51Var2.b;
                                int i2 = p51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    zg7.s1(i2).i4(businesschatlinks.users, false);
                                    zg7.s1(i2).b4(businesschatlinks.chats, false);
                                    pj7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    es7.f(i2).k(es7.J1, new Object[0]);
                                    p51Var2.f();
                                } else {
                                    ve4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                p51Var2.c = false;
                                p51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                ol.d3(new Runnable() { // from class: m51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        p51 p51Var2 = p51Var;
                        switch (b32) {
                            case 0:
                                int i = p51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    p51Var2.b.add(tL_businessChatLink);
                                    es7.f(i).k(es7.J1, new Object[0]);
                                    es7.f(i).k(es7.K1, tL_businessChatLink);
                                    p51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = p51Var2.b;
                                int i2 = p51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    zg7.s1(i2).i4(businesschatlinks.users, false);
                                    zg7.s1(i2).b4(businesschatlinks.chats, false);
                                    pj7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    es7.f(i2).k(es7.J1, new Object[0]);
                                    p51Var2.f();
                                } else {
                                    ve4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                p51Var2.c = false;
                                p51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
