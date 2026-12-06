// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ds4 extends g61 implements wa4 {
    public final in0 m0;
    public final nvb n0;
    public boolean o0;

    public ds4(Context context, nvb nvbVar) {
        super(nvbVar, context, true);
        this.m0 = new in0(0, this, n63.h, 320L, true);
        this.n0 = nvbVar;
        f();
        setOutlineProvider(wpc.b);
    }

    public final int m(int i) {
        nvb nvbVar = this.n0;
        return nvbVar != null ? nvbVar.j(i) : svb.x0(null, i, false);
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.o0 = true;
        nvb nvbVar = this.n0;
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * ul.M(1.0f));
        setColor(qo2.f(f3, m(svb.d6), m(svb.Di)));
        setTextColor(qo2.f(f3, m(svb.q7), m(svb.Hi)));
        if (Build.VERSION.SDK_INT >= 28) {
            if (b) {
                setOutlineAmbientShadowColor(553648127);
                setOutlineSpotShadowColor(553648127);
            } else {
                setOutlineAmbientShadowColor(1610612736);
                setOutlineSpotShadowColor(1610612736);
            }
        }
    }

    @Override // g61, kvb
    public final void updateColors() {
        super.updateColors();
        in0 in0Var = this.m0;
        if (in0Var == null || !this.o0) {
            return;
        }
        try {
            float f = in0Var.e;
            int f2 = qo2.f(f, m(svb.d6), m(svb.Di));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(qo2.f(f, m(svb.q7), m(svb.Hi)));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
