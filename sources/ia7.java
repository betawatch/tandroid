// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ia7 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;

    public /* synthetic */ ia7(ye7 ye7Var, byte b) {
        this.a = b;
        this.b = ye7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        Object[] objArr = 0;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new ra7(ye7Var, (TL_account.TL_webBrowserSettings) obj2, b2));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    ye7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ye7Var.Z3(updates, false);
                }
                hm.c3(new tc7(ye7Var, b2));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    ye7Var.Z3(updates2, false);
                }
                hm.c3(new tc7(ye7Var, objArr == true ? 1 : 0));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    ye7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    ye7Var.n5 = emojiGameInfo;
                }
                ArrayList arrayList = ye7Var.m5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((rfc) obj3).a(Boolean.valueOf(ye7Var.n5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                ye7Var.m5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    ye7Var.Z3(updates3, false);
                    break;
                }
                break;
        }
    }
}
