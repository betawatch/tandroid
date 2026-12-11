// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class nc8 extends jf6 {
    public final /* synthetic */ ukb i0;
    public final /* synthetic */ zd8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc8(zd8 zd8Var, Context context, ukb ukbVar, jkb jkbVar, View view, FrameLayout frameLayout, ukb ukbVar2) {
        super(context, ukbVar, jkbVar, view, frameLayout);
        this.j0 = zd8Var;
        this.i0 = ukbVar2;
    }

    @Override // jf6
    public final void g(long j) {
        h28 h28Var = this.j0.y1;
        if (h28Var != null) {
            ArrayList arrayList = h28Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((g28) arrayList.get(i)).a == j) {
                    ((g28) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // jf6
    public final TLRPC.Peer getDefaultSendAs() {
        rf6 rf6Var = this.i0.B0;
        if (rf6Var != null) {
            return rf6Var.l();
        }
        return null;
    }

    @Override // jf6
    public final void h(int i, int i2, long j) {
        h28 h28Var = this.j0.y1;
        if (h28Var == null) {
            return;
        }
        int i3 = h28Var.a;
        ArrayList arrayList = h28Var.h;
        arrayList.add(new g28(h28Var, h28Var, i3, j, i2, arrayList.size() < 5));
        h28Var.invalidate();
    }

    @Override // jf6
    public final void i() {
        zd8 zd8Var = this.j0;
        zd8Var.z1.setCount((int) getStarsCount());
        zd8Var.z1.setFilled(this.a0 != null);
    }

    @Override // jf6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            bv bvVar = this.c;
            bvVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(bvVar.getAlpha(), z ? 0.0f : 1.0f);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new wc4((Object) this, (byte) 29));
                this.f0.addListener(new ri4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(r63.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                bvVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        cp2 cp2Var = this.j0.x1;
        if (cp2Var != null) {
            cp2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.m0.setVisibility(i);
    }
}
