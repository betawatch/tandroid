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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class so extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ so(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                ny0 ny0Var = (ny0) this.c;
                AnimatorSet animatorSet = ny0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ny0Var.B0 = null;
                    ny0Var.C0 = (byte) 0;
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
                ((wo) obj).u(i);
                break;
            case 1:
                xx0 xx0Var = (xx0) obj;
                Paint paint = xx0Var.U;
                paint.setColor(i);
                xx0Var.F();
                xx0Var.f.invalidate();
                hx hxVar = xx0Var.c1;
                if (hxVar != null) {
                    hxVar.b(pm.B(paint.getColor()) <= 0.721f, false);
                    xx0Var.c1.setBackgroundColor(paint.getColor());
                }
                xx0Var.K();
                break;
            case 2:
                ny0 ny0Var = (ny0) obj;
                AnimatorSet animatorSet = ny0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ny0Var.B0 = null;
                    ny0Var.C0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = ny0Var.N;
                    if (onClickListener != null) {
                        onClickListener.onClick(ny0Var, i);
                    }
                    pm.h3(new zs0(this, (byte) 8));
                }
                jq7.e().k(jq7.m1, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                gla glaVar = chatActivityEnterView.e2;
                chatActivityEnterView.s4 = false;
                chatActivityEnterView.t4 = null;
                ay1 ay1Var = chatActivityEnterView.Y0;
                if (ay1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        ay1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.Y0.setLayerType(0, null);
                }
                if (glaVar != null) {
                    glaVar.requestLayout();
                    glaVar.setForeground(null);
                    glaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.r3 && chatActivityEnterView.a1()) {
                    chatActivityEnterView.p2(0, chatActivityEnterView.X2, true, true);
                }
                xu1 xu1Var = chatActivityEnterView.v0;
                if (xu1Var != null) {
                    xu1Var.run();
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
                    xc4.b(sb.toString());
                    sVar.B();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).E0(i);
                break;
            case 6:
                fq8 fq8Var = (fq8) obj;
                fq8Var.y = -1;
                fq8Var.w = i;
                fq8Var.s = 0.0f;
                fq8Var.b0 = null;
                fq8Var.e();
                break;
            case 7:
                ru8 ru8Var = (ru8) obj;
                ru8Var.L = null;
                ru8Var.T.h1.delete(i);
                break;
            case 8:
                f79 f79Var = (f79) ((i32) obj).d;
                f79Var.b.remove(i);
                f79Var.d = true;
                f79Var.a.invalidate();
                break;
            case 9:
                ij9 ij9Var = (ij9) obj;
                ij9Var.d0 = i;
                ij9Var.e0 = 0.0f;
                ij9Var.requestLayout();
                ij9Var.invalidate();
                break;
            case 10:
                nk9 nk9Var = (nk9) obj;
                nk9Var.g0 = i;
                nk9Var.h0 = 0.0f;
                View view = nk9Var.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                sfa sfaVar = (sfa) obj;
                sfaVar.e.F1.remove(i);
                sfaVar.a.invalidate();
                break;
        }
    }
}
