// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ba8 extends pd6 {
    public final /* synthetic */ hib i0;
    public final /* synthetic */ ob8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba8(ob8 ob8Var, Context context, hib hibVar, whb whbVar, View view, FrameLayout frameLayout, hib hibVar2) {
        super(context, hibVar, whbVar, view, frameLayout);
        this.j0 = ob8Var;
        this.i0 = hibVar2;
    }

    @Override // pd6
    public final void g(long j) {
        zz7 zz7Var = this.j0.S1;
        if (zz7Var != null) {
            ArrayList arrayList = zz7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((yz7) arrayList.get(i)).a == j) {
                    ((yz7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // pd6
    public final TLRPC.Peer getDefaultSendAs() {
        xd6 xd6Var = this.i0.B0;
        if (xd6Var != null) {
            return xd6Var.l();
        }
        return null;
    }

    @Override // pd6
    public final void h(int i, int i2, long j) {
        zz7 zz7Var = this.j0.S1;
        if (zz7Var == null) {
            return;
        }
        int i3 = zz7Var.a;
        ArrayList arrayList = zz7Var.h;
        arrayList.add(new yz7(zz7Var, zz7Var, i3, j, i2, arrayList.size() < 5));
        zz7Var.invalidate();
    }

    @Override // pd6
    public final void i() {
        ob8 ob8Var = this.j0;
        ob8Var.T1.setCount((int) getStarsCount());
        ob8Var.T1.setFilled(this.a0 != null);
    }

    @Override // pd6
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
                ofFloat.addUpdateListener(new yh4((Object) this, (byte) 23));
                this.f0.addListener(new ai4((byte) 11, this, z));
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
