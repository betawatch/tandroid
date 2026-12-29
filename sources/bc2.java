// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bc2 extends LinearLayout implements ax7 {
    public cg0 a;
    public yh6 b;
    public int c;

    public final void a() {
        cg0 cg0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet r0 = zz6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = zz6.e0(i).p0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            cg0Var.o(au5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            zz6.e0(i).f1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            cg0Var.setImageDrawable(this.b);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ex7.f(this.c).b(this, ex7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.c).n(this, ex7.A0);
    }
}
