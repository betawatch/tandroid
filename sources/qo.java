// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qo extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qo(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                dz0 dz0Var = (dz0) this.c;
                AnimatorSet animatorSet = dz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    dz0Var.B0 = null;
                    dz0Var.C0 = (byte) 0;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        long cameraFlipElapsedMs;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((uo) obj).u(i);
                break;
            case 1:
                ny0 ny0Var = (ny0) obj;
                Paint paint = ny0Var.U;
                paint.setColor(i);
                ny0Var.F();
                ny0Var.f.invalidate();
                lx lxVar = ny0Var.c1;
                if (lxVar != null) {
                    lxVar.b(nm.B(paint.getColor()) <= 0.721f, false);
                    ny0Var.c1.setBackgroundColor(paint.getColor());
                }
                ny0Var.K();
                break;
            case 2:
                dz0 dz0Var = (dz0) obj;
                AnimatorSet animatorSet = dz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    dz0Var.B0 = null;
                    dz0Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = dz0Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(dz0Var, i);
                    }
                    nm.h3(new nt0(this, (byte) 8));
                }
                yv7.e().k(yv7.m1, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                zua zuaVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                oz1 oz1Var = chatActivityEnterView.Y0;
                if (oz1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        oz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (zuaVar != null) {
                    zuaVar.requestLayout();
                    zuaVar.setForeground(null);
                    zuaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.Z0()) {
                    chatActivityEnterView.o2(0, chatActivityEnterView.X2, true, true);
                }
                lw1 lw1Var = chatActivityEnterView.v0;
                if (lw1Var != null) {
                    lw1Var.run();
                    chatActivityEnterView.v0 = null;
                }
                chatActivityEnterView.C4.e();
                break;
            case 4:
                s sVar = (s) obj;
                if (i == sVar.x0) {
                    sVar.v0 = true;
                    sVar.j0 = null;
                    StringBuilder sb = new StringBuilder("RoundVideo camera flip visual animation completed: elapsedMs=");
                    cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                    sb.append(cameraFlipElapsedMs);
                    tg4.b(sb.toString());
                    sVar.B();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).E0(i);
                break;
            case 6:
                rw8 rw8Var = (rw8) obj;
                rw8Var.y = -1;
                rw8Var.w = i;
                rw8Var.s = 0.0f;
                rw8Var.b0 = null;
                rw8Var.e();
                break;
            case 7:
                m19 m19Var = (m19) obj;
                m19Var.L = null;
                m19Var.T.h1.delete(i);
                break;
            case 8:
                pe9 pe9Var = (pe9) ((y42) obj).d;
                pe9Var.b.remove(i);
                pe9Var.d = true;
                pe9Var.a.invalidate();
                break;
            case 9:
                jr9 jr9Var = (jr9) obj;
                jr9Var.d0 = i;
                jr9Var.e0 = 0.0f;
                jr9Var.requestLayout();
                jr9Var.invalidate();
                break;
            case 10:
                ss9 ss9Var = (ss9) obj;
                ss9Var.g0 = i;
                ss9Var.h0 = 0.0f;
                View view = ss9Var.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                dpa dpaVar = (dpa) obj;
                dpaVar.e.F1.remove(i);
                dpaVar.a.invalidate();
                break;
        }
    }
}
