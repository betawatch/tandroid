// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class m97 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;

    public /* synthetic */ m97(ce7 ce7Var, byte b) {
        this.a = b;
        this.b = ce7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        Object[] objArr = 0;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new v97(ce7Var, (TL_account.TL_webBrowserSettings) obj2, b2));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    ce7Var.e5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ce7Var.Y3(updates, false);
                }
                gl.d3(new xb7(ce7Var, b2));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    ce7Var.Y3(updates2, false);
                }
                gl.d3(new xb7(ce7Var, objArr == true ? 1 : 0));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    ce7Var.e5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    ce7Var.m5 = emojiGameInfo;
                }
                ArrayList arrayList = ce7Var.l5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((gfc) obj3).a(Boolean.valueOf(ce7Var.m5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                ce7Var.l5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    ce7Var.Y3(updates3, false);
                    break;
                }
                break;
        }
    }
}
