// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t8b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v8b b;

    public /* synthetic */ t8b(v8b v8bVar, byte b) {
        this.a = b;
        this.b = v8bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v8b v8bVar = this.b;
        switch (b) {
            case 0:
                sg0 sg0Var = v8bVar.b;
                sg0Var.setVisibility(4);
                sg0Var.K = false;
                sg0 sg0Var2 = v8bVar.c;
                sg0Var2.K = true;
                sg0Var.z0 = (byte) 0;
                sg0Var2.z0 = (byte) 0;
                Window window = v8bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                sg0 sg0Var3 = v8bVar.c;
                sg0Var3.setVisibility(4);
                sg0 sg0Var4 = v8bVar.b;
                sg0Var4.z0 = (byte) 0;
                sg0Var3.z0 = (byte) 0;
                sg0Var4.K = true;
                sg0Var3.K = false;
                if (sg0Var4 instanceof xxa) {
                    sg0Var4.v0 = false;
                    sg0Var4.d();
                } else {
                    sg0Var4.v0 = true;
                    sg0Var4.x((sg0Var4.H0 * sg0Var4.h0.k) - sg0.l1);
                    sg0Var4.c(true);
                    sg0Var4.invalidate();
                }
                Window window2 = v8bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                v8bVar.b.z0 = (byte) 0;
                v8bVar.e.setVisibility(8);
                break;
        }
    }
}
