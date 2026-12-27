// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class de2 extends LinearLayout implements m28 {
    public vg0 a;
    public yn6 b;
    public int c;

    public final void a() {
        vg0 vg0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet r0 = c57.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = c57.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            vg0Var.o(mz5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            c57.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            vg0Var.setImageDrawable(this.b);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        q28.f(this.c).b(this, q28.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.c).n(this, q28.A0);
    }
}
