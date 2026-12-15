// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ue7 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;

    public /* synthetic */ ue7(oj7 oj7Var, byte b) {
        this.a = b;
        this.b = oj7Var;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ff7(oj7Var, (TL_account.TL_webBrowserSettings) obj2, (byte) 1));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    oj7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    oj7Var.Z3(updates, false);
                }
                bm.f3(new af7(oj7Var, (byte) 29));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    oj7Var.Z3(updates2, false);
                }
                bm.f3(new ah7(oj7Var, (byte) 2));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    oj7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    oj7Var.q5 = emojiGameInfo;
                }
                ArrayList arrayList = oj7Var.p5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((cnc) obj3).a(Boolean.valueOf(oj7Var.q5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                oj7Var.p5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    oj7Var.Z3(updates3, false);
                    break;
                }
                break;
        }
    }
}
