// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class mk8 extends ol6 {
    public final /* synthetic */ kub l0;
    public final /* synthetic */ xl8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk8(xl8 xl8Var, Context context, kub kubVar, ztb ztbVar, View view, FrameLayout frameLayout, kub kubVar2) {
        super(context, kubVar, ztbVar, view, frameLayout);
        this.m0 = xl8Var;
        this.l0 = kubVar2;
    }

    @Override // ol6
    public final void g(long j) {
        da8 da8Var = this.m0.C1;
        if (da8Var != null) {
            ArrayList arrayList = da8Var.h;
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ca8) arrayList.get(i)).a == j) {
                    ((ca8) arrayList.get(i)).h = true;
                }
            }
        }
    }

    @Override // ol6
    public final TLRPC.Peer getDefaultSendAs() {
        wl6 wl6Var = this.l0.E0;
        if (wl6Var != null) {
            return wl6Var.l();
        }
        return null;
    }

    @Override // ol6
    public final void h(int i, int i2, long j) {
        da8 da8Var = this.m0.C1;
        if (da8Var == null) {
            return;
        }
        int i3 = da8Var.a;
        ArrayList arrayList = da8Var.h;
        arrayList.add(new ca8(da8Var, da8Var, i3, j, i2, arrayList.size() < 5));
        da8Var.invalidate();
    }

    @Override // ol6
    public final void i() {
        xl8 xl8Var = this.m0;
        xl8Var.D1.setCount((int) getStarsCount());
        xl8Var.D1.setFilled(this.d0 != null);
    }

    @Override // ol6
    public final void p(boolean z, boolean z2) {
        if (!z2 || this.j0 != z) {
            this.j0 = z;
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            ev evVar = this.c;
            evVar.invalidate();
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(evVar.getAlpha(), z ? 0.0f : 1.0f);
                this.i0 = ofFloat;
                ofFloat.addUpdateListener(new yk6(this, (byte) 0));
                this.i0.addListener(new ro4((byte) 10, this, z));
                this.i0.setDuration(420L);
                this.i0.setInterpolator(i83.h);
                this.i0.start();
            } else {
                this.a.setAlpha(z ? 0.0f : 0.5f);
                evVar.setAlpha(z ? 0.0f : 1.0f);
            }
            invalidate();
        }
        sq2 sq2Var = this.m0.B1;
        if (sq2Var != null) {
            sq2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.m0.q0.setVisibility(i);
    }
}
