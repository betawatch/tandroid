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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class eo extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eo(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                my0 my0Var = (my0) this.c;
                AnimatorSet animatorSet = my0Var.A0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    my0Var.A0 = null;
                    my0Var.B0 = (byte) 0;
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
                ((io) obj).u(i);
                break;
            case 1:
                wx0 wx0Var = (wx0) obj;
                Paint paint = wx0Var.R;
                paint.setColor(i);
                wx0Var.F();
                wx0Var.f.invalidate();
                cx cxVar = wx0Var.Z0;
                if (cxVar != null) {
                    cxVar.b(hm.B(paint.getColor()) <= 0.721f, false);
                    wx0Var.Z0.setBackgroundColor(paint.getColor());
                }
                wx0Var.K();
                break;
            case 2:
                my0 my0Var = (my0) obj;
                AnimatorSet animatorSet = my0Var.A0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    my0Var.A0 = null;
                    my0Var.B0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = my0Var.L;
                    if (onClickListener != null) {
                        onClickListener.onClick(my0Var, i);
                    }
                    hm.c3(new vs0(this, (byte) 6));
                }
                op7.e().k(100, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                rpa rpaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null) {
                    if (chatActivityEnterView.Q7 == null) {
                        mz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (rpaVar != null) {
                    rpaVar.requestLayout();
                    rpaVar.setForeground(null);
                    rpaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.V0()) {
                    chatActivityEnterView.k2(0, chatActivityEnterView.U2, true, true);
                }
                ow1 ow1Var = chatActivityEnterView.s0;
                if (ow1Var != null) {
                    ow1Var.run();
                    chatActivityEnterView.s0 = null;
                }
                chatActivityEnterView.z4.e();
                break;
            case 4:
                k32 k32Var = (k32) obj;
                ox0 ox0Var = k32Var.n;
                if (ox0Var.getWebView() != null) {
                    ox0Var.getWebView().setScrollY(i);
                }
                if (animator == k32Var.r) {
                    k32Var.r = null;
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
                    fd4.b(sb.toString());
                    rVar.q();
                    break;
                }
                break;
            case 6:
                ((LaunchActivity) obj).D0(i);
                break;
            case 7:
                sq8 sq8Var = (sq8) obj;
                sq8Var.y = -1;
                sq8Var.w = i;
                sq8Var.s = 0.0f;
                sq8Var.V = null;
                sq8Var.e();
                break;
            case 8:
                ov8 ov8Var = (ov8) obj;
                ov8Var.I = null;
                ov8Var.Q.e1.delete(i);
                break;
            case 9:
                x89 x89Var = (x89) ((s42) obj).d;
                x89Var.b.remove(i);
                x89Var.d = true;
                x89Var.a.invalidate();
                break;
            case 10:
                em9 em9Var = (em9) obj;
                em9Var.a0 = i;
                em9Var.b0 = 0.0f;
                em9Var.requestLayout();
                em9Var.invalidate();
                break;
            case 11:
                mn9 mn9Var = (mn9) obj;
                mn9Var.b0 = i;
                mn9Var.c0 = 0.0f;
                View view = mn9Var.W;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                bka bkaVar = (bka) obj;
                bkaVar.e.S1.remove(i);
                bkaVar.a.invalidate();
                break;
        }
    }
}
