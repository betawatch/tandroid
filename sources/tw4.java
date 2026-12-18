// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tw4 extends f71 implements df4 {
    public final fo0 p0;
    public final f6c q0;
    public boolean r0;

    public tw4(Context context, f6c f6cVar) {
        super(f6cVar, context, true);
        this.p0 = new fo0(0, this, i83.h, 320L, true);
        this.q0 = f6cVar;
        f();
        setOutlineProvider(t2d.b);
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.r0 = true;
        f6c f6cVar = this.q0;
        boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
        float f3 = this.p0.e;
        setElevation((1.0f - f3) * cm.M(1.0f));
        setColor(lq2.f(f3, m(j6c.X5), m(j6c.xi)));
        setTextColor(lq2.f(f3, m(j6c.k7), m(j6c.Bi)));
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
        f6c f6cVar = this.q0;
        return f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false);
    }

    @Override // f71, c6c
    public final void updateColors() {
        super.updateColors();
        fo0 fo0Var = this.p0;
        if (fo0Var == null || !this.r0) {
            return;
        }
        try {
            float f = fo0Var.e;
            int f2 = lq2.f(f, m(j6c.X5), m(j6c.xi));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(lq2.f(f, m(j6c.k7), m(j6c.Bi)));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
