// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class kb8 extends ae6 {
    public final /* synthetic */ ujb i0;
    public final /* synthetic */ wc8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb8(wc8 wc8Var, Context context, ujb ujbVar, jjb jjbVar, View view, FrameLayout frameLayout, ujb ujbVar2) {
        super(context, ujbVar, jjbVar, view, frameLayout);
        this.j0 = wc8Var;
        this.i0 = ujbVar2;
    }

    @Override // ae6
    public final void g(long j) {
        g18 g18Var = this.j0.S1;
        if (g18Var != null) {
            ArrayList arrayList = g18Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((f18) arrayList.get(i)).a == j) {
                    ((f18) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // ae6
    public final TLRPC.Peer getDefaultSendAs() {
        ie6 ie6Var = this.i0.B0;
        if (ie6Var != null) {
            return ie6Var.l();
        }
        return null;
    }

    @Override // ae6
    public final void h(int i, int i2, long j) {
        g18 g18Var = this.j0.S1;
        if (g18Var == null) {
            return;
        }
        int i3 = g18Var.a;
        ArrayList arrayList = g18Var.h;
        arrayList.add(new f18(g18Var, g18Var, i3, j, i2, arrayList.size() < 5));
        g18Var.invalidate();
    }

    @Override // ae6
    public final void i() {
        wc8 wc8Var = this.j0;
        wc8Var.T1.setCount((int) getStarsCount());
        wc8Var.T1.setFilled(this.a0 != null);
    }

    @Override // ae6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            su suVar = this.c;
            suVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(suVar.getAlpha(), z ? 0.0f : 1.0f);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new zb4((Object) this, (byte) 27));
                this.f0.addListener(new ki4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(j63.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                suVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        to2 to2Var = this.j0.R1;
        if (to2Var != null) {
            to2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.G0.setVisibility(i);
    }
}
