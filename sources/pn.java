// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pn extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pn(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                ky0 ky0Var = (ky0) this.c;
                AnimatorSet animatorSet = ky0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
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
                ((tn) obj).u(i);
                break;
            case 1:
                ux0 ux0Var = (ux0) obj;
                Paint paint = ux0Var.R;
                paint.setColor(i);
                ux0Var.F();
                ux0Var.f.invalidate();
                ow owVar = ux0Var.Z0;
                if (owVar != null) {
                    owVar.b(ol.B(paint.getColor()) <= 0.721f, false);
                    ux0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ux0Var.K();
                break;
            case 2:
                ky0 ky0Var = (ky0) obj;
                AnimatorSet animatorSet = ky0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = ky0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(ky0Var, i);
                    }
                    ol.d3(new ss0(this, (byte) 6));
                }
                es7.e().k(100, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                psa psaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                oz1 oz1Var = chatActivityEnterView.V0;
                if (oz1Var != null) {
                    if (chatActivityEnterView.J7 == null) {
                        oz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (psaVar != null) {
                    psaVar.requestLayout();
                    psaVar.setForeground(null);
                    psaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.U0()) {
                    chatActivityEnterView.i2(0, chatActivityEnterView.U2, true, true);
                }
                ow1 ow1Var = chatActivityEnterView.s0;
                if (ow1Var != null) {
                    ow1Var.run();
                    chatActivityEnterView.s0 = null;
                }
                chatActivityEnterView.z4.e();
                break;
            case 4:
                r rVar = (r) obj;
                if (i == rVar.v0) {
                    rVar.y.setRotationY(0.0f);
                    rVar.t0 = true;
                    rVar.e0 = null;
                    StringBuilder sb = new StringBuilder("RoundVideo camera flip visual animation completed: elapsedMs=");
                    cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                    sb.append(cameraFlipElapsedMs);
                    ve4.b(sb.toString());
                    rVar.q();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).D0(i);
                break;
            case 6:
                nt8 nt8Var = (nt8) obj;
                nt8Var.y = -1;
                nt8Var.w = i;
                nt8Var.s = 0.0f;
                nt8Var.V = null;
                nt8Var.e();
                break;
            case 7:
                jy8 jy8Var = (jy8) obj;
                jy8Var.I = null;
                jy8Var.Q.e1.delete(i);
                break;
            case 8:
                qb9 qb9Var = (qb9) ((z42) obj).d;
                qb9Var.b.remove(i);
                qb9Var.d = true;
                qb9Var.a.invalidate();
                break;
            case 9:
                vo9 vo9Var = (vo9) obj;
                vo9Var.a0 = i;
                vo9Var.b0 = 0.0f;
                vo9Var.requestLayout();
                vo9Var.invalidate();
                break;
            case 10:
                eq9 eq9Var = (eq9) obj;
                eq9Var.d0 = i;
                eq9Var.e0 = 0.0f;
                View view = eq9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                vma vmaVar = (vma) obj;
                vmaVar.e.S1.remove(i);
                vmaVar.a.invalidate();
                break;
        }
    }
}
