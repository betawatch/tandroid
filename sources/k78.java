// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class k78 extends ob6 {
    public final /* synthetic */ lfb i0;
    public final /* synthetic */ x88 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k78(x88 x88Var, Context context, lfb lfbVar, afb afbVar, View view, FrameLayout frameLayout, lfb lfbVar2) {
        super(context, lfbVar, afbVar, view, frameLayout);
        this.j0 = x88Var;
        this.i0 = lfbVar2;
    }

    @Override // ob6
    public final void g(long j) {
        ix7 ix7Var = this.j0.O1;
        if (ix7Var != null) {
            ArrayList arrayList = ix7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((hx7) arrayList.get(i)).a == j) {
                    ((hx7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // ob6
    public final TLRPC.Peer getDefaultSendAs() {
        wb6 wb6Var = this.i0.B0;
        if (wb6Var != null) {
            return wb6Var.l();
        }
        return null;
    }

    @Override // ob6
    public final void h(int i, int i2, long j) {
        ix7 ix7Var = this.j0.O1;
        if (ix7Var == null) {
            return;
        }
        int i3 = ix7Var.a;
        ArrayList arrayList = ix7Var.h;
        arrayList.add(new hx7(ix7Var, ix7Var, i3, j, i2, arrayList.size() < 5));
        ix7Var.invalidate();
    }

    @Override // ob6
    public final void i() {
        x88 x88Var = this.j0;
        x88Var.P1.setCount((int) getStarsCount());
        x88Var.P1.setFilled(this.a0 != null);
    }

    @Override // ob6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            fv fvVar = this.c;
            fvVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fvVar.getAlpha(), z ? 0.0f : 1.0f);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new ah4(this, (byte) 21));
                this.f0.addListener(new kg4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(r53.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                fvVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        jo2 jo2Var = this.j0.N1;
        if (jo2Var != null) {
            jo2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.C0.setVisibility(i);
    }
}
