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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dp extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dp(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                d01 d01Var = (d01) this.c;
                AnimatorSet animatorSet = d01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d01Var.B0 = null;
                    d01Var.C0 = (byte) 0;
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
                ((hp) obj).u(i);
                break;
            case 1:
                nz0 nz0Var = (nz0) obj;
                Paint paint = nz0Var.U;
                paint.setColor(i);
                nz0Var.F();
                nz0Var.f.invalidate();
                zx zxVar = nz0Var.c1;
                if (zxVar != null) {
                    zxVar.b(an.B(paint.getColor()) <= 0.721f, false);
                    nz0Var.c1.setBackgroundColor(paint.getColor());
                }
                nz0Var.K();
                break;
            case 2:
                d01 d01Var = (d01) obj;
                AnimatorSet animatorSet = d01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d01Var.B0 = null;
                    d01Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = d01Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(d01Var, i);
                    }
                    an.h3(new lu0(this, (byte) 8));
                }
                q28.e().k(q28.m1, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                c5b c5bVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                i12 i12Var = chatActivityEnterView.Y0;
                if (i12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        i12Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (c5bVar != null) {
                    c5bVar.requestLayout();
                    c5bVar.setForeground(null);
                    c5bVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.Z0()) {
                    chatActivityEnterView.o2(0, chatActivityEnterView.X2, true, true);
                }
                ey1 ey1Var = chatActivityEnterView.v0;
                if (ey1Var != null) {
                    ey1Var.run();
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
                    lk4.b(sb.toString());
                    sVar.B();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).E0(i);
                break;
            case 6:
                g49 g49Var = (g49) obj;
                g49Var.y = -1;
                g49Var.w = i;
                g49Var.s = 0.0f;
                g49Var.b0 = null;
                g49Var.e();
                break;
            case 7:
                h99 h99Var = (h99) obj;
                h99Var.L = null;
                h99Var.T.h1.delete(i);
                break;
            case 8:
                um9 um9Var = (um9) ((v62) obj).d;
                um9Var.b.remove(i);
                um9Var.d = true;
                um9Var.a.invalidate();
                break;
            case 9:
                rz9 rz9Var = (rz9) obj;
                rz9Var.d0 = i;
                rz9Var.e0 = 0.0f;
                rz9Var.requestLayout();
                rz9Var.invalidate();
                break;
            case 10:
                a1a a1aVar = (a1a) obj;
                a1aVar.g0 = i;
                a1aVar.h0 = 0.0f;
                View view = a1aVar.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                vya vyaVar = (vya) obj;
                vyaVar.e.F1.remove(i);
                vyaVar.a.invalidate();
                break;
        }
    }
}
