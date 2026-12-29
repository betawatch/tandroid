// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class if8 extends og6 {
    public final /* synthetic */ lmb l0;
    public final /* synthetic */ tg8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if8(tg8 tg8Var, Context context, lmb lmbVar, amb ambVar, View view, FrameLayout frameLayout, lmb lmbVar2) {
        super(context, lmbVar, ambVar, view, frameLayout);
        this.m0 = tg8Var;
        this.l0 = lmbVar2;
    }

    @Override // og6
    public final void g(long j) {
        o58 o58Var = this.m0.C1;
        if (o58Var != null) {
            ArrayList arrayList = o58Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((n58) arrayList.get(i)).a == j) {
                    ((n58) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // og6
    public final ukc getDefaultSendAs() {
        wg6 wg6Var = this.l0.E0;
        if (wg6Var != null) {
            return wg6Var.l();
        }
        return null;
    }

    @Override // og6
    public final void h(int i, int i2, long j) {
        o58 o58Var = this.m0.C1;
        if (o58Var == null) {
            return;
        }
        int i3 = o58Var.a;
        ArrayList arrayList = o58Var.h;
        arrayList.add(new n58(o58Var, o58Var, i3, j, i2, arrayList.size() < 5));
        o58Var.invalidate();
    }

    @Override // og6
    public final void i() {
        tg8 tg8Var = this.m0;
        tg8Var.D1.setCount((int) getStarsCount());
        tg8Var.D1.setFilled(this.d0 != null);
    }

    @Override // og6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.j0 != z) {
            this.j0 = z;
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            ov ovVar = this.c;
            ovVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ovVar.getAlpha(), z ? 0.0f : 1.0f);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new na6(this, (byte) 2));
                this.i0.addListener(new wl4(this, z, (byte) 10));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(i63.h);
                this.i0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                ovVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        zo2 zo2Var = this.m0.B1;
        if (zo2Var != null) {
            zo2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
