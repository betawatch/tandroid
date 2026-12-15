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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ov7.e().k(ov7.m1, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                jwa jwaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    if (chatActivityEnterView.F7 == null) {
                        tz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (jwaVar != null) {
                    jwaVar.requestLayout();
                    jwaVar.setForeground(null);
                    jwaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.T0()) {
                    chatActivityEnterView.h2(0, chatActivityEnterView.U2, true, true);
                }
                uw1 uw1Var = chatActivityEnterView.s0;
                if (uw1Var != null) {
                    uw1Var.run();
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
                    zf4.b(sb.toString());
                    rVar.q();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).D0(i);
                break;
            case 6:
                xw8 xw8Var = (xw8) obj;
                xw8Var.y = -1;
                xw8Var.w = i;
                xw8Var.s = 0.0f;
                xw8Var.V = null;
                xw8Var.e();
                break;
            case 7:
                c29 c29Var = (c29) obj;
                c29Var.I = null;
                c29Var.Q.e1.delete(i);
                break;
            case 8:
                ef9 ef9Var = (ef9) ((e52) obj).d;
                ef9Var.b.remove(i);
                ef9Var.d = true;
                ef9Var.a.invalidate();
                break;
            case 9:
                ds9 ds9Var = (ds9) obj;
                ds9Var.a0 = i;
                ds9Var.b0 = 0.0f;
                ds9Var.requestLayout();
                ds9Var.invalidate();
                break;
            case 10:
                mt9 mt9Var = (mt9) obj;
                mt9Var.d0 = i;
                mt9Var.e0 = 0.0f;
                View view = mt9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                nqa nqaVar = (nqa) obj;
                nqaVar.e.U1.remove(i);
                nqaVar.a.invalidate();
                break;
        }
    }
}
