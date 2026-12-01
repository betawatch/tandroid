// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class k98 extends vc6 {
    public final /* synthetic */ nhb i0;
    public final /* synthetic */ xa8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k98(xa8 xa8Var, Context context, nhb nhbVar, chb chbVar, View view, FrameLayout frameLayout, nhb nhbVar2) {
        super(context, nhbVar, chbVar, view, frameLayout);
        this.j0 = xa8Var;
        this.i0 = nhbVar2;
    }

    @Override // vc6
    public final void g(long j) {
        iz7 iz7Var = this.j0.O1;
        if (iz7Var != null) {
            ArrayList arrayList = iz7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((hz7) arrayList.get(i)).a == j) {
                    ((hz7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // vc6
    public final TLRPC.Peer getDefaultSendAs() {
        dd6 dd6Var = this.i0.B0;
        if (dd6Var != null) {
            return dd6Var.l();
        }
        return null;
    }

    @Override // vc6
    public final void h(int i, int i2, long j) {
        iz7 iz7Var = this.j0.O1;
        if (iz7Var == null) {
            return;
        }
        int i3 = iz7Var.a;
        ArrayList arrayList = iz7Var.h;
        arrayList.add(new hz7(iz7Var, iz7Var, i3, j, i2, arrayList.size() < 5));
        iz7Var.invalidate();
    }

    @Override // vc6
    public final void i() {
        xa8 xa8Var = this.j0;
        xa8Var.P1.setCount((int) getStarsCount());
        xa8Var.P1.setFilled(this.a0 != null);
    }

    @Override // vc6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            eu euVar = this.c;
            euVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(euVar.getAlpha(), z ? 0.0f : 1.0f);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new dh4((Object) this, (byte) 23));
                this.f0.addListener(new fh4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(q53.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                euVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        fo2 fo2Var = this.j0.N1;
        if (fo2Var != null) {
            fo2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.C0.setVisibility(i);
    }
}
