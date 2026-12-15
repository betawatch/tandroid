// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ec8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final h35 e;
    public final mf0 f;
    public final l35 h;
    public TLRPC.Document n;

    public ec8(ayb aybVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        h35 h35Var = new h35(aybVar, frameLayout, false);
        this.e = h35Var;
        frameLayout.setBackground(h35Var);
        addView(frameLayout, j3f.e(-1, -1, sv7.D1));
        t9f.b(frameLayout, 0.025f, 1.25f);
        mf0 mf0Var = new mf0(context);
        this.f = mf0Var;
        frameLayout.addView(mf0Var, j3f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (!z) {
            this.h = null;
            return;
        }
        l35 l35Var = new l35(context);
        this.h = l35Var;
        addView(l35Var, j3f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
    }

    public final void a(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i2;
        int i3;
        this.a = tL_starGiftUnique.id;
        if (i % 3 == 1) {
            i3 = bm.M(4.0f);
            i2 = bm.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        h35 h35Var = this.e;
        h35Var.e(stargiftattributebackdrop);
        h35Var.f(this.c);
    }

    public final void b(boolean z, boolean z2) {
        this.e.g(z, z2);
        float f = z ? 0.9f : 1.0f;
        mf0 mf0Var = this.f;
        if (z2) {
            mf0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        mf0Var.animate().cancel();
        mf0Var.setScaleX(f);
        mf0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        mf0 mf0Var = this.f;
        if (document == null) {
            mf0Var.c();
            this.n = null;
        } else {
            if (this.n == document) {
                return;
            }
            this.n = document;
            TLRPC.PhotoSize x = xf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            mf0Var.k(tt5.b(document), "100_100", tt5.c(x, document), "100_100", ls3.f(document, eyb.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
