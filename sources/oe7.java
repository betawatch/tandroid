// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe7 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;

    public /* synthetic */ oe7(ij7 ij7Var, byte b) {
        this.a = b;
        this.b = ij7Var;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ze7(ij7Var, (TL_account.TL_webBrowserSettings) obj2, (byte) 1));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    ij7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ij7Var.Z3(updates, false);
                }
                bm.f3(new ue7(ij7Var, (byte) 29));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    ij7Var.Z3(updates2, false);
                }
                bm.f3(new ug7(ij7Var, (byte) 2));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    ij7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    ij7Var.q5 = emojiGameInfo;
                }
                ArrayList arrayList = ij7Var.p5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((qmc) obj3).a(Boolean.valueOf(ij7Var.q5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                ij7Var.p5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    ij7Var.Z3(updates3, false);
                    break;
                }
                break;
        }
    }
}
