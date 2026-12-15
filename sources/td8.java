// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class td8 extends ig6 {
    public final /* synthetic */ qmb i0;
    public final /* synthetic */ ff8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td8(ff8 ff8Var, Context context, qmb qmbVar, fmb fmbVar, View view, FrameLayout frameLayout, qmb qmbVar2) {
        super(context, qmbVar, fmbVar, view, frameLayout);
        this.j0 = ff8Var;
        this.i0 = qmbVar2;
    }

    @Override // ig6
    public final void g(long j) {
        o38 o38Var = this.j0.z1;
        if (o38Var != null) {
            ArrayList arrayList = o38Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((n38) arrayList.get(i)).a == j) {
                    ((n38) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // ig6
    public final TLRPC.Peer getDefaultSendAs() {
        qg6 qg6Var = this.i0.B0;
        if (qg6Var != null) {
            return qg6Var.l();
        }
        return null;
    }

    @Override // ig6
    public final void h(int i, int i2, long j) {
        o38 o38Var = this.j0.z1;
        if (o38Var == null) {
            return;
        }
        int i3 = o38Var.a;
        ArrayList arrayList = o38Var.h;
        arrayList.add(new n38(o38Var, o38Var, i3, j, i2, arrayList.size() < 5));
        o38Var.invalidate();
    }

    @Override // ig6
    public final void i() {
        ff8 ff8Var = this.j0;
        ff8Var.A1.setCount((int) getStarsCount());
        ff8Var.A1.setFilled(this.a0 != null);
    }

    @Override // ig6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            cv cvVar = this.c;
            cvVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(cvVar.getAlpha(), z ? 0.0f : 1.0f);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new nd4((Object) this, (byte) 29));
                this.f0.addListener(new gj4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(f73.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                cvVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        op2 op2Var = this.j0.y1;
        if (op2Var != null) {
            op2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.n0.setVisibility(i);
    }
}
