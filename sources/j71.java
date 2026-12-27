// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j71 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l71 b;

    public /* synthetic */ j71(l71 l71Var, byte b) {
        this.a = b;
        this.b = l71Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final l71 l71Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                an.h3(new Runnable() { // from class: i71
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        l71 l71Var2 = l71Var;
                        switch (b3) {
                            case 0:
                                int i = l71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    l71Var2.b.add(tL_businessChatLink);
                                    e38.f(i).k(128, new Object[0]);
                                    e38.f(i).k(e38.M1, tL_businessChatLink);
                                    l71Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = l71Var2.b;
                                int i2 = l71Var2.a;
                                if (tLObject2 instanceof vgc) {
                                    vgc vgcVar = (vgc) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(vgcVar.links);
                                    kq7.w1(i2).q4(vgcVar.users, false);
                                    kq7.w1(i2).j4(vgcVar.chats, false);
                                    at7.b0(i2).r1(vgcVar.users, vgcVar.chats, true, true);
                                    e38.f(i2).k(128, new Object[0]);
                                    l71Var2.f();
                                } else {
                                    mk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                l71Var2.c = false;
                                l71Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                an.h3(new Runnable() { // from class: i71
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        l71 l71Var2 = l71Var;
                        switch (b32) {
                            case 0:
                                int i = l71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    l71Var2.b.add(tL_businessChatLink);
                                    e38.f(i).k(128, new Object[0]);
                                    e38.f(i).k(e38.M1, tL_businessChatLink);
                                    l71Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = l71Var2.b;
                                int i2 = l71Var2.a;
                                if (tLObject2 instanceof vgc) {
                                    vgc vgcVar = (vgc) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(vgcVar.links);
                                    kq7.w1(i2).q4(vgcVar.users, false);
                                    kq7.w1(i2).j4(vgcVar.chats, false);
                                    at7.b0(i2).r1(vgcVar.users, vgcVar.chats, true, true);
                                    e38.f(i2).k(128, new Object[0]);
                                    l71Var2.f();
                                } else {
                                    mk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                l71Var2.c = false;
                                l71Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
