// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s56 extends FrameLayout {
    public final RadioButton a;
    public final TextView b;
    public final TextView c;
    public boolean d;
    public hi6 e;
    public final byte f;

    public s56(Context context) {
        super(context);
        this.f = (byte) 62;
        if (gyb.h0 == null) {
            gyb.N(context);
        }
        setWillNotDraw(false);
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(bm.M(20.0f));
        izb.O(radioButton, gyb.x5, gyb.y5, null);
        boolean z = ki6.a0;
        addView(radioButton, l3f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? 20 : 0, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        izb.X(textView, gyb.d5, null);
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        boolean z2 = ki6.a0;
        addView(textView, l3f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 23.0f : 62.0f, 0.0f, z2 ? 62.0f : 23.0f, 17.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        izb.X(textView2, gyb.l5, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((ki6.a0 ? 5 : 3) | 16);
        boolean z3 = ki6.a0;
        addView(textView2, l3f.d(-1, -1.0f, (z3 ? 5 : 3) | 48, z3 ? 23.0f : 62.0f, 20.0f, z3 ? 62.0f : 23.0f, 0.0f));
    }

    public hi6 getCurrentLocale() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            boolean z = ki6.a0;
            byte b = this.f;
            canvas.drawLine(z ? 0.0f : bm.M(b - 3), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(b - 3) : 0), getMeasuredHeight() - 1, gyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f) + (this.d ? 1 : 0), TLObject.FLAG_30));
    }
}
