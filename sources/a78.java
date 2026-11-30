// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class a78 extends sa6 {
    public final /* synthetic */ cfb i0;
    public final /* synthetic */ m88 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a78(m88 m88Var, Context context, cfb cfbVar, reb rebVar, View view, FrameLayout frameLayout, cfb cfbVar2) {
        super(context, cfbVar, rebVar, view, frameLayout);
        this.j0 = m88Var;
        this.i0 = cfbVar2;
    }

    @Override // sa6
    public final void g(long j) {
        xw7 xw7Var = this.j0.I1;
        if (xw7Var != null) {
            ArrayList arrayList = xw7Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ww7) arrayList.get(i)).a == j) {
                    ((ww7) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // sa6
    public final TLRPC.Peer getDefaultSendAs() {
        ab6 ab6Var = this.i0.B0;
        if (ab6Var != null) {
            return ab6Var.l();
        }
        return null;
    }

    @Override // sa6
    public final void h(int i, int i2, long j) {
        xw7 xw7Var = this.j0.I1;
        if (xw7Var == null) {
            return;
        }
        int i3 = xw7Var.a;
        ArrayList arrayList = xw7Var.h;
        arrayList.add(new ww7(xw7Var, xw7Var, i3, j, i2, arrayList.size() < 5));
        xw7Var.invalidate();
    }

    @Override // sa6
    public final void i() {
        m88 m88Var = this.j0;
        m88Var.J1.setCount((int) getStarsCount());
        m88Var.J1.setFilled(this.a0 != null);
    }

    @Override // sa6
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
                ofFloat.addUpdateListener(new zh4((Object) this, (byte) 20));
                this.f0.addListener(new dg4((byte) 11, this, z));
                this.f0.setDuration(420L);
                this.f0.setInterpolator(t43.h);
                this.f0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                fuVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        mn2 mn2Var = this.j0.H1;
        if (mn2Var != null) {
            mn2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.j0.w0.setVisibility(i);
    }
}
