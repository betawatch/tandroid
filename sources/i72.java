// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i72 extends CameraView {
    public final zz a;
    public boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new zz((byte) 5);
    }

    @Override // org.telegram.messenger.camera.CameraView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (bm.n0) {
            return;
        }
        if (this.b || (!chatAttachAlertPhotoLayout.p0 && chatAttachAlertPhotoLayout.n0)) {
            super.dispatchDraw(canvas);
            return;
        }
        float translationY = (b32Var.d.getTranslationY() + b32Var.P1[1]) - getTranslationY();
        zc1 zc1Var = b32Var.G4;
        int min = (int) Math.min(translationY - (zc1Var != null ? zc1Var.d() + bm.M(8.0f) : 0.0f), getMeasuredHeight());
        boolean z = chatAttachAlertPhotoLayout.p0;
        if (z) {
            rectF = bm.P;
            rectF.set(jo4.z(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.S1), Math.max(chatAttachAlertPhotoLayout.P1, chatAttachAlertPhotoLayout.w0(this)), chatAttachAlertPhotoLayout.R1, Math.min(bm.U1(Math.min(min, chatAttachAlertPhotoLayout.Q1), getMeasuredHeight(), chatAttachAlertPhotoLayout.q0), chatAttachAlertPhotoLayout.v0(this)));
        } else if (!z && !chatAttachAlertPhotoLayout.n0) {
            bm.P.set(0.0f, chatAttachAlertPhotoLayout.l0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
            return;
        } else {
            rectF = bm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
        }
        canvas.save();
        canvas.clipRect(rectF);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.messenger.camera.CameraView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        e41.a(chatAttachAlertPhotoLayout.e0, this.a);
        chatAttachAlertPhotoLayout.Q.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.n0 || chatAttachAlertPhotoLayout.p0) {
            return;
        }
        chatAttachAlertPhotoLayout.Q.invalidate();
        j72 j72Var = chatAttachAlertPhotoLayout.f0;
        if (j72Var != null) {
            int i = j72Var.e;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j72Var.f;
            if (i == chatAttachAlertPhotoLayout2.d.M4 && j72Var.l()) {
                chatAttachAlertPhotoLayout2.o();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e41.h(this.c.e0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.c.Q.invalidate();
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void showTexture(boolean z, boolean z2) {
        super.showTexture(z, z2);
        this.c.Q.invalidate();
    }
}
