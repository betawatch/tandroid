// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rhb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rhb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fl2 fl2Var = ((shb) obj).c;
                fl2Var.setScaleX(1.0f);
                fl2Var.setScaleY(1.0f);
                break;
            case 1:
                ((mkb) obj).e0.setVisibility(8);
                break;
            case 2:
                jlb jlbVar = (jlb) obj;
                jlbVar.setCategoriesShownT(((Float) jlbVar.A3.getAnimatedValue()).floatValue());
                jlbVar.A3 = null;
                break;
            case 3:
                jnb jnbVar = (jnb) obj;
                jnbVar.v1.setVisibility(8);
                jnbVar.y1.setImageDrawable(null);
                break;
            case 4:
                int i = 0;
                while (true) {
                    kf5[] kf5VarArr = (kf5[]) obj;
                    if (i >= kf5VarArr.length) {
                        break;
                    } else {
                        kf5 kf5Var = kf5VarArr[i];
                        if (kf5Var != null) {
                            kf5Var.c = false;
                        }
                        i++;
                    }
                }
            case 5:
                super.onAnimationEnd(animator);
                ((tnb) obj).L = null;
                break;
            case 6:
            default:
                super.onAnimationEnd(animator);
                break;
            case 7:
                xpb xpbVar = (xpb) obj;
                xpbVar.M = false;
                xpbVar.L = 0.0f;
                xpbVar.invalidate();
                xpbVar.requestLayout();
                xpbVar.O.requestLayout();
                break;
            case 8:
                ((ssb) obj).R = false;
                break;
            case 9:
                qsb qsbVar = (qsb) obj;
                qsbVar.setTranslationY(0.0f);
                qsbVar.d = null;
                break;
            case 10:
                ((jxb) obj).e = false;
                break;
            case 11:
                ((t5c) obj).setVisibility(4);
                break;
            case 12:
                u7c u7cVar = (u7c) obj;
                if (u7cVar.J == animator) {
                    u7cVar.J = null;
                    u7cVar.x = null;
                    u7cVar.H = -1;
                    u7cVar.I = 1.0f;
                    u7cVar.getTextView().setAlpha(1.0f);
                    u7cVar.requestLayout();
                    u7cVar.invalidate();
                    break;
                }
                break;
            case 13:
                y9c y9cVar = ((n9c) obj).a;
                if (!y9cVar.u1.a()) {
                    y9cVar.W1.setVisibility(8);
                    break;
                }
                break;
            case 14:
                super.onAnimationEnd(animator);
                hs3 hs3Var = (hs3) ((jb) obj).b;
                ((aac) hs3Var.b).getTransitionParams().e();
                ((aac) hs3Var.b).getTransitionParams().h = false;
                ((aac) hs3Var.b).getTransitionParams().N1 = 1.0f;
                break;
            case 15:
                ((ahc) obj).setVisibility(8);
                break;
            case 16:
                super.onAnimationEnd(animator);
                ((khc) obj).d = null;
                break;
            case 17:
                super.onAnimationEnd(animator);
                ((ejc) obj).setScrollEnabled(true);
                break;
            case 18:
                dd ddVar = ((tkc) obj).f;
                ddVar.setScaleX(1.0f);
                ddVar.setScaleY(1.0f);
                ddVar.invalidate();
                break;
            case 19:
                xkc xkcVar = (xkc) obj;
                xkcVar.P = 1.0f;
                xkcVar.h.invalidate();
                break;
            case 20:
                ((amc) obj).S = null;
                break;
            case 21:
                ((aqc) obj).P = null;
                break;
            case 22:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 23:
                luc lucVar = (luc) obj;
                if (lucVar.a.getTag() == null) {
                    lucVar.a.setVisibility(4);
                    break;
                }
                break;
            case 24:
                super.onAnimationEnd(animator);
                hwc hwcVar = (hwc) obj;
                hwcVar.b = 0.0f;
                hwcVar.setTranslationY(0.0f);
                hwcVar.a = null;
                break;
            case 25:
                owc owcVar = (owc) obj;
                owcVar.d = null;
                owcVar.a = null;
                owcVar.b = false;
                owcVar.f.c.setAllowDrawCursor(true);
                break;
            case 26:
                r1d r1dVar = (r1d) ((xp2) obj).b;
                r1dVar.N = true;
                r1dVar.invalidate();
                break;
            case 27:
                n4d n4dVar = (n4d) obj;
                n4dVar.N = false;
                n4dVar.setEnabled(true);
                m4d m4dVar = n4dVar.H;
                if (m4dVar != null) {
                    m4dVar.a(1.0f);
                }
                n4dVar.invalidate();
                break;
            case 28:
                d5d d5dVar = (d5d) obj;
                d5dVar.i = false;
                d5dVar.l.setAlpha(35);
                d5dVar.k.setAlpha(v28.m1);
                d5dVar.j.setAlpha(35);
                d5dVar.c();
                break;
            case 29:
                o5d o5dVar = ((m5d) obj).c;
                o5dVar.S = false;
                o5dVar.requestLayout();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 6:
                super.onAnimationStart(animator);
                ev9 ev9Var = (ev9) this.b;
                vi9 vi9Var = ((xob) ((ArrayList) ev9Var.d).get(ev9Var.c)).c;
                vi9Var.P = 2;
                vi9Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
