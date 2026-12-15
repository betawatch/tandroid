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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                vy0 vy0Var = (vy0) this.c;
                AnimatorSet animatorSet = vy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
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
                fy0 fy0Var = (fy0) obj;
                Paint paint = fy0Var.R;
                paint.setColor(i);
                fy0Var.F();
                fy0Var.f.invalidate();
                zw zwVar = fy0Var.Z0;
                if (zwVar != null) {
                    zwVar.b(bm.B(paint.getColor()) <= 0.721f, false);
                    fy0Var.Z0.setBackgroundColor(paint.getColor());
                }
                fy0Var.K();
                break;
            case 2:
                vy0 vy0Var = (vy0) obj;
                AnimatorSet animatorSet = vy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = vy0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(vy0Var, i);
                    }
                    bm.f3(new ct0(this, (byte) 7));
                }
                uv7.e().k(uv7.m1, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                pwa pwaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    if (chatActivityEnterView.F7 == null) {
                        tz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (pwaVar != null) {
                    pwaVar.requestLayout();
                    pwaVar.setForeground(null);
                    pwaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.T0()) {
                    chatActivityEnterView.h2(0, chatActivityEnterView.U2, true, true);
                }
                vw1 vw1Var = chatActivityEnterView.s0;
                if (vw1Var != null) {
                    vw1Var.run();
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
                    cg4.b(sb.toString());
                    rVar.q();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).D0(i);
                break;
            case 6:
                dx8 dx8Var = (dx8) obj;
                dx8Var.y = -1;
                dx8Var.w = i;
                dx8Var.s = 0.0f;
                dx8Var.V = null;
                dx8Var.e();
                break;
            case 7:
                i29 i29Var = (i29) obj;
                i29Var.I = null;
                i29Var.Q.e1.delete(i);
                break;
            case 8:
                kf9 kf9Var = (kf9) ((e52) obj).d;
                kf9Var.b.remove(i);
                kf9Var.d = true;
                kf9Var.a.invalidate();
                break;
            case 9:
                js9 js9Var = (js9) obj;
                js9Var.a0 = i;
                js9Var.b0 = 0.0f;
                js9Var.requestLayout();
                js9Var.invalidate();
                break;
            case 10:
                st9 st9Var = (st9) obj;
                st9Var.d0 = i;
                st9Var.e0 = 0.0f;
                View view = st9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                tqa tqaVar = (tqa) obj;
                tqaVar.e.U1.remove(i);
                tqaVar.a.invalidate();
                break;
        }
    }
}
