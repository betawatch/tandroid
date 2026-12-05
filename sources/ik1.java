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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ik1 extends FrameLayout {
    public final hvb a;
    public final om b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public ik1(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        LinearLayout i = io9.i(context, 1);
        addView(i, j0f.d(-1, -2.0f, rt7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        jwb.X(textView, lvb.G6, hvbVar);
        i.addView(textView, j0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        jwb.X(textView2, lvb.y6, hvbVar);
        i.addView(textView2, j0f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        om omVar = new om(context);
        this.b = omVar;
        omVar.setTypeface(pl.o());
        omVar.setTextSize(1, 13.0f);
        addView(omVar, j0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            hvb hvbVar = this.a;
            Paint e = hvbVar != null ? hvbVar.e("paintDivider") : lvb.j0;
            if (e != null) {
                canvas.drawLine(ag6.a0 ? 0.0f : pl.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(17.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
