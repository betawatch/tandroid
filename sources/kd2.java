// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kd2 extends LinearLayout implements r18 {
    public xf0 a;
    public ym6 b;
    public int c;

    public final void a() {
        xf0 xf0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = l47.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = l47.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            xf0Var.o(qy5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            l47.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            xf0Var.setImageDrawable(this.b);
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        v18.f(this.c).b(this, v18.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.c).n(this, v18.A0);
    }
}
