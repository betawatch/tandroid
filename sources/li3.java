// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class li3 extends FrameLayout {
    public int a;
    public TextView b;
    public TextView c;
    public RadioButton d;
    public boolean e;
    public int f;

    public final void a(boolean z, boolean z2) {
        RadioButton radioButton = this.d;
        TextView textView = this.c;
        setEnabled(z);
        TextView textView2 = this.b;
        if (z2) {
            textView2.animate().alpha(z ? 1.0f : 0.5f).start();
            textView.animate().alpha(z ? 1.0f : 0.5f).start();
            radioButton.animate().alpha(z ? 1.0f : 0.5f).start();
        } else {
            textView2.setAlpha(z ? 1.0f : 0.5f);
            textView.setAlpha(z ? 1.0f : 0.5f);
            radioButton.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public final void b() {
        FrameLayout.LayoutParams d;
        FrameLayout.LayoutParams d2;
        TextView textView = this.b;
        TextView textView2 = this.c;
        int visibility = textView2.getVisibility();
        boolean z = jh6.a0;
        if (visibility == 0) {
            d = b1f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? this.f : 61.0f, 0.0f, z ? 61.0f : this.f, 0.0f);
        } else {
            d = b1f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 61.0f : this.f, 0.0f, z ? this.f : 61.0f, 0.0f);
        }
        textView.setLayoutParams(d);
        RadioButton radioButton = this.d;
        int visibility2 = textView2.getVisibility();
        boolean z2 = jh6.a0;
        if (visibility2 == 0) {
            d2 = b1f.d(22, 22.0f, (z2 ? 5 : 3) | 48, 20.0f, 15.0f, 20.0f, 0.0f);
        } else {
            d2 = b1f.d(22, 22.0f, (z2 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f);
        }
        radioButton.setLayoutParams(d2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e) {
            canvas.drawLine(am.M(jh6.a0 ? 0.0f : this.f), getHeight() - 1, getMeasuredWidth() - am.M(jh6.a0 ? this.f : 0.0f), getHeight() - 1, jwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(50.0f) + (this.e ? 1 : 0));
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int i3 = this.f + 61;
        TextView textView = this.c;
        int M = measuredWidth - am.M(i3 + (textView.getVisibility() == 0 ? 12 : 0));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(am.M(22.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(22.0f), TLObject.FLAG_30));
        if (textView.getVisibility() == 0) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            M = zr8.D(12.0f, textView.getMeasuredWidth(), M);
        }
        this.b.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
    }

    public void setHorizontalPadding(int i) {
        TextView textView = this.c;
        if (this.f != i) {
            this.f = i;
            float f = i;
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = am.M(f);
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = am.M(f);
            b();
        }
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
    }
}
