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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ql1 extends FrameLayout {
    public final f6c a;
    public final bn b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public ql1(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        LinearLayout k = le9.k(context, 1);
        addView(k, zdf.d(-1, -2.0f, v18.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.A6, f6cVar);
        k.addView(textView, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        m7c.X(textView2, j6c.s6, f6cVar);
        k.addView(textView2, zdf.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        bn bnVar = new bn(context);
        this.b = bnVar;
        bnVar.setTypeface(cm.o());
        bnVar.setTextSize(1, 13.0f);
        addView(bnVar, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            f6c f6cVar = this.a;
            Paint c = f6cVar != null ? f6cVar.c("paintDivider") : j6c.h0;
            if (c != null) {
                canvas.drawLine(on6.a0 ? 0.0f : cm.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(17.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
