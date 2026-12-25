// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class f47 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i57 b;
    public final /* synthetic */ byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f47(i57 i57Var, int i, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 2;
        byte b2 = 7;
        switch (this.a) {
            case 0:
                i57 i57Var = this.b;
                Long[] lArr = i57Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b3 = this.c;
                lArr[b3] = valueOf;
                if (!(tLObject instanceof TL_account.TL_emojiStatusesNotModified)) {
                    if (tLObject instanceof TL_account.TL_emojiStatuses) {
                        TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) tLObject;
                        i57Var.H0[b3] = tL_emojiStatuses.hash;
                        i57Var.I0[b3] = tL_emojiStatuses.statuses;
                        i57Var.getMessagesStorage().a.b(new hk4(i57Var, b3, tL_emojiStatuses, b2));
                        cn.g3(new i27(i57Var, b));
                        break;
                    }
                } else {
                    i57Var.L0[b3] = false;
                    break;
                }
                break;
            case 1:
                this.b.B1(this.c, tLObject instanceof TLRPC.TL_messages_savedGifs ? ((TLRPC.TL_messages_savedGifs) tLObject).gifs : null, true, 0, true);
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
                this.b.B1(b4, r2, false, 0, true);
                break;
        }
    }
}
