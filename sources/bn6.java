// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bn6 extends LinearLayout implements kr7 {
    public final ne0 a;
    public final int b;

    public bn6(Context context) {
        super(context);
        this.b = dgc.t0;
        setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
        setOrientation(1);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        addView(ne0Var, vxe.t(or7.o1, or7.o1, 49, 0, 2, 0, 0));
    }

    public final void a() {
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = nv6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = nv6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() < 4) {
            nv6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
        } else {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(iq5.b(document), "104_104", "tgs", rq3.f(document, etb.a7, 1.0f, null), tL_messages_stickerSet);
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        or7.f(this.b).b(this, or7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.b).n(this, or7.y0);
    }
}
