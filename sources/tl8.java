// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class tl8 extends qm6 {
    public final /* synthetic */ ewb l0;
    public final /* synthetic */ fn8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl8(fn8 fn8Var, Context context, ewb ewbVar, tvb tvbVar, View view, FrameLayout frameLayout, ewb ewbVar2) {
        super(context, ewbVar, tvbVar, view, frameLayout);
        this.m0 = fn8Var;
        this.l0 = ewbVar2;
    }

    @Override // qm6
    public final void g(long j) {
        ob8 ob8Var = this.m0.C1;
        if (ob8Var != null) {
            ArrayList arrayList = ob8Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((nb8) arrayList.get(i)).a == j) {
                    ((nb8) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // qm6
    public final TLRPC.Peer getDefaultSendAs() {
        ym6 ym6Var = this.l0.E0;
        if (ym6Var != null) {
            return ym6Var.l();
        }
        return null;
    }

    @Override // qm6
    public final void h(int i, int i2, long j) {
        ob8 ob8Var = this.m0.C1;
        if (ob8Var == null) {
            return;
        }
        int i3 = ob8Var.a;
        ArrayList arrayList = ob8Var.h;
        arrayList.add(new nb8(ob8Var, ob8Var, i3, j, i2, arrayList.size() < 5));
        ob8Var.invalidate();
    }

    @Override // qm6
    public final void i() {
        fn8 fn8Var = this.m0;
        fn8Var.D1.setCount((int) getStarsCount());
        fn8Var.D1.setFilled(this.d0 != null);
    }

    @Override // qm6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.j0 != z) {
            this.j0 = z;
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            cw cwVar = this.c;
            cwVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(cwVar.getAlpha(), z ? 0.0f : 1.0f);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new lg6(this, (byte) 2));
                this.i0.addListener(new pp4((byte) 10, this, z));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(d93.h);
                this.i0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                cwVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        nr2 nr2Var = this.m0.B1;
        if (nr2Var != null) {
            nr2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
