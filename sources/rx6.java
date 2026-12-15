// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class rx6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rx6(sy6 sy6Var, int i, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 2;
        byte b2 = 7;
        switch (this.a) {
            case 0:
                sy6 sy6Var = this.b;
                Long[] lArr = sy6Var.G0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b3 = this.c;
                lArr[b3] = valueOf;
                if (!(tLObject instanceof TL_account.TL_emojiStatusesNotModified)) {
                    if (tLObject instanceof TL_account.TL_emojiStatuses) {
                        TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) tLObject;
                        sy6Var.E0[b3] = tL_emojiStatuses.hash;
                        sy6Var.F0[b3] = tL_emojiStatuses.statuses;
                        sy6Var.getMessagesStorage().a.b(new sf4(sy6Var, b3, tL_emojiStatuses, b2));
                        bm.f3(new rv6(sy6Var, b));
                        break;
                    }
                } else {
                    sy6Var.I0[b3] = false;
                    break;
                }
                break;
            case 1:
                this.b.A1(this.c, tLObject instanceof TLRPC.TL_messages_savedGifs ? ((TLRPC.TL_messages_savedGifs) tLObject).gifs : null, true, 0, true);
                break;
            default:
                byte b4 = this.c;
                if (b4 == 3 || b4 == 7) {
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        r2 = ((TLRPC.TL_messages_stickers) tLObject).stickers;
                    }
                } else if (b4 == 2) {
                    if (tLObject instanceof TLRPC.TL_messages_favedStickers) {
                        r2 = ((TLRPC.TL_messages_favedStickers) tLObject).stickers;
                    }
                } else if (tLObject instanceof TLRPC.TL_messages_recentStickers) {
                    r2 = ((TLRPC.TL_messages_recentStickers) tLObject).stickers;
                }
                this.b.A1(b4, r2, false, 0, true);
                break;
        }
    }
}
