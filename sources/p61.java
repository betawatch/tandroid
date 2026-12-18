// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p61 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r61 b;

    public /* synthetic */ p61(r61 r61Var, byte b) {
        this.a = b;
        this.b = r61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final r61 r61Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                cm.f3(new Runnable() { // from class: o61
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        r61 r61Var2 = r61Var;
                        switch (b3) {
                            case 0:
                                int i = r61Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    r61Var2.b.add(tL_businessChatLink);
                                    v18.f(i).k(128, new Object[0]);
                                    v18.f(i).k(v18.M1, tL_businessChatLink);
                                    r61Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = r61Var2.b;
                                int i2 = r61Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ep7.s1(i2).k4(businesschatlinks.users, false);
                                    ep7.s1(i2).d4(businesschatlinks.chats, false);
                                    sr7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    v18.f(i2).k(128, new Object[0]);
                                    r61Var2.f();
                                } else {
                                    pj4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                r61Var2.c = false;
                                r61Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                cm.f3(new Runnable() { // from class: o61
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        r61 r61Var2 = r61Var;
                        switch (b32) {
                            case 0:
                                int i = r61Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    r61Var2.b.add(tL_businessChatLink);
                                    v18.f(i).k(128, new Object[0]);
                                    v18.f(i).k(v18.M1, tL_businessChatLink);
                                    r61Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = r61Var2.b;
                                int i2 = r61Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ep7.s1(i2).k4(businesschatlinks.users, false);
                                    ep7.s1(i2).d4(businesschatlinks.chats, false);
                                    sr7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    v18.f(i2).k(128, new Object[0]);
                                    r61Var2.f();
                                } else {
                                    pj4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                r61Var2.c = false;
                                r61Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
