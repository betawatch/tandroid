// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a82 extends bn9 {
    public final /* synthetic */ byte j3;
    public final /* synthetic */ ChatAttachAlertPhotoLayout k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.j3 = b;
        this.k3 = chatAttachAlertPhotoLayout;
    }

    @Override // bn9
    public final void P0(Canvas canvas, RectF rectF, long j) {
        switch (this.j3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.k3;
                if (chatAttachAlertPhotoLayout.C0()) {
                    int itemDecorationCount = getItemDecorationCount();
                    for (int i = 0; i < itemDecorationCount; i++) {
                        Object b0 = b0(i);
                        if (b0 instanceof cu5) {
                            ((cu5) b0).e(canvas, rectF);
                        }
                    }
                    chatAttachAlertPhotoLayout.e1.a(canvas, rectF, j);
                    break;
                } else {
                    super.P0(canvas, rectF, j);
                    break;
                }
            default:
                super.P0(canvas, rectF, j);
                break;
        }
    }

    @Override // bn9, cu5
    public final void a(xwb xwbVar, RectF rectF) {
        switch (this.j3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!this.k3.C0()) {
                    super.a(xwbVar, rectF);
                    break;
                } else {
                    xwbVar.b = true;
                    break;
                }
            default:
                super.a(xwbVar, rectF);
                break;
        }
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.j3) {
            case 1:
                super.dispatchDraw(canvas);
                dh5 dh5Var = this.k3.e1;
                if (dh5Var != null) {
                    dh5Var.a(canvas, null, getDrawingTime());
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.j3) {
            case 1:
                dh5 dh5Var = this.k3.e1;
                if (dh5Var == null || dh5Var.d || !dh5Var.b.g() || !(view.getLayoutParams() instanceof on9)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.j3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.k3.d.i3.b[0] - cm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.j3) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.k3;
                zg5 zg5Var = chatAttachAlertPhotoLayout.d1;
                if (zg5Var != null) {
                    zg5Var.i();
                }
                chatAttachAlertPhotoLayout.W0();
                PhotoViewer.q0().r();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.j3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.k3.d.i3.b[0] - cm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.j3) {
            case 0:
                if (!this.k3.Y0) {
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
