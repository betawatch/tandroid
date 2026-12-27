// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ee2 extends LinearLayout implements a38 {
    public vg0 a;
    public ao6 b;
    public int c;

    public final void a() {
        vg0 vg0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet r0 = q57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = q57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            vg0Var.o(oz5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            q57.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            vg0Var.setImageDrawable(this.b);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        e38.f(this.c).b(this, e38.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.c).n(this, e38.A0);
    }
}
