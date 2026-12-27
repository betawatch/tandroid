// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jz1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ChatActivityEnterView c;

    public /* synthetic */ jz1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.c = chatActivityEnterView;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b = true;
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = this.c;
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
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
        yz1 yz1Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.c;
        switch (b) {
            case 0:
                chatActivityEnterView.A0 = this.b ? 1.0f : 0.0f;
                j12 j12Var = chatActivityEnterView.Y0;
                if (j12Var != null) {
                    j12Var.Y();
                    break;
                }
                break;
            case 1:
                if (chatActivityEnterView.o9) {
                    chatActivityEnterView.o2.setVisibility(this.b ? 0 : 8);
                    break;
                }
                break;
            case 2:
                if (!this.b) {
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.u(1.0f);
                }
                chatActivityEnterView.U0.setRotation(0.0f);
                chatActivityEnterView.a6 = false;
                c22 c22Var = chatActivityEnterView.c1;
                if (c22Var != null) {
                    c22Var.setScaleX(1.0f);
                    chatActivityEnterView.c1.setScaleY(1.0f);
                }
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.S = false;
                    recordCircle.invalidate();
                }
                veb vebVar = chatActivityEnterView.O5;
                if (vebVar != null) {
                    vebVar.a();
                }
                Bitmap bitmap = chatActivityEnterView.R5;
                if (bitmap != null) {
                    bitmap.recycle();
                    chatActivityEnterView.R5 = null;
                    break;
                }
                break;
            case 3:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.h2.setVisibility(8);
                    if (this.b && (yz1Var = chatActivityEnterView.B2) != null) {
                        yz1Var.setVisibility(8);
                    }
                    chatActivityEnterView.k3 = null;
                    break;
                }
                break;
            default:
                chatActivityEnterView.E2 = null;
                if (!this.b) {
                    chatActivityEnterView.B2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    public jz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 2;
        this.c = chatActivityEnterView;
    }
}
