// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hb2 extends LinearLayout implements jr7 {
    public ne0 a;
    public fe6 b;
    public int c;

    public final void a() {
        ne0 ne0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = ov6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = ov6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            ne0Var.o(jq5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            ov6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            ne0Var.setImageDrawable(this.b);
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        nr7.f(this.c).b(this, nr7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.c).n(this, nr7.y0);
    }
}
