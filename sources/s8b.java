// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class s8b extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final /* synthetic */ e9b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8b(e9b e9bVar, Activity activity) {
        super(activity);
        this.d = e9bVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || !canvas.isHardwareAccelerated() || pm.n0) {
            z = false;
            canvas2 = canvas;
        } else {
            RenderNode renderNode = this.c;
            if (renderNode == null) {
                renderNode = new RenderNode("StoryRecorder.PreviewView");
                this.c = renderNode;
            }
            renderNode.setPosition(0, 0, getWidth(), getHeight());
            canvas2 = this.c.beginRecording();
            z = true;
        }
        super.dispatchDraw(canvas2);
        if (!z || i < 31) {
            return;
        }
        this.c.endRecording();
        kn0 kn0Var = this.d.v0;
        if (kn0Var != null) {
            kn0Var.g(this, this.c);
        }
        canvas.drawRenderNode(this.c);
    }

    @Override // android.view.View
    public final void invalidate() {
        ValueAnimator valueAnimator = this.d.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            int M = i6 - pm.M(120.0f);
            int M2 = pm.M(40.0f);
            Rect rect = this.a;
            rect.set(0, M, M2, i6);
            int M3 = i5 - pm.M(40.0f);
            int M4 = i6 - pm.M(120.0f);
            Rect rect2 = this.b;
            rect2.set(M3, M4, i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        e9b e9bVar = this.d;
        gb8 gb8Var = e9bVar.J1;
        if (gb8Var != null) {
            float measuredWidth = gb8Var.getMeasuredWidth();
            float measuredHeight = e9bVar.J1.getMeasuredHeight();
            z69 z69Var = gb8Var.e;
            z69Var.a = 0.0f;
            z69Var.b = 0.0f;
            z69Var.c = measuredWidth;
            z69Var.d = measuredHeight;
        }
        eb8 eb8Var = e9bVar.I1;
        if (eb8Var != null) {
            float measuredWidth2 = eb8Var.getMeasuredWidth();
            float measuredHeight2 = e9bVar.I1.getMeasuredHeight();
            ala alaVar = eb8Var.d;
            alaVar.a = measuredWidth2;
            alaVar.b = measuredHeight2;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b9b b9bVar = this.d.z2;
        if (b9bVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        b9bVar.h(motionEvent);
        return true;
    }
}
