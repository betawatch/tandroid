// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q41 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s41 b;

    public /* synthetic */ q41(s41 s41Var, byte b) {
        this.a = b;
        this.b = s41Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final s41 s41Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                hl.d3(new Runnable() { // from class: p41
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        s41 s41Var2 = s41Var;
                        switch (b3) {
                            case 0:
                                int i = s41Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    s41Var2.b.add(tL_businessChatLink);
                                    lq7.f(i).k(lq7.J1, new Object[0]);
                                    lq7.f(i).k(lq7.K1, tL_businessChatLink);
                                    s41Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = s41Var2.b;
                                int i2 = s41Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ef7.s1(i2).j4(businesschatlinks.users, false);
                                    ef7.s1(i2).c4(businesschatlinks.chats, false);
                                    uh7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    lq7.f(i2).k(lq7.J1, new Object[0]);
                                    s41Var2.f();
                                } else {
                                    ed4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                s41Var2.c = false;
                                s41Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                hl.d3(new Runnable() { // from class: p41
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        s41 s41Var2 = s41Var;
                        switch (b32) {
                            case 0:
                                int i = s41Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    s41Var2.b.add(tL_businessChatLink);
                                    lq7.f(i).k(lq7.J1, new Object[0]);
                                    lq7.f(i).k(lq7.K1, tL_businessChatLink);
                                    s41Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = s41Var2.b;
                                int i2 = s41Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ef7.s1(i2).j4(businesschatlinks.users, false);
                                    ef7.s1(i2).c4(businesschatlinks.chats, false);
                                    uh7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    lq7.f(i2).k(lq7.J1, new Object[0]);
                                    s41Var2.f();
                                } else {
                                    ed4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                s41Var2.c = false;
                                s41Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
