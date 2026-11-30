// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cq4 extends d51 implements d94 {
    public final fm0 m0;
    public final trb n0;
    public boolean o0;

    public cq4(Context context, trb trbVar) {
        super(trbVar, context, true);
        this.m0 = new fm0(0, this, v43.h, 320L, true);
        this.n0 = trbVar;
        f();
        setOutlineProvider(xlc.b);
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.o0 = true;
        trb trbVar = this.n0;
        boolean a = trbVar != null ? trbVar.a() : xrb.I.o();
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * hl.M(1.0f));
        setColor(fn2.f(f3, m(xrb.d6), m(xrb.Fi)));
        setTextColor(fn2.f(f3, m(xrb.q7), m(xrb.Ji)));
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
        trb trbVar = this.n0;
        return trbVar != null ? trbVar.h(i) : xrb.w0(null, i, false);
    }

    @Override // d51, qrb
    public final void updateColors() {
        super.updateColors();
        fm0 fm0Var = this.m0;
        if (fm0Var == null || !this.o0) {
            return;
        }
        try {
            float f = fm0Var.e;
            int f2 = fn2.f(f, m(xrb.d6), m(xrb.Fi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(fn2.f(f, m(xrb.q7), m(xrb.Ji)));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
