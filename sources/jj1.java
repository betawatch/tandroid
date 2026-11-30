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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jj1 extends FrameLayout {
    public final trb a;
    public final gm b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public jj1(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        LinearLayout i = jl9.i(context, 1);
        addView(i, rwe.d(-1, -2.0f, lq7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        vsb.X(textView, xrb.G6, trbVar);
        i.addView(textView, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        vsb.X(textView2, xrb.y6, trbVar);
        i.addView(textView2, rwe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        gm gmVar = new gm(context);
        this.b = gmVar;
        gmVar.setTypeface(hl.o());
        gmVar.setTextSize(1, 13.0f);
        addView(gmVar, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            trb trbVar = this.a;
            Paint d = trbVar != null ? trbVar.d("paintDivider") : xrb.j0;
            if (d != null) {
                canvas.drawLine(xd6.a0 ? 0.0f : hl.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(17.0f) : 0), getMeasuredHeight() - 1, d);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
