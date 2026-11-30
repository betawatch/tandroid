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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dn extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dn(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                nx0 nx0Var = (nx0) this.c;
                AnimatorSet animatorSet = nx0Var.A0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    nx0Var.A0 = null;
                    nx0Var.B0 = (byte) 0;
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
                ((hn) obj).u(i);
                break;
            case 1:
                xw0 xw0Var = (xw0) obj;
                Paint paint = xw0Var.R;
                paint.setColor(i);
                xw0Var.F();
                xw0Var.f.invalidate();
                cw cwVar = xw0Var.Z0;
                if (cwVar != null) {
                    cwVar.b(hl.B(paint.getColor()) <= 0.721f, false);
                    xw0Var.Z0.setBackgroundColor(paint.getColor());
                }
                xw0Var.K();
                break;
            case 2:
                nx0 nx0Var = (nx0) obj;
                AnimatorSet animatorSet = nx0Var.A0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    nx0Var.A0 = null;
                    nx0Var.B0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = nx0Var.L;
                    if (onClickListener != null) {
                        onClickListener.onClick(nx0Var, i);
                    }
                    hl.d3(new fv0(this, (byte) 4));
                }
                lq7.e().k(100, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                rqa rqaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                py1 py1Var = chatActivityEnterView.V0;
                if (py1Var != null) {
                    if (chatActivityEnterView.I7 == null) {
                        py1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (rqaVar != null) {
                    rqaVar.requestLayout();
                    rqaVar.setForeground(null);
                    rqaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.U0()) {
                    chatActivityEnterView.i2(0, chatActivityEnterView.U2, true, true);
                }
                pv1 pv1Var = chatActivityEnterView.s0;
                if (pv1Var != null) {
                    pv1Var.run();
                    chatActivityEnterView.s0 = null;
                }
                chatActivityEnterView.z4.e();
                break;
            case 4:
                o22 o22Var = (o22) obj;
                pw0 pw0Var = o22Var.n;
                if (pw0Var.getWebView() != null) {
                    pw0Var.getWebView().setScrollY(i);
                }
                if (animator == o22Var.r) {
                    o22Var.r = null;
                    break;
                }
                break;
            case 5:
                r rVar = (r) obj;
                if (i == rVar.v0) {
                    rVar.y.setRotationY(0.0f);
                    rVar.t0 = true;
                    rVar.e0 = null;
                    StringBuilder sb = new StringBuilder("RoundVideo camera flip visual animation completed: elapsedMs=");
                    cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                    sb.append(cameraFlipElapsedMs);
                    ed4.b(sb.toString());
                    rVar.q();
                    break;
                }
                break;
            case 6:
                ((LaunchActivity) obj).D0(i);
                break;
            case 7:
                tr8 tr8Var = (tr8) obj;
                tr8Var.y = -1;
                tr8Var.w = i;
                tr8Var.s = 0.0f;
                tr8Var.V = null;
                tr8Var.e();
                break;
            case 8:
                ow8 ow8Var = (ow8) obj;
                ow8Var.I = null;
                ow8Var.Q.e1.delete(i);
                break;
            case 9:
                w99 w99Var = (w99) ((w32) obj).d;
                w99Var.b.remove(i);
                w99Var.d = true;
                w99Var.a.invalidate();
                break;
            case 10:
                bn9 bn9Var = (bn9) obj;
                bn9Var.a0 = i;
                bn9Var.b0 = 0.0f;
                bn9Var.requestLayout();
                bn9Var.invalidate();
                break;
            case 11:
                jo9 jo9Var = (jo9) obj;
                jo9Var.d0 = i;
                jo9Var.e0 = 0.0f;
                View view = jo9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                ala alaVar = (ala) obj;
                alaVar.e.S1.remove(i);
                alaVar.a.invalidate();
                break;
        }
    }
}
