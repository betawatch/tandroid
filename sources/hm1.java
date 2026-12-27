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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hm1 extends FrameLayout {
    public final bqd a;
    public final zn b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public hm1(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        LinearLayout j = dd9.j(context, 1);
        addView(j, hyg.d(-1, -2.0f, q28.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        hrd.X(textView, fqd.A6, bqdVar);
        j.addView(textView, hyg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        hrd.X(textView2, fqd.s6, bqdVar);
        j.addView(textView2, hyg.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        zn znVar = new zn(context);
        this.b = znVar;
        znVar.setTypeface(an.o());
        znVar.setTextSize(1, 13.0f);
        addView(znVar, hyg.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            bqd bqdVar = this.a;
            Paint c = bqdVar != null ? bqdVar.c("paintDivider") : fqd.h0;
            if (c != null) {
                canvas.drawLine(oo6.a0 ? 0.0f : an.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(17.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
