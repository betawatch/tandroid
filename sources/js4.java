// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class js4 extends l61 implements ab4 {
    public final nn0 m0;
    public final iwb n0;
    public boolean o0;

    public js4(Context context, iwb iwbVar) {
        super(iwbVar, context, true);
        this.m0 = new nn0(0, this, t63.h, 320L, true);
        this.n0 = iwbVar;
        f();
        setOutlineProvider(qqc.b);
    }

    public final int m(int i) {
        iwb iwbVar = this.n0;
        return iwbVar != null ? iwbVar.j(i) : nwb.x0(null, i, false);
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.o0 = true;
        iwb iwbVar = this.n0;
        boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        float f3 = this.m0.e;
        setElevation((1.0f - f3) * bm.M(1.0f));
        setColor(vo2.f(f3, m(nwb.d6), m(nwb.Di)));
        setTextColor(vo2.f(f3, m(nwb.q7), m(nwb.Hi)));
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

    @Override // l61, fwb
    public final void updateColors() {
        super.updateColors();
        nn0 nn0Var = this.m0;
        if (nn0Var == null || !this.o0) {
            return;
        }
        try {
            float f = nn0Var.e;
            int f2 = vo2.f(f, m(nwb.d6), m(nwb.Di));
            Drawable background = getBackground();
            if ((background instanceof ShapeDrawable) && ((ShapeDrawable) background).getPaint().getColor() != f2) {
                ((ShapeDrawable) background).getPaint().setColor(f2);
                background.invalidateSelf();
            }
            setTextColor(vo2.f(f, m(nwb.q7), m(nwb.Hi)));
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
