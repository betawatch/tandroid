// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class pb7 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;

    public /* synthetic */ pb7(fg7 fg7Var, byte b) {
        this.a = b;
        this.b = fg7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        Object[] objArr = 0;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new yb7(fg7Var, (TL_account.TL_webBrowserSettings) obj2, b2));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    fg7Var.e5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    fg7Var.Y3(updates, false);
                }
                gl.d3(new ae7(fg7Var, b2));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    fg7Var.Y3(updates2, false);
                }
                gl.d3(new ae7(fg7Var, objArr == true ? 1 : 0));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    fg7Var.e5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    fg7Var.m5 = emojiGameInfo;
                }
                ArrayList arrayList = fg7Var.l5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((shc) obj3).a(Boolean.valueOf(fg7Var.m5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                fg7Var.l5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    fg7Var.Y3(updates3, false);
                    break;
                }
                break;
        }
    }
}
