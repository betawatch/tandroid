package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class u extends FrameLayout {
    public boolean a;
    public final RectF b;
    public Boolean c;
    public final /* synthetic */ ThemeEditorView.EditorAlert d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context);
        this.d = editorAlert;
        this.a = false;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ThemeEditorView.EditorAlert editorAlert = this.d;
        Drawable drawable = editorAlert.t1;
        int M = gl.M(6.0f) + (editorAlert.u1 - editorAlert.r0);
        int M2 = (editorAlert.u1 - editorAlert.r0) - gl.M(13.0f);
        int M3 = gl.M(30.0f) + getMeasuredHeight();
        int i2 = editorAlert.r0;
        int i3 = M3 + i2;
        if (editorAlert.V) {
            i = 0;
            f = 1.0f;
        } else {
            int i4 = gl.m;
            M2 += i4;
            M += i4;
            i3 -= i4;
            int i5 = i4 << 1;
            if (M2 + i2 < i5) {
                int min = Math.min(i4, (i5 - M2) - i2);
                M2 -= min;
                i3 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / gl.m);
            } else {
                f = 1.0f;
            }
            int i6 = editorAlert.r0;
            int i7 = M2 + i6;
            int i8 = gl.m;
            i = i7 < i8 ? Math.min(i8, (i8 - M2) - i6) : 0;
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            etb.s0.setColor(-1);
            rectF.set(editorAlert.s0, editorAlert.r0 + M2, getMeasuredWidth() - editorAlert.s0, gl.M(24.0f) + editorAlert.r0 + M2);
            canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, etb.s0);
        }
        int M4 = gl.M(36.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M, (getMeasuredWidth() + M4) / 2, gl.M(4.0f) + M);
        etb.s0.setColor(-1973016);
        etb.s0.setAlpha((int) (editorAlert.i1.getAlpha() * 255.0f));
        canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), etb.s0);
        if (i > 0) {
            etb.s0.setColor(etb.w0(null, etb.h5, false));
            canvas.drawRect(editorAlert.s0, gl.m - i, getMeasuredWidth() - editorAlert.s0, gl.m, etb.s0);
        }
        boolean z = i > gl.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            int i9 = etb.h5;
            int i10 = ThemeEditorView.EditorAlert.C1;
            boolean z2 = gl.B(etb.v0(i9, editorAlert.H0)) > 0.721f;
            boolean z3 = gl.B(etb.v(etb.v0(etb.s8, editorAlert.H0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(editorAlert.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ThemeEditorView.EditorAlert editorAlert = this.d;
            if (editorAlert.u1 != 0 && motionEvent.getY() < editorAlert.u1) {
                editorAlert.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = ThemeEditorView.EditorAlert.C1;
        this.d.B0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ThemeEditorView.EditorAlert editorAlert = this.d;
        v vVar = editorAlert.i1;
        int i3 = ThemeEditorView.EditorAlert.C1;
        if (!editorAlert.V) {
            this.a = true;
            int i4 = editorAlert.s0;
            setPadding(i4, gl.m, i4, 0);
            this.a = false;
        }
        int M = (gl.M(8.0f) + (size2 - gl.m)) - Math.min(size, size2 - gl.m);
        if (vVar.getPaddingTop() != M) {
            this.a = true;
            vVar.getPaddingTop();
            vVar.setPadding(0, M, 0, gl.M(48.0f));
            if (editorAlert.h1.getVisibility() == 0) {
                editorAlert.setScrollOffsetY(vVar.getPaddingTop());
                editorAlert.w1 = 0;
            }
            this.a = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
