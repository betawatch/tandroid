// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ukb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wkb b;

    public /* synthetic */ ukb(wkb wkbVar, byte b) {
        this.a = b;
        this.b = wkbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wkb wkbVar = this.b;
        switch (b) {
            case 0:
                ji0 ji0Var = wkbVar.b;
                ji0Var.setVisibility(4);
                ji0Var.N = false;
                ji0 ji0Var2 = wkbVar.c;
                ji0Var2.N = true;
                ji0Var.C0 = (byte) 0;
                ji0Var2.C0 = (byte) 0;
                Window window = wkbVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                ji0 ji0Var3 = wkbVar.c;
                ji0Var3.setVisibility(4);
                ji0 ji0Var4 = wkbVar.b;
                ji0Var4.C0 = (byte) 0;
                ji0Var3.C0 = (byte) 0;
                ji0Var4.N = true;
                ji0Var3.N = false;
                if (ji0Var4 instanceof u9b) {
                    ji0Var4.y0 = false;
                    ji0Var4.d();
                } else {
                    ji0Var4.y0 = true;
                    ji0Var4.x((ji0Var4.K0 * ji0Var4.k0.k) - ji0.o1);
                    ji0Var4.c(true);
                    ji0Var4.invalidate();
                }
                Window window2 = wkbVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                wkbVar.b.C0 = (byte) 0;
                wkbVar.e.setVisibility(8);
                break;
        }
    }
}
