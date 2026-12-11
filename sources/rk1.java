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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rk1 extends FrameLayout {
    public final ewb a;
    public final zm b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public rk1(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        LinearLayout j = gp9.j(context, 1);
        addView(j, b1f.d(-1, -2.0f, ru7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        hxb.X(textView, jwb.G6, ewbVar);
        j.addView(textView, b1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        hxb.X(textView2, jwb.y6, ewbVar);
        j.addView(textView2, b1f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        zm zmVar = new zm(context);
        this.b = zmVar;
        zmVar.setTypeface(am.o());
        zmVar.setTextSize(1, 13.0f);
        addView(zmVar, b1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            ewb ewbVar = this.a;
            Paint e = ewbVar != null ? ewbVar.e("paintDivider") : jwb.j0;
            if (e != null) {
                canvas.drawLine(jh6.a0 ? 0.0f : am.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(17.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
