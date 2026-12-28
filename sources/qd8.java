// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qd8 extends kg6 {
    public final /* synthetic */ qkb l0;
    public final /* synthetic */ bf8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd8(bf8 bf8Var, Context context, qkb qkbVar, fkb fkbVar, View view, FrameLayout frameLayout, qkb qkbVar2) {
        super(context, qkbVar, fkbVar, view, frameLayout);
        this.m0 = bf8Var;
        this.l0 = qkbVar2;
    }

    @Override // kg6
    public final void g(long j) {
        v38 v38Var = this.m0.C1;
        if (v38Var != null) {
            ArrayList arrayList = v38Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((u38) arrayList.get(i)).a == j) {
                    ((u38) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // kg6
    public final cic getDefaultSendAs() {
        sg6 sg6Var = this.l0.E0;
        if (sg6Var != null) {
            return sg6Var.l();
        }
        return null;
    }

    @Override // kg6
    public final void h(int i, int i2, long j) {
        v38 v38Var = this.m0.C1;
        if (v38Var == null) {
            return;
        }
        int i3 = v38Var.a;
        ArrayList arrayList = v38Var.h;
        arrayList.add(new u38(v38Var, v38Var, i3, j, i2, arrayList.size() < 5));
        v38Var.invalidate();
    }

    @Override // kg6
    public final void i() {
        bf8 bf8Var = this.m0;
        bf8Var.D1.setCount((int) getStarsCount());
        bf8Var.D1.setFilled(this.d0 != null);
    }

    @Override // kg6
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
                ofFloat.addUpdateListener(new ja6(this, (byte) 2));
                this.i0.addListener(new vl4(this, z, (byte) 10));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(h63.h);
                this.i0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                ovVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        yo2 yo2Var = this.m0.B1;
        if (yo2Var != null) {
            yo2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
