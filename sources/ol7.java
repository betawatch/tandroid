// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ol7 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;

    public /* synthetic */ ol7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                an.h3(new wl7(kq7Var, (TL_account.TL_webBrowserSettings) obj2, (byte) 1));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    kq7Var.l5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    kq7Var.f4(updates, false);
                }
                an.h3(new xn7(kq7Var, objArr == true ? 1 : 0));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    kq7Var.f4(updates2, false);
                }
                an.h3(new xn7(kq7Var, (byte) 2));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    kq7Var.l5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    kq7Var.u5 = emojiGameInfo;
                }
                ArrayList arrayList = kq7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((qhe) obj3).a(Boolean.valueOf(kq7Var.u5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                kq7Var.t5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    kq7Var.f4(updates3, false);
                    break;
                }
                break;
        }
    }
}
