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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class im1 extends FrameLayout {
    public final krd a;
    public final zn b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public im1(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        LinearLayout j = de9.j(context, 1);
        addView(j, tzg.d(-1, -2.0f, e38.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        qsd.X(textView, ord.A6, krdVar);
        j.addView(textView, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        qsd.X(textView2, ord.s6, krdVar);
        j.addView(textView2, tzg.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        zn znVar = new zn(context);
        this.b = znVar;
        znVar.setTypeface(an.o());
        znVar.setTextSize(1, 13.0f);
        addView(znVar, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            krd krdVar = this.a;
            Paint c = krdVar != null ? krdVar.c("paintDivider") : ord.h0;
            if (c != null) {
                canvas.drawLine(qo6.a0 ? 0.0f : an.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(17.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
