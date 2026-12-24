// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class me2 extends LinearLayout implements f38 {
    public yg0 a;
    public ho6 b;
    public int c;

    public final void a() {
        yg0 yg0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet r0 = x57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = x57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            yg0Var.o(xz5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            x57.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            yg0Var.setImageDrawable(this.b);
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        j38.f(this.c).b(this, j38.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.c).n(this, j38.A0);
    }
}
