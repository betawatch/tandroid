// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class pd8 extends fg6 {
    public final /* synthetic */ gmb i0;
    public final /* synthetic */ bf8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd8(bf8 bf8Var, Context context, gmb gmbVar, vlb vlbVar, View view, FrameLayout frameLayout, gmb gmbVar2) {
        super(context, gmbVar, vlbVar, view, frameLayout);
        this.j0 = bf8Var;
        this.i0 = gmbVar2;
    }

    @Override // fg6
    public final void g(long j) {
        j38 j38Var = this.j0.z1;
        if (j38Var != null) {
            ArrayList arrayList = j38Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((i38) arrayList.get(i)).a == j) {
                    ((i38) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // fg6
    public final TLRPC.Peer getDefaultSendAs() {
        ng6 ng6Var = this.i0.B0;
        if (ng6Var != null) {
            return ng6Var.l();
        }
        return null;
    }

    @Override // fg6
    public final void h(int i, int i2, long j) {
        j38 j38Var = this.j0.z1;
        if (j38Var == null) {
            return;
        }
        int i3 = j38Var.a;
        ArrayList arrayList = j38Var.h;
        arrayList.add(new i38(j38Var, j38Var, i3, j, i2, arrayList.size() < 5));
        j38Var.invalidate();
    }

    @Override // fg6
    public final void i() {
        bf8 bf8Var = this.j0;
        bf8Var.A1.setCount((int) getStarsCount());
        bf8Var.A1.setFilled(this.a0 != null);
    }

    @Override // fg6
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
                this.f0.addListener(new dj4((byte) 11, this, z));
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
