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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rk1 extends FrameLayout {
    public final k0c a;
    public final an b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public rk1(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        LinearLayout i = nu9.i(context, 1);
        addView(i, n6f.d(-1, -2.0f, xw7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        r1c.X(textView, p0c.A6, k0cVar);
        i.addView(textView, n6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        r1c.X(textView2, p0c.s6, k0cVar);
        i.addView(textView2, n6f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        an anVar = new an(context);
        this.b = anVar;
        anVar.setTypeface(bm.o());
        anVar.setTextSize(1, 13.0f);
        addView(anVar, n6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            k0c k0cVar = this.a;
            Paint c = k0cVar != null ? k0cVar.c("paintDivider") : p0c.h0;
            if (c != null) {
                canvas.drawLine(wi6.a0 ? 0.0f : bm.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(17.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
