// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eza extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eza(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kza kzaVar = (kza) obj;
                Stack stack = kzaVar.c;
                Iterator it = kzaVar.h.iterator();
                while (it.hasNext()) {
                    gza gzaVar = (gza) it.next();
                    if (stack.size() < kzaVar.d) {
                        stack.push(gzaVar);
                    }
                    it.remove();
                }
                Runnable runnable = kzaVar.q;
                if (runnable != null) {
                    runnable.run();
                    kzaVar.q = null;
                }
                kzaVar.r = null;
                kzaVar.invalidateSelf();
                break;
            case 1:
                o3b o3bVar = (o3b) obj;
                o3bVar.I = 1.0f;
                o3bVar.J = -1;
                n3b n3bVar = o3bVar.L;
                if (n3bVar != null && (z = n3bVar.l) && z) {
                    n3bVar.l = false;
                    n3bVar.b();
                }
                o3bVar.K = null;
                break;
            case 2:
                mi2 mi2Var = ((z8b) obj).c;
                mi2Var.setScaleX(1.0f);
                mi2Var.setScaleY(1.0f);
                break;
            case 3:
                ((sbb) obj).e0.setVisibility(8);
                break;
            case 4:
                mcb mcbVar = (mcb) obj;
                mcbVar.setCategoriesShownT(((Float) mcbVar.A3.getAnimatedValue()).floatValue());
                mcbVar.A3 = null;
                break;
            case 5:
                meb mebVar = (meb) obj;
                mebVar.v1.setVisibility(8);
                mebVar.y1.setImageDrawable(null);
                break;
            case 6:
                int i = 0;
                while (true) {
                    eb5[] eb5VarArr = (eb5[]) obj;
                    if (i >= eb5VarArr.length) {
                        break;
                    } else {
                        eb5 eb5Var = eb5VarArr[i];
                        if (eb5Var != null) {
                            eb5Var.c = false;
                        }
                        i++;
                    }
                }
            case 7:
                super.onAnimationEnd(animator);
                ((veb) obj).L = null;
                break;
            case 8:
            default:
                super.onAnimationEnd(animator);
                break;
            case 9:
                ygb ygbVar = (ygb) obj;
                ygbVar.M = false;
                ygbVar.L = 0.0f;
                ygbVar.invalidate();
                ygbVar.requestLayout();
                ygbVar.O.requestLayout();
                break;
            case 10:
                ((sjb) obj).R = false;
                break;
            case 11:
                qjb qjbVar = (qjb) obj;
                qjbVar.setTranslationY(0.0f);
                qjbVar.d = null;
                break;
            case 12:
                ((uob) obj).e = false;
                break;
            case 13:
                ((mke) obj).setVisibility(4);
                break;
            case 14:
                pme pmeVar = (pme) obj;
                if (pmeVar.J == animator) {
                    pmeVar.J = null;
                    pmeVar.x = null;
                    pmeVar.H = -1;
                    pmeVar.I = 1.0f;
                    pmeVar.getTextView().setAlpha(1.0f);
                    pmeVar.requestLayout();
                    pmeVar.invalidate();
                    break;
                }
                break;
            case 15:
                ooe ooeVar = (ooe) ((sv8) obj).b;
                if (!ooeVar.u1.a()) {
                    ooeVar.W1.setVisibility(8);
                    break;
                }
                break;
            case 16:
                super.onAnimationEnd(animator);
                dp3 dp3Var = (dp3) ((hb) obj).b;
                ((qoe) dp3Var.b).getTransitionParams().e();
                ((qoe) dp3Var.b).getTransitionParams().h = false;
                ((qoe) dp3Var.b).getTransitionParams().N1 = 1.0f;
                break;
            case 17:
                ((ove) obj).setVisibility(8);
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((awe) obj).d = null;
                break;
            case 19:
                super.onAnimationEnd(animator);
                ((vxe) obj).setScrollEnabled(true);
                break;
            case 20:
                zc zcVar = ((mze) obj).f;
                zcVar.setScaleX(1.0f);
                zcVar.setScaleY(1.0f);
                zcVar.invalidate();
                break;
            case 21:
                qze qzeVar = (qze) obj;
                qzeVar.P = 1.0f;
                qzeVar.h.invalidate();
                break;
            case 22:
                ((r0f) obj).S = null;
                break;
            case 23:
                ((y4f) obj).P = null;
                break;
            case 24:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 25:
                h9f h9fVar = (h9f) obj;
                if (h9fVar.a.getTag() == null) {
                    h9fVar.a.setVisibility(4);
                    break;
                }
                break;
            case 26:
                super.onAnimationEnd(animator);
                abf abfVar = (abf) obj;
                abfVar.b = 0.0f;
                abfVar.setTranslationY(0.0f);
                abfVar.a = null;
                break;
            case 27:
                hbf hbfVar = (hbf) obj;
                hbfVar.d = null;
                hbfVar.a = null;
                hbfVar.b = false;
                hbfVar.f.c.setAllowDrawCursor(true);
                break;
            case 28:
                qgf qgfVar = (qgf) ((dn2) obj).b;
                qgfVar.N = true;
                qgfVar.invalidate();
                break;
            case 29:
                pjf pjfVar = (pjf) obj;
                pjfVar.N = false;
                pjfVar.setEnabled(true);
                ojf ojfVar = pjfVar.H;
                if (ojfVar != null) {
                    ojfVar.a(1.0f);
                }
                pjfVar.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 8:
                super.onAnimationStart(animator);
                mo9 mo9Var = (mo9) this.b;
                ic9 ic9Var = ((agb) ((ArrayList) mo9Var.d).get(mo9Var.c)).c;
                ic9Var.P = 2;
                ic9Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
