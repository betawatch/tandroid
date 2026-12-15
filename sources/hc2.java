// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hc2 extends LinearLayout implements nv7 {
    public mf0 a;
    public rh6 b;
    public int c;

    public final void a() {
        mf0 mf0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = py6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = py6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            mf0Var.o(st5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            py6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            mf0Var.setImageDrawable(this.b);
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        rv7.f(this.c).b(this, rv7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.c).n(this, rv7.A0);
    }
}
