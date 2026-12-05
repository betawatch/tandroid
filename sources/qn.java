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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qn extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qn(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                ly0 ly0Var = (ly0) this.c;
                AnimatorSet animatorSet = ly0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ly0Var.y0 = null;
                    ly0Var.z0 = (byte) 0;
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
                ((un) obj).u(i);
                break;
            case 1:
                vx0 vx0Var = (vx0) obj;
                Paint paint = vx0Var.R;
                paint.setColor(i);
                vx0Var.F();
                vx0Var.f.invalidate();
                pw pwVar = vx0Var.Z0;
                if (pwVar != null) {
                    pwVar.b(pl.B(paint.getColor()) <= 0.721f, false);
                    vx0Var.Z0.setBackgroundColor(paint.getColor());
                }
                vx0Var.K();
                break;
            case 2:
                ly0 ly0Var = (ly0) obj;
                AnimatorSet animatorSet = ly0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ly0Var.y0 = null;
                    ly0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = ly0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(ly0Var, i);
                    }
                    pl.e3(new ts0(this, (byte) 6));
                }
                rt7.e().k(rt7.m1, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                bua buaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                oz1 oz1Var = chatActivityEnterView.V0;
                if (oz1Var != null) {
                    if (chatActivityEnterView.J7 == null) {
                        oz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (buaVar != null) {
                    buaVar.requestLayout();
                    buaVar.setForeground(null);
                    buaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.T0()) {
                    chatActivityEnterView.h2(0, chatActivityEnterView.U2, true, true);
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
                    ef4.b(sb.toString());
                    rVar.q();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).D0(i);
                break;
            case 6:
                wu8 wu8Var = (wu8) obj;
                wu8Var.y = -1;
                wu8Var.w = i;
                wu8Var.s = 0.0f;
                wu8Var.V = null;
                wu8Var.e();
                break;
            case 7:
                rz8 rz8Var = (rz8) obj;
                rz8Var.I = null;
                rz8Var.Q.e1.delete(i);
                break;
            case 8:
                yc9 yc9Var = (yc9) ((z42) obj).d;
                yc9Var.b.remove(i);
                yc9Var.d = true;
                yc9Var.a.invalidate();
                break;
            case 9:
                aq9 aq9Var = (aq9) obj;
                aq9Var.a0 = i;
                aq9Var.b0 = 0.0f;
                aq9Var.requestLayout();
                aq9Var.invalidate();
                break;
            case 10:
                ir9 ir9Var = (ir9) obj;
                ir9Var.d0 = i;
                ir9Var.e0 = 0.0f;
                View view = ir9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                eoa eoaVar = (eoa) obj;
                eoaVar.e.U1.remove(i);
                eoaVar.a.invalidate();
                break;
        }
    }
}
