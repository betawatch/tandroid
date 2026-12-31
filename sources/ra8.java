// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ra8 extends ad6 {
    public final /* synthetic */ efb l0;
    public final /* synthetic */ xb8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra8(xb8 xb8Var, Context context, efb efbVar, ueb uebVar, View view, FrameLayout frameLayout, efb efbVar2) {
        super(context, efbVar, uebVar, view, frameLayout);
        this.m0 = xb8Var;
        this.l0 = efbVar2;
    }

    @Override // ad6
    public final void g(long j) {
        e18 e18Var = this.m0.C1;
        if (e18Var != null) {
            ArrayList arrayList = e18Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((d18) arrayList.get(i)).a == j) {
                    ((d18) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // ad6
    public final bnc getDefaultSendAs() {
        id6 id6Var = this.l0.E0;
        if (id6Var != null) {
            return id6Var.l();
        }
        return null;
    }

    @Override // ad6
    public final void h(int i, int i2, long j) {
        e18 e18Var = this.m0.C1;
        if (e18Var == null) {
            return;
        }
        int i3 = e18Var.a;
        ArrayList arrayList = e18Var.h;
        arrayList.add(new d18(e18Var, e18Var, i3, j, i2, arrayList.size() < 5));
        e18Var.invalidate();
    }

    @Override // ad6
    public final void i() {
        xb8 xb8Var = this.m0;
        xb8Var.D1.setCount((int) getStarsCount());
        xb8Var.D1.setFilled(this.d0 != null);
    }

    @Override // ad6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.j0 != z) {
            this.j0 = z;
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            pv pvVar = this.c;
            pvVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(pvVar.getAlpha(), z ? 0.0f : 1.0f);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new c76(this, (byte) 2));
                this.i0.addListener(new ij4(this, z, (byte) 10));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(t43.h);
                this.i0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                pvVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        ln2 ln2Var = this.m0.B1;
        if (ln2Var != null) {
            ln2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
