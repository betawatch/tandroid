// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qx1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ChatActivityEnterView c;

    public /* synthetic */ qx1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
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
        ey1 ey1Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.c;
        switch (b) {
            case 0:
                chatActivityEnterView.A0 = this.b ? 1.0f : 0.0f;
                pz1 pz1Var = chatActivityEnterView.Y0;
                if (pz1Var != null) {
                    pz1Var.Z();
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
                i02 i02Var = chatActivityEnterView.c1;
                if (i02Var != null) {
                    i02Var.setScaleX(1.0f);
                    chatActivityEnterView.c1.setScaleY(1.0f);
                }
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.S = false;
                    recordCircle.invalidate();
                }
                k5b k5bVar = chatActivityEnterView.O5;
                if (k5bVar != null) {
                    k5bVar.a();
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
                    if (this.b && (ey1Var = chatActivityEnterView.B2) != null) {
                        ey1Var.setVisibility(8);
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

    public qx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 2;
        this.c = chatActivityEnterView;
    }
}
