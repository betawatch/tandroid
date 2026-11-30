// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class h88 extends xb6 {
    public final /* synthetic */ jgb i0;
    public final /* synthetic */ t98 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h88(t98 t98Var, Context context, jgb jgbVar, yfb yfbVar, View view, FrameLayout frameLayout, jgb jgbVar2) {
        super(context, jgbVar, yfbVar, view, frameLayout);
        this.j0 = t98Var;
        this.i0 = jgbVar2;
    }

    @Override // xb6
    public final void g(long j) {
        ey7 ey7Var = this.j0.O1;
        if (ey7Var != null) {
            ArrayList arrayList = ey7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((dy7) arrayList.get(i)).a == j) {
                    ((dy7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // xb6
    public final TLRPC.Peer getDefaultSendAs() {
        fc6 fc6Var = this.i0.B0;
        if (fc6Var != null) {
            return fc6Var.l();
        }
        return null;
    }

    @Override // xb6
    public final void h(int i, int i2, long j) {
        ey7 ey7Var = this.j0.O1;
        if (ey7Var == null) {
            return;
        }
        int i3 = ey7Var.a;
        ArrayList arrayList = ey7Var.h;
        arrayList.add(new dy7(ey7Var, ey7Var, i3, j, i2, arrayList.size() < 5));
        ey7Var.invalidate();
    }

    @Override // xb6
    public final void i() {
        t98 t98Var = this.j0;
        t98Var.P1.setCount((int) getStarsCount());
        t98Var.P1.setFilled(this.a0 != null);
    }

    @Override // xb6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            fu fuVar = this.c;
            fuVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fuVar.getAlpha(), z ? 0.0f : 1.0f);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new gi4((Object) this, (byte) 20));
                this.f0.addListener(new jg4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(v43.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                fuVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        nn2 nn2Var = this.j0.N1;
        if (nn2Var != null) {
            nn2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.C0.setVisibility(i);
    }
}
