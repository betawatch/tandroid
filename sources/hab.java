// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hab extends bf0 implements nt7 {
    public final int H;
    public int I;
    public String J;

    public hab(Context context, int i) {
        super(context);
        this.J = "tg_placeholders_android";
        this.H = i;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.A0) {
            if (this.J.equals((String) objArr[0])) {
                v();
            }
        }
    }

    @Override // bf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        rt7.f(this.H).b(this, rt7.A0);
    }

    @Override // bf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.H).n(this, rt7.A0);
    }

    public void setStickerNum(int i) {
        if (this.I != i) {
            this.I = i;
            v();
        }
    }

    public void setStickerPackName(String str) {
        this.J = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        TLRPC.Document document;
        pnb d;
        int i = this.H;
        TLRPC.TL_messages_stickerSet q0 = sw6.d0(i).q0(this.J);
        if (q0 == null) {
            q0 = sw6.d0(i).o0(this.J);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null) {
            int size = tL_messages_stickerSet.documents.size();
            int i2 = this.I;
            if (size > i2) {
                document = tL_messages_stickerSet.documents.get(i2);
                d = document != null ? nr3.d(document.thumbs, lvb.c7, 0.2f, false) : null;
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                if (document == null) {
                    o(lr5.b(document), "130_130", "tgs", d, tL_messages_stickerSet);
                    return;
                } else {
                    this.a.f();
                    sw6.d0(i).e1(this.J, false, tL_messages_stickerSet == null);
                    return;
                }
            }
        }
        document = null;
        d = document != null ? nr3.d(document.thumbs, lvb.c7, 0.2f, false) : null;
        if (d != null) {
        }
        if (document == null) {
        }
    }
}
