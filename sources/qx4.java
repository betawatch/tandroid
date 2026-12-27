// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qx4 extends y71 implements zf4 {
    public final bp0 p0;
    public final bqd q0;
    public boolean r0;

    public qx4(Context context, bqd bqdVar) {
        super(bqdVar, context, true);
        this.p0 = new bp0(0, this, c93.h, 320L, true);
        this.q0 = bqdVar;
        f();
        setOutlineProvider(ume.b);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        this.r0 = true;
        bqd bqdVar = this.q0;
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * an.M(1.0f));
        setColor(fr2.f(f3, m(fqd.X5), m(fqd.xi)));
        setTextColor(fr2.f(f3, m(fqd.k7), m(fqd.Bi)));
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
        bqd bqdVar = this.q0;
        return bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false);
    }

    @Override // y71, ypd
    public final void updateColors() {
        super.updateColors();
        bp0 bp0Var = this.p0;
        if (bp0Var == null || !this.r0) {
            return;
        }
        try {
            float f = bp0Var.e;
            int f2 = fr2.f(f, m(fqd.X5), m(fqd.xi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(fr2.f(f, m(fqd.k7), m(fqd.Bi)));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
