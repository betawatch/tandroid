// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class sd8 extends hg6 {
    public final /* synthetic */ nmb i0;
    public final /* synthetic */ ef8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd8(ef8 ef8Var, Context context, nmb nmbVar, cmb cmbVar, View view, FrameLayout frameLayout, nmb nmbVar2) {
        super(context, nmbVar, cmbVar, view, frameLayout);
        this.j0 = ef8Var;
        this.i0 = nmbVar2;
    }

    @Override // hg6
    public final void g(long j) {
        n38 n38Var = this.j0.z1;
        if (n38Var != null) {
            ArrayList arrayList = n38Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((m38) arrayList.get(i)).a == j) {
                    ((m38) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // hg6
    public final TLRPC.Peer getDefaultSendAs() {
        pg6 pg6Var = this.i0.B0;
        if (pg6Var != null) {
            return pg6Var.l();
        }
        return null;
    }

    @Override // hg6
    public final void h(int i, int i2, long j) {
        n38 n38Var = this.j0.z1;
        if (n38Var == null) {
            return;
        }
        int i3 = n38Var.a;
        ArrayList arrayList = n38Var.h;
        arrayList.add(new m38(n38Var, n38Var, i3, j, i2, arrayList.size() < 5));
        n38Var.invalidate();
    }

    @Override // hg6
    public final void i() {
        ef8 ef8Var = this.j0;
        ef8Var.A1.setCount((int) getStarsCount());
        ef8Var.A1.setFilled(this.a0 != null);
    }

    @Override // hg6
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
                ofFloat.addUpdateListener(new md4((Object) this, (byte) 29));
                this.f0.addListener(new fj4((byte) 11, this, z));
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
