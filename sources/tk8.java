// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class tk8 extends om6 {
    public final /* synthetic */ gvb l0;
    public final /* synthetic */ fm8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk8(fm8 fm8Var, Context context, gvb gvbVar, vub vubVar, View view, FrameLayout frameLayout, gvb gvbVar2) {
        super(context, gvbVar, vubVar, view, frameLayout);
        this.m0 = fm8Var;
        this.l0 = gvbVar2;
    }

    @Override // om6
    public final void g(long j) {
        oa8 oa8Var = this.m0.C1;
        if (oa8Var != null) {
            ArrayList arrayList = oa8Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((na8) arrayList.get(i)).a == j) {
                    ((na8) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // om6
    public final TLRPC.Peer getDefaultSendAs() {
        wm6 wm6Var = this.l0.E0;
        if (wm6Var != null) {
            return wm6Var.l();
        }
        return null;
    }

    @Override // om6
    public final void h(int i, int i2, long j) {
        oa8 oa8Var = this.m0.C1;
        if (oa8Var == null) {
            return;
        }
        int i3 = oa8Var.a;
        ArrayList arrayList = oa8Var.h;
        arrayList.add(new na8(oa8Var, oa8Var, i3, j, i2, arrayList.size() < 5));
        oa8Var.invalidate();
    }

    @Override // om6
    public final void i() {
        fm8 fm8Var = this.m0;
        fm8Var.D1.setCount((int) getStarsCount());
        fm8Var.D1.setFilled(this.d0 != null);
    }

    @Override // om6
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
                ofFloat.addUpdateListener(new jg6(this, (byte) 2));
                this.i0.addListener(new op4((byte) 10, this, z));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(c93.h);
                this.i0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                cwVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        mr2 mr2Var = this.m0.B1;
        if (mr2Var != null) {
            mr2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
