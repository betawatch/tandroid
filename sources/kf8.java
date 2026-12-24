// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class kf8 extends wg6 {
    public final /* synthetic */ qob i0;
    public final /* synthetic */ vg8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf8(vg8 vg8Var, Context context, qob qobVar, fob fobVar, View view, FrameLayout frameLayout, qob qobVar2) {
        super(context, qobVar, fobVar, view, frameLayout);
        this.j0 = vg8Var;
        this.i0 = qobVar2;
    }

    @Override // wg6
    public final void g(long j) {
        f58 f58Var = this.j0.z1;
        if (f58Var != null) {
            ArrayList arrayList = f58Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((e58) arrayList.get(i)).a == j) {
                    ((e58) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // wg6
    public final TLRPC.Peer getDefaultSendAs() {
        eh6 eh6Var = this.i0.B0;
        if (eh6Var != null) {
            return eh6Var.l();
        }
        return null;
    }

    @Override // wg6
    public final void h(int i, int i2, long j) {
        f58 f58Var = this.j0.z1;
        if (f58Var == null) {
            return;
        }
        int i3 = f58Var.a;
        ArrayList arrayList = f58Var.h;
        arrayList.add(new e58(f58Var, f58Var, i3, j, i2, arrayList.size() < 5));
        f58Var.invalidate();
    }

    @Override // wg6
    public final void i() {
        vg8 vg8Var = this.j0;
        vg8Var.A1.setCount((int) getStarsCount());
        vg8Var.A1.setFilled(this.a0 != null);
    }

    @Override // wg6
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
                ofFloat.addUpdateListener(new kd4((Object) this, (byte) 29));
                this.f0.addListener(new xk4((byte) 10, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(a73.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                cvVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        mp2 mp2Var = this.j0.y1;
        if (mp2Var != null) {
            mp2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.n0.setVisibility(i);
    }
}
