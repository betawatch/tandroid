// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uk1 extends FrameLayout {
    public final cyb a;
    public final an b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public uk1(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        LinearLayout i = ss9.i(context, 1);
        addView(i, l3f.d(-1, -2.0f, uv7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        izb.X(textView, gyb.A6, cybVar);
        i.addView(textView, l3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        izb.X(textView2, gyb.s6, cybVar);
        i.addView(textView2, l3f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        an anVar = new an(context);
        this.b = anVar;
        anVar.setTypeface(bm.o());
        anVar.setTextSize(1, 13.0f);
        addView(anVar, l3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.e = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f) {
            cyb cybVar = this.a;
            Paint c = cybVar != null ? cybVar.c("paintDivider") : gyb.h0;
            if (c != null) {
                canvas.drawLine(ki6.a0 ? 0.0f : bm.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(17.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
