// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ic7 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;

    public /* synthetic */ ic7(zg7 zg7Var, byte b) {
        this.a = b;
        this.b = zg7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        Object[] objArr = 0;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new rc7(zg7Var, (TL_account.TL_webBrowserSettings) obj2, b2));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    zg7Var.d5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    zg7Var.X3(updates, false);
                }
                ol.d3(new te7(zg7Var, b2));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    zg7Var.X3(updates2, false);
                }
                ol.d3(new te7(zg7Var, objArr == true ? 1 : 0));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    zg7Var.d5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    zg7Var.m5 = emojiGameInfo;
                }
                ArrayList arrayList = zg7Var.l5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((qic) obj3).a(Boolean.valueOf(zg7Var.m5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                zg7Var.l5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    zg7Var.X3(updates3, false);
                    break;
                }
                break;
        }
    }
}
