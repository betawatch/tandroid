// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gn8 extends FrameLayout {
    public TextView a;
    public TextView b;
    public ImageView c;
    public Switch d;
    public boolean e;

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Switch r0 = this.d;
        if (r0 != null) {
            r0.invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(70.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = an.M(13.0f) + this.a.getMeasuredHeight();
        TextView textView = this.b;
        textView.layout(textView.getLeft(), M, textView.getRight(), textView.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView = this.a;
        measureChildWithMargins(textView, i, 0, i2, 0);
        TextView textView2 = this.b;
        measureChildWithMargins(textView2, i, 0, i2, 0);
        measureChildWithMargins(this.c, i, 0, i2, 0);
        Switch r7 = this.d;
        if (r7 != null) {
            measureChildWithMargins(r7, i, 0, i2, 0);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), cz6.d(20.0f, textView2.getMeasuredHeight() + textView.getMeasuredHeight(), an.M(64.0f)) + (this.e ? 1 : 0));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.d;
        if (r1 != null) {
            r1.c(z, true);
        }
    }
}
