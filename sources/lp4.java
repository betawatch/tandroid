// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lp4 extends e61 implements s84 {
    public final wn0 p0;
    public final ave q0;
    public boolean r0;

    public lp4(Context context, ave aveVar) {
        super(aveVar, context, true);
        this.p0 = new wn0(0, this, q33.h, 320L, true);
        this.q0 = aveVar;
        f();
        setOutlineProvider(xqf.b);
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        this.r0 = true;
        ave aveVar = this.q0;
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * pm.M(1.0f));
        setColor(im2.f(f3, m(eve.X5), m(eve.xi)));
        setTextColor(im2.f(f3, m(eve.k7), m(eve.Bi)));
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
        ave aveVar = this.q0;
        return aveVar != null ? aveVar.h(i) : eve.v0(null, i, false);
    }

    @Override // e61, xue
    public final void updateColors() {
        super.updateColors();
        wn0 wn0Var = this.p0;
        if (wn0Var == null || !this.r0) {
            return;
        }
        try {
            float f = wn0Var.e;
            int f2 = im2.f(f, m(eve.X5), m(eve.xi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(im2.f(f, m(eve.k7), m(eve.Bi)));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
