// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ue5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public ue5(ctb ctbVar, l87 l87Var, qd2 qd2Var, ts1 ts1Var, gw1 gw1Var) {
        this.f = ctbVar;
        this.b = l87Var;
        this.c = qd2Var;
        this.d = ts1Var;
        this.e = gw1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        ViewGroup viewGroup = this.c;
        View view = this.b;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ld ldVar = (ld) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                ye5 ye5Var = (ye5) view;
                if (ye5Var.getParent() != null) {
                    ye5Var.setVisibility(8);
                    ldVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(ye5Var);
                    windowManager.removeView(ldVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((d91) obj2);
                    break;
                }
                break;
            default:
                ctb ctbVar = (ctb) obj2;
                ctbVar.E.e();
                l87 l87Var = (l87) view;
                l87Var.a.remove(ctbVar);
                l87Var.a();
                l87Var.c.invalidate();
                qd2 qd2Var = (qd2) viewGroup;
                qd2Var.setEnterTransitionInProgress(false);
                qd2Var.getTransitionParams().E0.set(qd2Var.getBackgroundDrawableLeft(), qd2Var.getBackgroundDrawableTop(), qd2Var.getBackgroundDrawableRight(), qd2Var.getBackgroundDrawableBottom());
                ts1 ts1Var = (ts1) frameLayout;
                ts1Var.setTextTransitionIsRunning(false);
                ts1Var.getEditField().setAlpha(1.0f);
                gw1 gw1Var = (gw1) obj;
                ((bf2[]) gw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((bf2[]) gw1Var.c0.b)[0].d.setAlpha(1.0f);
                um.release((View) null, ctbVar.I);
                break;
        }
    }

    public ue5(ye5 ye5Var, ld ldVar, FrameLayout frameLayout, WindowManager windowManager, d91 d91Var) {
        this.b = ye5Var;
        this.c = ldVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = d91Var;
    }
}
