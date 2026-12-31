// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p26 extends FrameLayout {
    public final RadioButton a;
    public final TextView b;
    public final TextView c;
    public boolean d;
    public of6 e;
    public final byte f;

    public p26(Context context) {
        super(context);
        this.f = (byte) 62;
        if (ave.h0 == null) {
            ave.O(context);
        }
        setWillNotDraw(false);
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(pm.M(20.0f));
        bwe.O(radioButton, ave.x5, ave.y5, null);
        boolean z = rf6.a0;
        addView(radioButton, g2i.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? 20 : 0, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        bwe.X(textView, ave.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((rf6.a0 ? 5 : 3) | 16);
        boolean z2 = rf6.a0;
        addView(textView, g2i.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 23.0f : 62.0f, 0.0f, z2 ? 62.0f : 23.0f, 17.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        bwe.X(textView2, ave.l5, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((rf6.a0 ? 5 : 3) | 16);
        boolean z3 = rf6.a0;
        addView(textView2, g2i.d(-1, -1.0f, (z3 ? 5 : 3) | 48, z3 ? 23.0f : 62.0f, 20.0f, z3 ? 62.0f : 23.0f, 0.0f));
    }

    public of6 getCurrentLocale() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            boolean z = rf6.a0;
            byte b = this.f;
            canvas.drawLine(z ? 0.0f : pm.M(b - 3), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(b - 3) : 0), getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f) + (this.d ? 1 : 0), TLObject.FLAG_30));
    }
}
