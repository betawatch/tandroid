// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dc8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final g35 e;
    public final mf0 f;
    public final k35 h;
    public TLRPC.Document n;

    public dc8(yxb yxbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        g35 g35Var = new g35(yxbVar, frameLayout, false);
        this.e = g35Var;
        frameLayout.setBackground(g35Var);
        addView(frameLayout, h3f.e(-1, -1, rv7.D1));
        r9f.b(frameLayout, 0.025f, 1.25f);
        mf0 mf0Var = new mf0(context);
        this.f = mf0Var;
        frameLayout.addView(mf0Var, h3f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (!z) {
            this.h = null;
            return;
        }
        k35 k35Var = new k35(context);
        this.h = k35Var;
        addView(k35Var, h3f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
        this.b = (TL_stars.starGiftAttributeBackdrop) d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        g35 g35Var = this.e;
        g35Var.e(stargiftattributebackdrop);
        g35Var.f(this.c);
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
            TLRPC.PhotoSize x = wf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            mf0Var.k(st5.b(document), "100_100", st5.c(x, document), "100_100", ks3.f(document, cyb.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
