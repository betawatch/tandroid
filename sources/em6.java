// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class em6 extends LinearLayout implements hq7 {
    public final de0 a;
    public final int b;

    public em6(Context context) {
        super(context);
        this.b = wec.t0;
        setPadding(0, hl.M(12.0f), 0, hl.M(12.0f));
        setOrientation(1);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, rwe.t(lq7.o1, lq7.o1, 49, 0, 2, 0, 0));
    }

    public final void a() {
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = qu6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = qu6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() < 4) {
            qu6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
        } else {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(mp5.b(document), "104_104", "tgs", yp3.f(document, xrb.a7, 1.0f, null), tL_messages_stickerSet);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        lq7.f(this.b).b(this, lq7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.b).n(this, lq7.y0);
    }
}
