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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jj1 extends FrameLayout {
    public final kqb a;
    public final fm b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public jj1(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        LinearLayout j = ck9.j(context, 1);
        addView(j, que.d(-1, -2.0f, ep7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        nrb.X(textView, pqb.G6, kqbVar);
        j.addView(textView, que.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        nrb.X(textView2, pqb.y6, kqbVar);
        j.addView(textView2, que.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        fm fmVar = new fm(context);
        this.b = fmVar;
        fmVar.setTypeface(gl.o());
        fmVar.setTextSize(1, 13.0f);
        addView(fmVar, que.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            kqb kqbVar = this.a;
            Paint d = kqbVar != null ? kqbVar.d("paintDivider") : pqb.j0;
            if (d != null) {
                canvas.drawLine(sc6.a0 ? 0.0f : gl.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(17.0f) : 0), getMeasuredHeight() - 1, d);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
