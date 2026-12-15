// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class se7 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;

    public /* synthetic */ se7(mj7 mj7Var, byte b) {
        this.a = b;
        this.b = mj7Var;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new df7(mj7Var, (TL_account.TL_webBrowserSettings) obj2, (byte) 1));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    mj7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    mj7Var.Z3(updates, false);
                }
                bm.f3(new ye7(mj7Var, (byte) 29));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    mj7Var.Z3(updates2, false);
                }
                bm.f3(new yg7(mj7Var, (byte) 2));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    mj7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    mj7Var.q5 = emojiGameInfo;
                }
                ArrayList arrayList = mj7Var.p5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((zmc) obj3).a(Boolean.valueOf(mj7Var.q5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                mj7Var.p5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    mj7Var.Z3(updates3, false);
                    break;
                }
                break;
        }
    }
}
