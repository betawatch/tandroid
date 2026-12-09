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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uk1 extends FrameLayout {
    public final iwb a;
    public final an b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public uk1(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        LinearLayout j = op9.j(context, 1);
        addView(j, k1f.d(-1, -2.0f, dv7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        lxb.X(textView, nwb.G6, iwbVar);
        j.addView(textView, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        lxb.X(textView2, nwb.y6, iwbVar);
        j.addView(textView2, k1f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        an anVar = new an(context);
        this.b = anVar;
        anVar.setTypeface(bm.o());
        anVar.setTextSize(1, 13.0f);
        addView(anVar, k1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            iwb iwbVar = this.a;
            Paint e = iwbVar != null ? iwbVar.e("paintDivider") : nwb.j0;
            if (e != null) {
                canvas.drawLine(kh6.a0 ? 0.0f : bm.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(17.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
