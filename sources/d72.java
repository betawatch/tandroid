// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class d72 extends CameraView {
    public final a00 a;
    public boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new a00((byte) 4);
    }

    @Override // org.telegram.messenger.camera.CameraView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (bm.n0) {
            return;
        }
        if (this.b || (!chatAttachAlertPhotoLayout.p0 && chatAttachAlertPhotoLayout.n0)) {
            super.dispatchDraw(canvas);
            return;
        }
        float translationY = (u22Var.d.getTranslationY() + u22Var.P1[1]) - getTranslationY();
        wc1 wc1Var = u22Var.G4;
        int min = (int) Math.min(translationY - (wc1Var != null ? wc1Var.d() + bm.M(8.0f) : 0.0f), getMeasuredHeight());
        boolean z = chatAttachAlertPhotoLayout.p0;
        if (z) {
            rectF = bm.P;
            rectF.set(ho4.z(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.M1), Math.max(chatAttachAlertPhotoLayout.J1, chatAttachAlertPhotoLayout.v0(this)), chatAttachAlertPhotoLayout.L1, Math.min(bm.V1(Math.min(min, chatAttachAlertPhotoLayout.K1), getMeasuredHeight(), chatAttachAlertPhotoLayout.q0), chatAttachAlertPhotoLayout.u0(this)));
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
        b41.a(chatAttachAlertPhotoLayout.e0, this.a);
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
        e72 e72Var = chatAttachAlertPhotoLayout.f0;
        if (e72Var != null) {
            int i = e72Var.e;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = e72Var.f;
            if (i == chatAttachAlertPhotoLayout2.d.M4 && e72Var.l()) {
                chatAttachAlertPhotoLayout2.o();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b41.h(this.c.e0);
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
