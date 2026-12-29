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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                ex7.e().k(ex7.m1, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                uwa uwaVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                pz1 pz1Var = chatActivityEnterView.Y0;
                if (pz1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        pz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (uwaVar != null) {
                    uwaVar.requestLayout();
                    uwaVar.setForeground(null);
                    uwaVar.setWillNotDraw(false);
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
                if (i == sVar.y0) {
                    sVar.w0 = true;
                    sVar.k0 = null;
                    StringBuilder sb = new StringBuilder("RoundVideo camera flip visual animation completed: elapsedMs=");
                    cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                    sb.append(cameraFlipElapsedMs);
                    ug4.b(sb.toString());
                    sVar.B();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).E0(i);
                break;
            case 6:
                iy8 iy8Var = (iy8) obj;
                iy8Var.y = -1;
                iy8Var.w = i;
                iy8Var.s = 0.0f;
                iy8Var.b0 = null;
                iy8Var.e();
                break;
            case 7:
                d39 d39Var = (d39) obj;
                d39Var.L = null;
                d39Var.T.h1.delete(i);
                break;
            case 8:
                hg9 hg9Var = (hg9) ((z42) obj).d;
                hg9Var.b.remove(i);
                hg9Var.d = true;
                hg9Var.a.invalidate();
                break;
            case 9:
                ct9 ct9Var = (ct9) obj;
                ct9Var.d0 = i;
                ct9Var.e0 = 0.0f;
                ct9Var.requestLayout();
                ct9Var.invalidate();
                break;
            case 10:
                ku9 ku9Var = (ku9) obj;
                ku9Var.g0 = i;
                ku9Var.h0 = 0.0f;
                View view = ku9Var.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                wqa wqaVar = (wqa) obj;
                wqaVar.e.F1.remove(i);
                wqaVar.a.invalidate();
                break;
        }
    }
}
