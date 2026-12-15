// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hc2 extends LinearLayout implements qv7 {
    public mf0 a;
    public uh6 b;
    public int c;

    public final void a() {
        mf0 mf0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = sy6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = sy6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            mf0Var.o(vt5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            sy6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            mf0Var.setImageDrawable(this.b);
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        uv7.f(this.c).b(this, uv7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.c).n(this, uv7.A0);
    }
}
