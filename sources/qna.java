// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qna extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qna(Object obj, byte b) {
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
                wna wnaVar = (wna) obj;
                Stack stack = wnaVar.c;
                Iterator it = wnaVar.h.iterator();
                while (it.hasNext()) {
                    sna snaVar = (sna) it.next();
                    if (stack.size() < wnaVar.d) {
                        stack.push(snaVar);
                    }
                    it.remove();
                }
                Runnable runnable = wnaVar.q;
                if (runnable != null) {
                    runnable.run();
                    wnaVar.q = null;
                }
                wnaVar.r = null;
                wnaVar.invalidateSelf();
                break;
            case 1:
                xra xraVar = (xra) obj;
                xraVar.I = 1.0f;
                xraVar.J = -1;
                wra wraVar = xraVar.L;
                if (wraVar != null && (z = wraVar.l) && z) {
                    wraVar.l = false;
                    wraVar.b();
                }
                xraVar.K = null;
                break;
            case 2:
                eg2 eg2Var = ((cxa) obj).c;
                eg2Var.setScaleX(1.0f);
                eg2Var.setScaleY(1.0f);
                break;
            case 3:
                ((tza) obj).e0.setVisibility(8);
                break;
            case 4:
                l0b l0bVar = (l0b) obj;
                l0bVar.setCategoriesShownT(((Float) l0bVar.A3.getAnimatedValue()).floatValue());
                l0bVar.A3 = null;
                break;
            case 5:
                i2b i2bVar = (i2b) obj;
                i2bVar.v1.setVisibility(8);
                i2bVar.y1.setImageDrawable(null);
                break;
            case 6:
                int i = 0;
                while (true) {
                    o65[] o65VarArr = (o65[]) obj;
                    if (i >= o65VarArr.length) {
                        break;
                    } else {
                        o65 o65Var = o65VarArr[i];
                        if (o65Var != null) {
                            o65Var.c = false;
                        }
                        i++;
                    }
                }
            case 7:
                super.onAnimationEnd(animator);
                ((n2b) obj).L = null;
                break;
            case 8:
            default:
                super.onAnimationEnd(animator);
                break;
            case 9:
                o4b o4bVar = (o4b) obj;
                o4bVar.M = false;
                o4bVar.L = 0.0f;
                o4bVar.invalidate();
                o4bVar.requestLayout();
                o4bVar.O.requestLayout();
                break;
            case 10:
                ((e7b) obj).R = false;
                break;
            case 11:
                c7b c7bVar = (c7b) obj;
                c7bVar.setTranslationY(0.0f);
                c7bVar.d = null;
                break;
            case 12:
                ((bcb) obj).e = false;
                break;
            case 13:
                ((ste) obj).setVisibility(4);
                break;
            case 14:
                uve uveVar = (uve) obj;
                if (uveVar.J == animator) {
                    uveVar.J = null;
                    uveVar.x = null;
                    uveVar.H = -1;
                    uveVar.I = 1.0f;
                    uveVar.getTextView().setAlpha(1.0f);
                    uveVar.requestLayout();
                    uveVar.invalidate();
                    break;
                }
                break;
            case 15:
                oxe oxeVar = (oxe) ((yk8) obj).b;
                if (!oxeVar.u1.a()) {
                    oxeVar.W1.setVisibility(8);
                    break;
                }
                break;
            case 16:
                super.onAnimationEnd(animator);
                fm3 fm3Var = (fm3) ((jb) obj).b;
                ((qxe) fm3Var.b).getTransitionParams().e();
                ((qxe) fm3Var.b).getTransitionParams().h = false;
                ((qxe) fm3Var.b).getTransitionParams().N1 = 1.0f;
                break;
            case 17:
                ((o4f) obj).setVisibility(8);
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((z4f) obj).d = null;
                break;
            case 19:
                super.onAnimationEnd(animator);
                ((e6f) obj).setScrollEnabled(true);
                break;
            case 20:
                bd bdVar = ((x7f) obj).f;
                bdVar.setScaleX(1.0f);
                bdVar.setScaleY(1.0f);
                bdVar.invalidate();
                break;
            case 21:
                b8f b8fVar = (b8f) obj;
                b8fVar.P = 1.0f;
                b8fVar.h.invalidate();
                break;
            case 22:
                ((c9f) obj).S = null;
                break;
            case 23:
                ((ddf) obj).P = null;
                break;
            case 24:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 25:
                khf khfVar = (khf) obj;
                if (khfVar.a.getTag() == null) {
                    khfVar.a.setVisibility(4);
                    break;
                }
                break;
            case 26:
                super.onAnimationEnd(animator);
                cjf cjfVar = (cjf) obj;
                cjfVar.b = 0.0f;
                cjfVar.setTranslationY(0.0f);
                cjfVar.a = null;
                break;
            case 27:
                jjf jjfVar = (jjf) obj;
                jjfVar.d = null;
                jjfVar.a = null;
                jjfVar.b = false;
                jjfVar.f.c.setAllowDrawCursor(true);
                break;
            case 28:
                rof rofVar = (rof) ((bx) obj).b;
                rofVar.N = true;
                rofVar.invalidate();
                break;
            case 29:
                rrf rrfVar = (rrf) obj;
                rrfVar.N = false;
                rrfVar.setEnabled(true);
                qrf qrfVar = rrfVar.H;
                if (qrfVar != null) {
                    qrfVar.e(1.0f);
                }
                rrfVar.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 8:
                super.onAnimationStart(animator);
                ef9 ef9Var = (ef9) this.b;
                n39 n39Var = ((r3b) ((ArrayList) ef9Var.d).get(ef9Var.c)).c;
                n39Var.P = 2;
                n39Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
