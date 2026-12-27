// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class m47 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q57 b;
    public final /* synthetic */ byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m47(q57 q57Var, int i, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 2;
        byte b2 = 7;
        switch (this.a) {
            case 0:
                q57 q57Var = this.b;
                Long[] lArr = q57Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b3 = this.c;
                lArr[b3] = valueOf;
                if (!(tLObject instanceof TL_account.TL_emojiStatusesNotModified)) {
                    if (tLObject instanceof TL_account.TL_emojiStatuses) {
                        TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) tLObject;
                        q57Var.H0[b3] = tL_emojiStatuses.hash;
                        q57Var.I0[b3] = tL_emojiStatuses.statuses;
                        q57Var.getMessagesStorage().a.b(new ck4(q57Var, b3, tL_emojiStatuses, b2));
                        an.h3(new p27(q57Var, b));
                        break;
                    }
                } else {
                    q57Var.L0[b3] = false;
                    break;
                }
                break;
            case 1:
                this.b.B1(this.c, tLObject instanceof enc ? ((enc) tLObject).gifs : null, true, 0, true);
                break;
            default:
                byte b4 = this.c;
                if (b4 == 3 || b4 == 7) {
                    if (tLObject instanceof qnc) {
                        r2 = ((qnc) tLObject).stickers;
                    }
                } else if (b4 == 2) {
                    if (tLObject instanceof wlc) {
                        r2 = ((wlc) tLObject).stickers;
                    }
                } else if (tLObject instanceof xmc) {
                    r2 = ((xmc) tLObject).stickers;
                }
                this.b.B1(b4, r2, false, 0, true);
                break;
        }
    }
}
