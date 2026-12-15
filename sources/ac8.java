// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ac8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final e35 e;
    public final mf0 f;
    public final i35 h;
    public TLRPC.Document n;

    public ac8(rxb rxbVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        e35 e35Var = new e35(rxbVar, frameLayout, false);
        this.e = e35Var;
        frameLayout.setBackground(e35Var);
        addView(frameLayout, x2f.e(-1, -1, ov7.D1));
        h9f.b(frameLayout, 0.025f, 1.25f);
        mf0 mf0Var = new mf0(context);
        this.f = mf0Var;
        frameLayout.addView(mf0Var, x2f.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (!z) {
            this.h = null;
            return;
        }
        i35 i35Var = new i35(context);
        this.h = i35Var;
        addView(i35Var, x2f.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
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
        this.b = (TL_stars.starGiftAttributeBackdrop) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) a7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        e35 e35Var = this.e;
        e35Var.e(stargiftattributebackdrop);
        e35Var.f(this.c);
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
            TLRPC.PhotoSize x = uf4.x(document.thumbs, bm.M(100.0f), false, null, false);
            mf0Var.k(qt5.b(document), "100_100", qt5.c(x, document), "100_100", is3.f(document, vxb.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
