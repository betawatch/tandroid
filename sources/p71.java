// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p71 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r71 b;

    public /* synthetic */ p71(r71 r71Var, byte b) {
        this.a = b;
        this.b = r71Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final r71 r71Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                cn.g3(new Runnable() { // from class: o71
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        r71 r71Var2 = r71Var;
                        switch (b3) {
                            case 0:
                                int i = r71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    r71Var2.b.add(tL_businessChatLink);
                                    j38.f(i).k(128, new Object[0]);
                                    j38.f(i).k(j38.M1, tL_businessChatLink);
                                    r71Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = r71Var2.b;
                                int i2 = r71Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    pq7.v1(i2).o4(businesschatlinks.users, false);
                                    pq7.v1(i2).h4(businesschatlinks.chats, false);
                                    et7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    j38.f(i2).k(128, new Object[0]);
                                    r71Var2.f();
                                } else {
                                    tk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                r71Var2.c = false;
                                r71Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                cn.g3(new Runnable() { // from class: o71
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        r71 r71Var2 = r71Var;
                        switch (b32) {
                            case 0:
                                int i = r71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    r71Var2.b.add(tL_businessChatLink);
                                    j38.f(i).k(128, new Object[0]);
                                    j38.f(i).k(j38.M1, tL_businessChatLink);
                                    r71Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = r71Var2.b;
                                int i2 = r71Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    pq7.v1(i2).o4(businesschatlinks.users, false);
                                    pq7.v1(i2).h4(businesschatlinks.chats, false);
                                    et7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    j38.f(i2).k(128, new Object[0]);
                                    r71Var2.f();
                                } else {
                                    tk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                r71Var2.c = false;
                                r71Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
