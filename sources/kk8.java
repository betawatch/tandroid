// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kk8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final t85 e;
    public final yg0 f;
    public final x85 h;
    public TLRPC.Document n;

    public kk8(h8c h8cVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        t85 t85Var = new t85(h8cVar, frameLayout, false);
        this.e = t85Var;
        frameLayout.setBackground(t85Var);
        addView(frameLayout, mgf.e(-1, -1, j38.D1));
        anf.b(frameLayout, 0.025f, 1.25f);
        yg0 yg0Var = new yg0(context);
        this.f = yg0Var;
        frameLayout.addView(yg0Var, mgf.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (!z) {
            this.h = null;
            return;
        }
        x85 x85Var = new x85(context);
        this.h = x85Var;
        addView(x85Var, mgf.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
    }

    public final void a(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i2;
        int i3;
        this.a = tL_starGiftUnique.id;
        if (i % 3 == 1) {
            i3 = cn.M(4.0f);
            i2 = cn.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        t85 t85Var = this.e;
        t85Var.d(stargiftattributebackdrop);
        t85Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        this.e.f(z, z2);
        float f = z ? 0.9f : 1.0f;
        yg0 yg0Var = this.f;
        if (z2) {
            yg0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        yg0Var.animate().cancel();
        yg0Var.setScaleX(f);
        yg0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        yg0 yg0Var = this.f;
        if (document == null) {
            yg0Var.c();
            this.n = null;
        } else {
            if (this.n == document) {
                return;
            }
            this.n = document;
            TLRPC.PhotoSize y = ok4.y(document.thumbs, cn.M(100.0f), false, null, false);
            yg0Var.k(xz5.b(document), "100_100", xz5.c(y, document), "100_100", hw3.f(document, l8c.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
