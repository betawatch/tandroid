// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class h79 extends FrameLayout {
    public final TextView a;
    public final RadioButton b;
    public boolean c;

    public h79(Context context, wue wueVar) {
        super(context);
        TextView textView = new TextView(context);
        this.a = textView;
        bwe.X(textView, ave.A6, wueVar);
        qp8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((rf6.a0 ? 5 : 3) | 16);
        addView(textView, g2i.d(-1, -1.0f, (rf6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(pm.M(20.0f));
        bwe.O(radioButton, ave.a7, ave.b7, wueVar);
        boolean z = rf6.a0;
        addView(radioButton, g2i.d(22, 22.0f, (z ? 3 : 5) | 48, z ? 22 : 0, 14.0f, z ? 0 : 22, 0.0f));
    }

    public final void a(boolean z, boolean z2) {
        this.b.a(z, z2);
    }

    public final void b(ArrayList arrayList, boolean z) {
        super.setEnabled(z);
        RadioButton radioButton = this.b;
        TextView textView = this.a;
        if (arrayList == null) {
            textView.setAlpha(z ? 1.0f : 0.5f);
            radioButton.setAlpha(z ? 1.0f : 0.5f);
        } else {
            float[] fArr = {z ? 1.0f : 0.5f};
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, fArr));
            arrayList.add(ObjectAnimator.ofFloat(radioButton, (Property<RadioButton, Float>) property, z ? 1.0f : 0.5f));
        }
    }

    public final void c(String str, boolean z, boolean z2) {
        this.a.setText(str);
        this.b.a(z, false);
        this.c = z2;
        setWillNotDraw(!z2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.RadioButton");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.b.f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(50.0f) + (this.c ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pm.M(34.0f);
        this.b.measure(View.MeasureSpec.makeMeasureSpec(pm.M(22.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(22.0f), TLObject.FLAG_30));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
    }

    public void setRadioIcon(Drawable drawable) {
        this.b.setIcon(drawable);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public h79(Context context) {
        this(context, null);
    }
}
