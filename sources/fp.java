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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fp extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fp(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                i01 i01Var = (i01) this.c;
                AnimatorSet animatorSet = i01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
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
                ((jp) obj).u(i);
                break;
            case 1:
                sz0 sz0Var = (sz0) obj;
                Paint paint = sz0Var.U;
                paint.setColor(i);
                sz0Var.F();
                sz0Var.f.invalidate();
                cy cyVar = sz0Var.c1;
                if (cyVar != null) {
                    cyVar.b(cn.B(paint.getColor()) <= 0.721f, false);
                    sz0Var.c1.setBackgroundColor(paint.getColor());
                }
                sz0Var.K();
                break;
            case 2:
                i01 i01Var = (i01) obj;
                AnimatorSet animatorSet = i01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = i01Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(i01Var, i);
                    }
                    cn.g3(new qu0(this, (byte) 8));
                }
                j38.e().k(j38.m1, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                i6b i6bVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                q12 q12Var = chatActivityEnterView.Y0;
                if (q12Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        q12Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (i6bVar != null) {
                    i6bVar.requestLayout();
                    i6bVar.setForeground(null);
                    i6bVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.Z0()) {
                    chatActivityEnterView.o2(0, chatActivityEnterView.X2, true, true);
                }
                my1 my1Var = chatActivityEnterView.v0;
                if (my1Var != null) {
                    my1Var.run();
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
                    tk4.b(sb.toString());
                    sVar.A();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).E0(i);
                break;
            case 6:
                k59 k59Var = (k59) obj;
                k59Var.y = -1;
                k59Var.w = i;
                k59Var.s = 0.0f;
                k59Var.b0 = null;
                k59Var.e();
                break;
            case 7:
                ka9 ka9Var = (ka9) obj;
                ka9Var.L = null;
                ka9Var.T.h1.delete(i);
                break;
            case 8:
                zn9 zn9Var = (zn9) ((d72) obj).d;
                zn9Var.b.remove(i);
                zn9Var.d = true;
                zn9Var.a.invalidate();
                break;
            case 9:
                y0a y0aVar = (y0a) obj;
                y0aVar.d0 = i;
                y0aVar.e0 = 0.0f;
                y0aVar.requestLayout();
                y0aVar.invalidate();
                break;
            case 10:
                g2a g2aVar = (g2a) obj;
                g2aVar.g0 = i;
                g2aVar.h0 = 0.0f;
                View view = g2aVar.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                c0b c0bVar = (c0b) obj;
                c0bVar.e.F1.remove(i);
                c0bVar.a.invalidate();
                break;
        }
    }
}
