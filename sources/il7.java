// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class il7 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;

    public /* synthetic */ il7(cq7 cq7Var, byte b) {
        this.a = b;
        this.b = cq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new bm7(cq7Var, (TL_account.TL_webBrowserSettings) obj2, objArr == true ? 1 : 0));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    cq7Var.k5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    cq7Var.e4(updates, false);
                }
                cn.g3(new on7(cq7Var, objArr2 == true ? 1 : 0));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    cq7Var.e4(updates2, false);
                }
                cn.g3(new on7(cq7Var, (byte) 2));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    cq7Var.k5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    cq7Var.u5 = emojiGameInfo;
                }
                ArrayList arrayList = cq7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((cxc) obj3).a(Boolean.valueOf(cq7Var.u5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                cq7Var.t5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    cq7Var.e4(updates3, false);
                    break;
                }
                break;
        }
    }
}
