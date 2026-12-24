// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s62 extends bi9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ ChatAttachAlertPhotoLayout g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        this.g3 = chatAttachAlertPhotoLayout;
    }

    @Override // bi9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.f3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.g3;
                if (chatAttachAlertPhotoLayout.C0()) {
                    int itemDecorationCount = getItemDecorationCount();
                    for (int i = 0; i < itemDecorationCount; i++) {
                        Object b0 = b0(i);
                        if (b0 instanceof vp5) {
                            ((vp5) b0).e(canvas, rectF);
                        }
                    }
                    chatAttachAlertPhotoLayout.b1.a(canvas, rectF, j);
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

    @Override // bi9, vp5
    public final void a(erb erbVar, RectF rectF) {
        switch (this.f3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                if (!this.g3.C0()) {
                    super.a(erbVar, rectF);
                    break;
                } else {
                    erbVar.b = true;
                    break;
                }
            default:
                super.a(erbVar, rectF);
                break;
        }
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.f3) {
            case 1:
                super.dispatchDraw(canvas);
                tc5 tc5Var = this.g3.b1;
                if (tc5Var != null) {
                    tc5Var.a(canvas, null, getDrawingTime());
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.f3) {
            case 1:
                tc5 tc5Var = this.g3.b1;
                if (tc5Var == null || tc5Var.d || !tc5Var.b.g() || !(view.getLayoutParams() instanceof oi9)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.g3.d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.g3;
                pc5 pc5Var = chatAttachAlertPhotoLayout.a1;
                if (pc5Var != null) {
                    pc5Var.i();
                }
                chatAttachAlertPhotoLayout.W0();
                PhotoViewer.s0().s();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.g3.d.f3.b[0] - bm.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.f3) {
            case 0:
                if (!this.g3.V0) {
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
