// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class dx1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ChatActivityEnterView c;

    public /* synthetic */ dx1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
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
                if (animator.equals(chatActivityEnterView.h3)) {
                    chatActivityEnterView.h3 = null;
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
        rx1 rx1Var;
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.c;
        switch (b) {
            case 0:
                chatActivityEnterView.x0 = this.b ? 1.0f : 0.0f;
                bz1 bz1Var = chatActivityEnterView.V0;
                if (bz1Var != null) {
                    bz1Var.Z();
                    break;
                }
                break;
            case 1:
                if (chatActivityEnterView.T7) {
                    chatActivityEnterView.l2.setVisibility(this.b ? 0 : 8);
                    break;
                }
                break;
            case 2:
                if (!this.b) {
                    int i = ChatActivityEnterView.X7;
                    chatActivityEnterView.s(1.0f);
                }
                chatActivityEnterView.R0.setRotation(0.0f);
                chatActivityEnterView.X5 = false;
                sz1 sz1Var = chatActivityEnterView.Z0;
                if (sz1Var != null) {
                    sz1Var.setScaleX(1.0f);
                    chatActivityEnterView.Z0.setScaleY(1.0f);
                }
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.P = false;
                    recordCircle.invalidate();
                }
                m0b m0bVar = chatActivityEnterView.L5;
                if (m0bVar != null) {
                    m0bVar.a();
                }
                Bitmap bitmap = chatActivityEnterView.O5;
                if (bitmap != null) {
                    bitmap.recycle();
                    chatActivityEnterView.O5 = null;
                    break;
                }
                break;
            case 3:
                if (animator.equals(chatActivityEnterView.h3)) {
                    chatActivityEnterView.e2.setVisibility(8);
                    if (this.b && (rx1Var = chatActivityEnterView.y2) != null) {
                        rx1Var.setVisibility(8);
                    }
                    chatActivityEnterView.h3 = null;
                    break;
                }
                break;
            default:
                chatActivityEnterView.B2 = null;
                if (!this.b) {
                    chatActivityEnterView.y2.setVisibility(8);
                    break;
                }
                break;
        }
    }

    public dx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 2;
        this.c = chatActivityEnterView;
    }
}
