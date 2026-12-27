// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rx4 extends z71 implements ag4 {
    public final bp0 p0;
    public final krd q0;
    public boolean r0;

    public rx4(Context context, krd krdVar) {
        super(krdVar, context, true);
        this.p0 = new bp0(0, this, d93.h, 320L, true);
        this.q0 = krdVar;
        f();
        setOutlineProvider(joe.b);
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        this.r0 = true;
        krd krdVar = this.q0;
        boolean a = krdVar != null ? krdVar.a() : ord.I.o();
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * an.M(1.0f));
        setColor(gr2.f(f3, m(ord.X5), m(ord.xi)));
        setTextColor(gr2.f(f3, m(ord.k7), m(ord.Bi)));
        if (Build.VERSION.SDK_INT >= 28) {
            if (a) {
                setOutlineAmbientShadowColor(553648127);
                setOutlineSpotShadowColor(553648127);
            } else {
                setOutlineAmbientShadowColor(1610612736);
                setOutlineSpotShadowColor(1610612736);
            }
        }
    }

    public final int m(int i) {
        krd krdVar = this.q0;
        return krdVar != null ? krdVar.h(i) : ord.v0(null, i, false);
    }

    @Override // z71, hrd
    public final void updateColors() {
        super.updateColors();
        bp0 bp0Var = this.p0;
        if (bp0Var == null || !this.r0) {
            return;
        }
        try {
            float f = bp0Var.e;
            int f2 = gr2.f(f, m(ord.X5), m(ord.xi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(gr2.f(f, m(ord.k7), m(ord.Bi)));
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
