// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class l98 extends uc6 {
    public final /* synthetic */ ohb i0;
    public final /* synthetic */ ya8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l98(ya8 ya8Var, Context context, ohb ohbVar, dhb dhbVar, View view, FrameLayout frameLayout, ohb ohbVar2) {
        super(context, ohbVar, dhbVar, view, frameLayout);
        this.j0 = ya8Var;
        this.i0 = ohbVar2;
    }

    @Override // uc6
    public final void g(long j) {
        jz7 jz7Var = this.j0.O1;
        if (jz7Var != null) {
            ArrayList arrayList = jz7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((iz7) arrayList.get(i)).a == j) {
                    ((iz7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // uc6
    public final TLRPC.Peer getDefaultSendAs() {
        cd6 cd6Var = this.i0.B0;
        if (cd6Var != null) {
            return cd6Var.l();
        }
        return null;
    }

    @Override // uc6
    public final void h(int i, int i2, long j) {
        jz7 jz7Var = this.j0.O1;
        if (jz7Var == null) {
            return;
        }
        int i3 = jz7Var.a;
        ArrayList arrayList = jz7Var.h;
        arrayList.add(new iz7(jz7Var, jz7Var, i3, j, i2, arrayList.size() < 5));
        jz7Var.invalidate();
    }

    @Override // uc6
    public final void i() {
        ya8 ya8Var = this.j0;
        ya8Var.P1.setCount((int) getStarsCount());
        ya8Var.P1.setFilled(this.a0 != null);
    }

    @Override // uc6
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
                ofFloat.addUpdateListener(new ch4((Object) this, (byte) 23));
                this.f0.addListener(new eh4((byte) 11, this, z));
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
