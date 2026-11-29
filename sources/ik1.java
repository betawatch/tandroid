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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ik1 extends FrameLayout {
    public final wqb a;
    public final gn b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public ik1(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        LinearLayout j = mk9.j(context, 1);
        addView(j, dve.d(-1, -2.0f, op7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        asb.X(textView, brb.G6, wqbVar);
        j.addView(textView, dve.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        asb.X(textView2, brb.y6, wqbVar);
        j.addView(textView2, dve.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        gn gnVar = new gn(context);
        this.b = gnVar;
        gnVar.setTypeface(hm.o());
        gnVar.setTextSize(1, 13.0f);
        addView(gnVar, dve.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            wqb wqbVar = this.a;
            Paint d = wqbVar != null ? wqbVar.d("paintDivider") : brb.j0;
            if (d != null) {
                canvas.drawLine(nd6.a0 ? 0.0f : hm.L(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(17.0f) : 0), getMeasuredHeight() - 1, d);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
