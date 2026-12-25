// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g92 extends CameraView {
    public final f10 a;
    public boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new f10((byte) 4);
    }

    @Override // org.telegram.messenger.camera.CameraView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        if (cn.n0) {
            return;
        }
        if (this.b || (!chatAttachAlertPhotoLayout.s0 && chatAttachAlertPhotoLayout.q0)) {
            super.dispatchDraw(canvas);
            return;
        }
        float translationY = (y42Var.d.getTranslationY() + y42Var.S1[1]) - getTranslationY();
        ne1 ne1Var = y42Var.J4;
        int min = (int) Math.min(translationY - (ne1Var != null ? ne1Var.d() + cn.M(8.0f) : 0.0f), getMeasuredHeight());
        boolean z = chatAttachAlertPhotoLayout.s0;
        if (z) {
            rectF = cn.P;
            rectF.set(pl4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.v0(this)), chatAttachAlertPhotoLayout.O1, Math.min(cn.V1(Math.min(min, chatAttachAlertPhotoLayout.N1), getMeasuredHeight(), chatAttachAlertPhotoLayout.t0), chatAttachAlertPhotoLayout.t0(this)));
        } else if (!z && !chatAttachAlertPhotoLayout.q0) {
            cn.P.set(0.0f, chatAttachAlertPhotoLayout.o0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
            return;
        } else {
            rectF = cn.P;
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
        u51.a(chatAttachAlertPhotoLayout.h0, this.a);
        chatAttachAlertPhotoLayout.T.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.q0 || chatAttachAlertPhotoLayout.s0) {
            return;
        }
        chatAttachAlertPhotoLayout.T.invalidate();
        h92 h92Var = chatAttachAlertPhotoLayout.i0;
        if (h92Var != null) {
            int i = h92Var.e;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = h92Var.f;
            if (i == chatAttachAlertPhotoLayout2.d.P4 && h92Var.l()) {
                chatAttachAlertPhotoLayout2.o();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u51.h(this.c.h0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.c.T.invalidate();
    }

    @Override // org.telegram.messenger.camera.CameraView
    public final void showTexture(boolean z, boolean z2) {
        super.showTexture(z, z2);
        this.c.T.invalidate();
    }
}
