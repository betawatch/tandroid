// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ic7 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;

    public /* synthetic */ ic7(ah7 ah7Var, byte b) {
        this.a = b;
        this.b = ah7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new rc7(ah7Var, (TL_account.TL_webBrowserSettings) obj2, objArr == true ? 1 : 0));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    ah7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    ah7Var.Z3(updates, false);
                }
                pl.e3(new oe7(ah7Var, objArr2 == true ? 1 : 0));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    ah7Var.Z3(updates2, false);
                }
                pl.e3(new oe7(ah7Var, (byte) 2));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    ah7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    ah7Var.o5 = emojiGameInfo;
                }
                ArrayList arrayList = ah7Var.n5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((qic) obj3).a(Boolean.valueOf(ah7Var.o5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                ah7Var.n5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    ah7Var.Z3(updates3, false);
                    break;
                }
                break;
        }
    }
}
