// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class rc7 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;

    public /* synthetic */ rc7(kh7 kh7Var, byte b) {
        this.a = b;
        this.b = kh7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new zc7(kh7Var, (TL_account.TL_webBrowserSettings) obj2, objArr == true ? 1 : 0));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    kh7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    kh7Var.Z3(updates, false);
                }
                pl.e3(new ye7(kh7Var, (byte) 3));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    kh7Var.Z3(updates2, false);
                }
                pl.e3(new ye7(kh7Var, (byte) 2));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    kh7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    kh7Var.o5 = emojiGameInfo;
                }
                ArrayList arrayList = kh7Var.n5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((fkc) obj3).a(Boolean.valueOf(kh7Var.o5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                kh7Var.n5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    kh7Var.Z3(updates3, false);
                    break;
                }
                break;
        }
    }
}
