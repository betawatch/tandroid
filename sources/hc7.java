// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class hc7 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;

    public /* synthetic */ hc7(yg7 yg7Var, byte b) {
        this.a = b;
        this.b = yg7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        Object[] objArr = 0;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new qc7(yg7Var, (TL_account.TL_webBrowserSettings) obj2, b2));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    yg7Var.d5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    yg7Var.X3(updates, false);
                }
                ol.d3(new se7(yg7Var, b2));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    yg7Var.X3(updates2, false);
                }
                ol.d3(new se7(yg7Var, objArr == true ? 1 : 0));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    yg7Var.d5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    yg7Var.m5 = emojiGameInfo;
                }
                ArrayList arrayList = yg7Var.l5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((pic) obj3).a(Boolean.valueOf(yg7Var.m5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                yg7Var.l5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    yg7Var.X3(updates3, false);
                    break;
                }
                break;
        }
    }
}
