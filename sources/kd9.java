// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kd9 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final RadioButton c;
    public byte d;

    public kd9(Context context, k0c k0cVar) {
        super(context);
        this.d = (byte) 50;
        RadioButton radioButton = new RadioButton(context);
        this.c = radioButton;
        radioButton.setSize(bm.M(20.0f));
        r1c.O(radioButton, p0c.x5, p0c.y5, k0cVar);
        boolean z = wi6.a0;
        addView(radioButton, n6f.d(22, 22.0f, (z ? 5 : 3) | 48, z ? 0 : 18, 14.0f, z ? 18 : 0, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        r1c.X(textView, p0c.d5, k0cVar);
        vu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((wi6.a0 ? 5 : 3) | 16);
        boolean z2 = wi6.a0;
        addView(textView, n6f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 51, 13.0f, z2 ? 51 : 21, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        r1c.X(textView2, p0c.s6, k0cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((wi6.a0 ? 5 : 3) | 16);
        textView2.setVisibility(8);
        boolean z3 = wi6.a0;
        addView(textView2, n6f.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 51, 37.0f, z3 ? 51 : 21, 0.0f));
    }

    public final void a(int i, int i2) {
        this.c.b(i, i2);
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.a.setText(charSequence);
        this.b.setVisibility(8);
        this.c.a(z, false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.RadioButton");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.c.f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        TextView textView = this.b;
        if (textView.getVisibility() == 0) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - bm.M(72.0f), TLObject.FLAG_30), i2);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        int M = bm.M(this.d);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + bm.M(4.0f);
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, TLObject.FLAG_30));
    }
}
