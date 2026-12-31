// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n52 extends rb9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ ChatAttachAlertPhotoLayout j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.i3 = b;
        this.j3 = chatAttachAlertPhotoLayout;
    }

    @Override // rb9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.i3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.j3;
                if (chatAttachAlertPhotoLayout.B0()) {
                    int itemDecorationCount = getItemDecorationCount();
                    for (int i = 0; i < itemDecorationCount; i++) {
                        Object b0 = b0(i);
                        if (b0 instanceof hm5) {
                            ((hm5) b0).e(canvas, rectF);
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

    @Override // rb9, hm5
    public final void a(thb thbVar, RectF rectF) {
        switch (this.i3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!this.j3.B0()) {
                    super.a(thbVar, rectF);
                    break;
                } else {
                    thbVar.b = true;
                    break;
                }
            default:
                super.a(thbVar, rectF);
                break;
        }
    }

    @Override // rb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                super.dispatchDraw(canvas);
                fb5 fb5Var = this.j3.e1;
                if (fb5Var != null) {
                    fb5Var.a(canvas, null, getDrawingTime());
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 1:
                fb5 fb5Var = this.j3.e1;
                if (fb5Var == null || fb5Var.d || !fb5Var.b.g() || !(view.getLayoutParams() instanceof dc9)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.j3.d.i3.b[0] - pm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.j3;
                bb5 bb5Var = chatAttachAlertPhotoLayout.d1;
                if (bb5Var != null) {
                    bb5Var.i();
                }
                chatAttachAlertPhotoLayout.W0();
                PhotoViewer.q0().s();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.j3.d.i3.b[0] - pm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
