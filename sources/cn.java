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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cn extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cn(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                yx0 yx0Var = (yx0) this.c;
                AnimatorSet animatorSet = yx0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yx0Var.y0 = null;
                    yx0Var.z0 = (byte) 0;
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
                ((gn) obj).u(i);
                break;
            case 1:
                ix0 ix0Var = (ix0) obj;
                Paint paint = ix0Var.R;
                paint.setColor(i);
                ix0Var.F();
                ix0Var.f.invalidate();
                bw bwVar = ix0Var.Z0;
                if (bwVar != null) {
                    bwVar.b(gl.B(paint.getColor()) <= 0.721f, false);
                    ix0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ix0Var.K();
                break;
            case 2:
                yx0 yx0Var = (yx0) obj;
                AnimatorSet animatorSet = yx0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yx0Var.y0 = null;
                    yx0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = yx0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(yx0Var, i);
                    }
                    gl.d3(new gs0(this, (byte) 6));
                }
                nr7.e().k(100, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                vra vraVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                bz1 bz1Var = chatActivityEnterView.V0;
                if (bz1Var != null) {
                    if (chatActivityEnterView.I7 == null) {
                        bz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (vraVar != null) {
                    vraVar.requestLayout();
                    vraVar.setForeground(null);
                    vraVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.U0()) {
                    chatActivityEnterView.i2(0, chatActivityEnterView.U2, true, true);
                }
                bw1 bw1Var = chatActivityEnterView.s0;
                if (bw1Var != null) {
                    bw1Var.run();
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
                    ae4.b(sb.toString());
                    rVar.q();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).D0(i);
                break;
            case 6:
                xs8 xs8Var = (xs8) obj;
                xs8Var.y = -1;
                xs8Var.w = i;
                xs8Var.s = 0.0f;
                xs8Var.V = null;
                xs8Var.e();
                break;
            case 7:
                rx8 rx8Var = (rx8) obj;
                rx8Var.I = null;
                rx8Var.Q.e1.delete(i);
                break;
            case 8:
                xa9 xa9Var = (xa9) ((m42) obj).d;
                xa9Var.b.remove(i);
                xa9Var.d = true;
                xa9Var.a.invalidate();
                break;
            case 9:
                eo9 eo9Var = (eo9) obj;
                eo9Var.a0 = i;
                eo9Var.b0 = 0.0f;
                eo9Var.requestLayout();
                eo9Var.invalidate();
                break;
            case 10:
                mp9 mp9Var = (mp9) obj;
                mp9Var.d0 = i;
                mp9Var.e0 = 0.0f;
                View view = mp9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                gma gmaVar = (gma) obj;
                gmaVar.e.S1.remove(i);
                gmaVar.a.invalidate();
                break;
        }
    }
}
