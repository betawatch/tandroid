// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h16 extends FrameLayout {
    public final RadioButton a;
    public final TextView b;
    public final TextView c;
    public boolean d;
    public ud6 e;
    public final byte f;

    public h16(Context context) {
        super(context);
        this.f = (byte) 62;
        if (xrb.j0 == null) {
            xrb.Q(context);
        }
        setWillNotDraw(false);
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(hl.M(20.0f));
        vsb.O(radioButton, xrb.D5, xrb.E5, null);
        boolean z = xd6.a0;
        addView(radioButton, rwe.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? 20 : 0, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        vsb.X(textView, xrb.j5, null);
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((xd6.a0 ? 5 : 3) | 16);
        boolean z2 = xd6.a0;
        addView(textView, rwe.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 23.0f : 62.0f, 0.0f, z2 ? 62.0f : 23.0f, 17.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        vsb.X(textView2, xrb.r5, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((xd6.a0 ? 5 : 3) | 16);
        boolean z3 = xd6.a0;
        addView(textView2, rwe.d(-1, -1.0f, (z3 ? 5 : 3) | 48, z3 ? 23.0f : 62.0f, 20.0f, z3 ? 62.0f : 23.0f, 0.0f));
    }

    public ud6 getCurrentLocale() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            boolean z = xd6.a0;
            byte b = this.f;
            canvas.drawLine(z ? 0.0f : hl.M(b - 3), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(b - 3) : 0), getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(60.0f) + (this.d ? 1 : 0), TLObject.FLAG_30));
    }
}
