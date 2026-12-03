// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c72 extends CameraView {
    public final nz a;
    public boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new nz((byte) 5);
    }

    @Override // org.telegram.messenger.camera.CameraView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (ol.m0) {
            return;
        }
        if (this.b || (!chatAttachAlertPhotoLayout.p0 && chatAttachAlertPhotoLayout.n0)) {
            super.dispatchDraw(canvas);
            return;
        }
        float translationY = (w22Var.d.getTranslationY() + w22Var.P1[1]) - getTranslationY();
        lc1 lc1Var = w22Var.G4;
        int min = (int) Math.min(translationY - (lc1Var != null ? lc1Var.d() + ol.M(8.0f) : 0.0f), getMeasuredHeight());
        boolean z = chatAttachAlertPhotoLayout.p0;
        if (z) {
            rectF = ol.P;
            rectF.set(ig4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(this)), chatAttachAlertPhotoLayout.F1, Math.min(ol.S1(Math.min(min, chatAttachAlertPhotoLayout.E1), getMeasuredHeight(), chatAttachAlertPhotoLayout.q0), chatAttachAlertPhotoLayout.q0(this)));
        } else if (!z && !chatAttachAlertPhotoLayout.n0) {
            ol.P.set(0.0f, chatAttachAlertPhotoLayout.l0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
            return;
        } else {
            rectF = ol.P;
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
        t31.a(chatAttachAlertPhotoLayout.e0, this.a);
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
        d72 d72Var = chatAttachAlertPhotoLayout.f0;
        if (d72Var != null) {
            int i = d72Var.e;
            w22 w22Var = d72Var.f.d;
            if (i == w22Var.M4 && d72Var.i()) {
                w22Var.e.g();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t31.h(this.c.e0);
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
