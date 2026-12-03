// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class aa8 extends od6 {
    public final /* synthetic */ gib i0;
    public final /* synthetic */ nb8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa8(nb8 nb8Var, Context context, gib gibVar, vhb vhbVar, View view, FrameLayout frameLayout, gib gibVar2) {
        super(context, gibVar, vhbVar, view, frameLayout);
        this.j0 = nb8Var;
        this.i0 = gibVar2;
    }

    @Override // od6
    public final void g(long j) {
        yz7 yz7Var = this.j0.S1;
        if (yz7Var != null) {
            ArrayList arrayList = yz7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((xz7) arrayList.get(i)).a == j) {
                    ((xz7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // od6
    public final TLRPC.Peer getDefaultSendAs() {
        wd6 wd6Var = this.i0.B0;
        if (wd6Var != null) {
            return wd6Var.l();
        }
        return null;
    }

    @Override // od6
    public final void h(int i, int i2, long j) {
        yz7 yz7Var = this.j0.S1;
        if (yz7Var == null) {
            return;
        }
        int i3 = yz7Var.a;
        ArrayList arrayList = yz7Var.h;
        arrayList.add(new xz7(yz7Var, yz7Var, i3, j, i2, arrayList.size() < 5));
        yz7Var.invalidate();
    }

    @Override // od6
    public final void i() {
        nb8 nb8Var = this.j0;
        nb8Var.T1.setCount((int) getStarsCount());
        nb8Var.T1.setFilled(this.a0 != null);
    }

    @Override // od6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            ru ruVar = this.c;
            ruVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ruVar.getAlpha(), z ? 0.0f : 1.0f);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new xh4((Object) this, (byte) 23));
                this.f0.addListener(new zh4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(j63.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                ruVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        so2 so2Var = this.j0.R1;
        if (so2Var != null) {
            so2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.G0.setVisibility(i);
    }
}
