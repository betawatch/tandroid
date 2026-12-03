// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rr4 extends a61 implements sa4 {
    public final cn0 m0;
    public final rtb n0;
    public boolean o0;

    public rr4(Context context, rtb rtbVar) {
        super(rtbVar, context, true);
        this.m0 = new cn0(0, this, j63.h, 320L, true);
        this.n0 = rtbVar;
        f();
        setOutlineProvider(znc.b);
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.o0 = true;
        rtb rtbVar = this.n0;
        boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * ol.M(1.0f));
        setColor(lo2.f(f3, m(wtb.d6), m(wtb.Fi)));
        setTextColor(lo2.f(f3, m(wtb.q7), m(wtb.Ji)));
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

    public final int m(int i) {
        rtb rtbVar = this.n0;
        return rtbVar != null ? rtbVar.i(i) : wtb.w0(null, i, false);
    }

    @Override // a61, otb
    public final void updateColors() {
        super.updateColors();
        cn0 cn0Var = this.m0;
        if (cn0Var == null || !this.o0) {
            return;
        }
        try {
            float f = cn0Var.e;
            int f2 = lo2.f(f, m(wtb.d6), m(wtb.Fi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(lo2.f(f, m(wtb.q7), m(wtb.Ji)));
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
