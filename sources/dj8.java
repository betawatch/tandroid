// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dj8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final n85 e;
    public final vg0 f;
    public final r85 h;
    public TLRPC.Document n;

    public dj8(bqd bqdVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        n85 n85Var = new n85(bqdVar, frameLayout, false);
        this.e = n85Var;
        frameLayout.setBackground(n85Var);
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        y4h.b(frameLayout, 0.025f, 1.25f);
        vg0 vg0Var = new vg0(context);
        this.f = vg0Var;
        frameLayout.addView(vg0Var, hyg.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (!z) {
            this.h = null;
            return;
        }
        r85 r85Var = new r85(context);
        this.h = r85Var;
        addView(r85Var, hyg.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
    }

    public final void a(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i2;
        int i3;
        this.a = tL_starGiftUnique.id;
        if (i % 3 == 1) {
            i3 = an.M(4.0f);
            i2 = an.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        n85 n85Var = this.e;
        n85Var.d(stargiftattributebackdrop);
        n85Var.e(this.c);
    }

    public final void b(boolean z, boolean z2) {
        this.e.f(z, z2);
        float f = z ? 0.9f : 1.0f;
        vg0 vg0Var = this.f;
        if (z2) {
            vg0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        vg0Var.animate().cancel();
        vg0Var.setScaleX(f);
        vg0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        vg0 vg0Var = this.f;
        if (document == null) {
            vg0Var.c();
            this.n = null;
        } else {
            if (this.n == document) {
                return;
            }
            this.n = document;
            TLRPC.PhotoSize y = gk4.y(document.thumbs, an.M(100.0f), false, null, false);
            vg0Var.k(mz5.b(document), "100_100", mz5.c(y, document), "100_100", aw3.f(document, fqd.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
