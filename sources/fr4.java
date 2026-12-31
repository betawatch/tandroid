// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fr4 extends k61 implements ka4 {
    public final zn0 p0;
    public final wue q0;
    public boolean r0;

    public fr4(Context context, wue wueVar) {
        super(wueVar, context, true);
        this.p0 = new zn0(0, this, t43.h, 320L, true);
        this.q0 = wueVar;
        f();
        setOutlineProvider(yqf.b);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.r0 = true;
        wue wueVar = this.q0;
        boolean a = wueVar != null ? wueVar.a() : ave.I.o();
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * pm.M(1.0f));
        setColor(en2.f(f3, m(ave.X5), m(ave.xi)));
        setTextColor(en2.f(f3, m(ave.k7), m(ave.Bi)));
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
        wue wueVar = this.q0;
        return wueVar != null ? wueVar.h(i) : ave.v0(null, i, false);
    }

    @Override // k61, tue
    public final void updateColors() {
        super.updateColors();
        zn0 zn0Var = this.p0;
        if (zn0Var == null || !this.r0) {
            return;
        }
        try {
            float f = zn0Var.e;
            int f2 = en2.f(f, m(ave.X5), m(ave.xi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(en2.f(f, m(ave.k7), m(ave.Bi)));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
