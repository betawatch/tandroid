// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class rb8 extends fe6 {
    public final /* synthetic */ dkb i0;
    public final /* synthetic */ dd8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb8(dd8 dd8Var, Context context, dkb dkbVar, sjb sjbVar, View view, FrameLayout frameLayout, dkb dkbVar2) {
        super(context, dkbVar, sjbVar, view, frameLayout);
        this.j0 = dd8Var;
        this.i0 = dkbVar2;
    }

    @Override // fe6
    public final void g(long j) {
        n18 n18Var = this.j0.y1;
        if (n18Var != null) {
            ArrayList arrayList = n18Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((m18) arrayList.get(i)).a == j) {
                    ((m18) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // fe6
    public final TLRPC.Peer getDefaultSendAs() {
        ne6 ne6Var = this.i0.B0;
        if (ne6Var != null) {
            return ne6Var.l();
        }
        return null;
    }

    @Override // fe6
    public final void h(int i, int i2, long j) {
        n18 n18Var = this.j0.y1;
        if (n18Var == null) {
            return;
        }
        int i3 = n18Var.a;
        ArrayList arrayList = n18Var.h;
        arrayList.add(new m18(n18Var, n18Var, i3, j, i2, arrayList.size() < 5));
        n18Var.invalidate();
    }

    @Override // fe6
    public final void i() {
        dd8 dd8Var = this.j0;
        dd8Var.z1.setCount((int) getStarsCount());
        dd8Var.z1.setFilled(this.a0 != null);
    }

    @Override // fe6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.g0 != z) {
            this.g0 = z;
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            xu xuVar = this.c;
            xuVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(xuVar.getAlpha(), z ? 0.0f : 1.0f);
                this.f0 = ofFloat;
                ofFloat.addUpdateListener(new dc4((Object) this, (byte) 27));
                this.f0.addListener(new oi4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(n63.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                xuVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        xo2 xo2Var = this.j0.x1;
        if (xo2Var != null) {
            xo2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.m0.setVisibility(i);
    }
}
