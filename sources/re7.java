// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class re7 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;

    public /* synthetic */ re7(lj7 lj7Var, byte b) {
        this.a = b;
        this.b = lj7Var;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new cf7(lj7Var, (TL_account.TL_webBrowserSettings) obj2, (byte) 1));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    lj7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    lj7Var.Z3(updates, false);
                }
                bm.f3(new xe7(lj7Var, (byte) 29));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    lj7Var.Z3(updates2, false);
                }
                bm.f3(new xg7(lj7Var, (byte) 2));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    lj7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    lj7Var.q5 = emojiGameInfo;
                }
                ArrayList arrayList = lj7Var.p5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((xmc) obj3).a(Boolean.valueOf(lj7Var.q5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                lj7Var.p5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    lj7Var.Z3(updates3, false);
                    break;
                }
                break;
        }
    }
}
