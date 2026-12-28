// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q62 extends kf9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ ChatAttachAlertPhotoLayout j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.i3 = b;
        this.j3 = chatAttachAlertPhotoLayout;
    }

    @Override // kf9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.i3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.j3;
                if (chatAttachAlertPhotoLayout.C0()) {
                    int itemDecorationCount = getItemDecorationCount();
                    for (int i = 0; i < itemDecorationCount; i++) {
                        Object b0 = b0(i);
                        if (b0 instanceof lp5) {
                            ((lp5) b0).e(canvas, rectF);
                        }
                    }
                    chatAttachAlertPhotoLayout.e1.a(canvas, rectF, j);
                    break;
                } else {
                    super.Q0(canvas, rectF, j);
                    break;
                }
            default:
                super.Q0(canvas, rectF, j);
                break;
        }
    }

    @Override // kf9, lp5
    public final void a(wmb wmbVar, RectF rectF) {
        switch (this.i3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!this.j3.C0()) {
                    super.a(wmbVar, rectF);
                    break;
                } else {
                    wmbVar.b = true;
                    break;
                }
            default:
                super.a(wmbVar, rectF);
                break;
        }
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                super.dispatchDraw(canvas);
                xd5 xd5Var = this.j3.e1;
                if (xd5Var != null) {
                    xd5Var.a(canvas, null, getDrawingTime());
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 1:
                xd5 xd5Var = this.j3.e1;
                if (xd5Var == null || xd5Var.d || !xd5Var.b.g() || !(view.getLayoutParams() instanceof wf9)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.j3.d.i3.b[0] - nm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.j3;
                td5 td5Var = chatAttachAlertPhotoLayout.d1;
                if (td5Var != null) {
                    td5Var.i();
                }
                chatAttachAlertPhotoLayout.W0();
                PhotoViewer.s0().s();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.j3.d.i3.b[0] - nm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!this.j3.Y0) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }
}
