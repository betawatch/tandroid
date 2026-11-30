// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oa7 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;

    public /* synthetic */ oa7(ef7 ef7Var, byte b) {
        this.a = b;
        this.b = ef7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        Object[] objArr = 0;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new xa7(ef7Var, (TL_account.TL_webBrowserSettings) obj2, b2));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    ef7Var.e5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ef7Var.Y3(updates, false);
                }
                hl.d3(new zc7(ef7Var, b2));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    ef7Var.Y3(updates2, false);
                }
                hl.d3(new zc7(ef7Var, objArr == true ? 1 : 0));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    ef7Var.e5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    ef7Var.m5 = emojiGameInfo;
                }
                ArrayList arrayList = ef7Var.l5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((ngc) obj3).a(Boolean.valueOf(ef7Var.m5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                ef7Var.l5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    ef7Var.Y3(updates3, false);
                    break;
                }
                break;
        }
    }
}
