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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v extends FrameLayout {
    public boolean a;
    public final RectF b;
    public Boolean c;
    public final /* synthetic */ ThemeEditorView.EditorAlert d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ThemeEditorView.EditorAlert editorAlert, Context context) {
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
        Drawable drawable = editorAlert.w1;
        int M = nm.M(6.0f) + (editorAlert.x1 - editorAlert.u0);
        int M2 = (editorAlert.x1 - editorAlert.u0) - nm.M(13.0f);
        int M3 = nm.M(30.0f) + getMeasuredHeight();
        int i2 = editorAlert.u0;
        int i3 = M3 + i2;
        if (editorAlert.Y) {
            i = 0;
            f = 1.0f;
        } else {
            int i4 = nm.m;
            M2 += i4;
            M += i4;
            i3 -= i4;
            int i5 = i4 << 1;
            if (M2 + i2 < i5) {
                int min = Math.min(i4, (i5 - M2) - i2);
                M2 -= min;
                i3 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / nm.m);
            } else {
                f = 1.0f;
            }
            int i6 = editorAlert.u0;
            int i7 = M2 + i6;
            int i8 = nm.m;
            i = i7 < i8 ? Math.min(i8, (i8 - M2) - i6) : 0;
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            aje.q0.setColor(-1);
            rectF.set(editorAlert.v0, editorAlert.u0 + M2, getMeasuredWidth() - editorAlert.v0, nm.M(24.0f) + editorAlert.u0 + M2);
            canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, aje.q0);
        }
        int M4 = nm.M(36.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M, (getMeasuredWidth() + M4) / 2, nm.M(4.0f) + M);
        aje.q0.setColor(-1973016);
        aje.q0.setAlpha((int) (editorAlert.l1.getAlpha() * 255.0f));
        canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
        if (i > 0) {
            aje.q0.setColor(aje.v0(null, aje.b5, false));
            canvas.drawRect(editorAlert.v0, nm.m - i, getMeasuredWidth() - editorAlert.v0, nm.m, aje.q0);
        }
        boolean z = i > nm.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            int i9 = aje.b5;
            int i10 = ThemeEditorView.EditorAlert.F1;
            boolean z2 = nm.B(aje.u0(i9, editorAlert.K0)) > 0.721f;
            boolean z3 = nm.B(aje.s(aje.u0(aje.m8, editorAlert.K0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            nm.s3(editorAlert.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ThemeEditorView.EditorAlert editorAlert = this.d;
            if (editorAlert.x1 != 0 && motionEvent.getY() < editorAlert.x1) {
                editorAlert.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = ThemeEditorView.EditorAlert.F1;
        this.d.C0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ThemeEditorView.EditorAlert editorAlert = this.d;
        w wVar = editorAlert.l1;
        int i3 = ThemeEditorView.EditorAlert.F1;
        if (!editorAlert.Y) {
            this.a = true;
            int i4 = editorAlert.v0;
            setPadding(i4, nm.m, i4, 0);
            this.a = false;
        }
        int M = (nm.M(8.0f) + (size2 - nm.m)) - Math.min(size, size2 - nm.m);
        if (wVar.getPaddingTop() != M) {
            this.a = true;
            wVar.getPaddingTop();
            wVar.setPadding(0, M, 0, nm.M(48.0f));
            if (editorAlert.k1.getVisibility() == 0) {
                editorAlert.setScrollOffsetY(wVar.getPaddingTop());
                editorAlert.z1 = 0;
            }
            this.a = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
