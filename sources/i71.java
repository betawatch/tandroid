// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i71 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k71 b;

    public /* synthetic */ i71(k71 k71Var, byte b) {
        this.a = b;
        this.b = k71Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final k71 k71Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                an.h3(new Runnable() { // from class: h71
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        k71 k71Var2 = k71Var;
                        switch (b3) {
                            case 0:
                                int i = k71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    k71Var2.b.add(tL_businessChatLink);
                                    q28.f(i).k(128, new Object[0]);
                                    q28.f(i).k(q28.M1, tL_businessChatLink);
                                    k71Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = k71Var2.b;
                                int i2 = k71Var2.a;
                                if (tLObject2 instanceof nfc) {
                                    nfc nfcVar = (nfc) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(nfcVar.links);
                                    wp7.w1(i2).q4(nfcVar.users, false);
                                    wp7.w1(i2).j4(nfcVar.chats, false);
                                    ms7.b0(i2).r1(nfcVar.users, nfcVar.chats, true, true);
                                    q28.f(i2).k(128, new Object[0]);
                                    k71Var2.f();
                                } else {
                                    lk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                k71Var2.c = false;
                                k71Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                an.h3(new Runnable() { // from class: h71
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        k71 k71Var2 = k71Var;
                        switch (b32) {
                            case 0:
                                int i = k71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    k71Var2.b.add(tL_businessChatLink);
                                    q28.f(i).k(128, new Object[0]);
                                    q28.f(i).k(q28.M1, tL_businessChatLink);
                                    k71Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = k71Var2.b;
                                int i2 = k71Var2.a;
                                if (tLObject2 instanceof nfc) {
                                    nfc nfcVar = (nfc) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(nfcVar.links);
                                    wp7.w1(i2).q4(nfcVar.users, false);
                                    wp7.w1(i2).j4(nfcVar.chats, false);
                                    ms7.b0(i2).r1(nfcVar.users, nfcVar.chats, true, true);
                                    q28.f(i2).k(128, new Object[0]);
                                    k71Var2.f();
                                } else {
                                    lk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                k71Var2.c = false;
                                k71Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
