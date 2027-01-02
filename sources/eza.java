// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eza extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gza b;

    public /* synthetic */ eza(gza gzaVar, byte b) {
        this.a = b;
        this.b = gzaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gza gzaVar = this.b;
        switch (b) {
            case 0:
                gh0 gh0Var = gzaVar.b;
                gh0Var.setVisibility(4);
                gh0Var.N = false;
                gh0 gh0Var2 = gzaVar.c;
                gh0Var2.N = true;
                gh0Var.C0 = (byte) 0;
                gh0Var2.C0 = (byte) 0;
                Window window = gzaVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                gh0 gh0Var3 = gzaVar.c;
                gh0Var3.setVisibility(4);
                gh0 gh0Var4 = gzaVar.b;
                gh0Var4.C0 = (byte) 0;
                gh0Var3.C0 = (byte) 0;
                gh0Var4.N = true;
                gh0Var3.N = false;
                if (gh0Var4 instanceof soa) {
                    gh0Var4.y0 = false;
                    gh0Var4.d();
                } else {
                    gh0Var4.y0 = true;
                    gh0Var4.x((gh0Var4.K0 * gh0Var4.k0.k) - gh0.o1);
                    gh0Var4.c(true);
                    gh0Var4.invalidate();
                }
                Window window2 = gzaVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                gzaVar.b.C0 = (byte) 0;
                gzaVar.e.setVisibility(8);
                break;
        }
    }
}
