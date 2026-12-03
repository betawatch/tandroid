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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ik1 extends FrameLayout {
    public final stb a;
    public final nm b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public ik1(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        LinearLayout j = dn9.j(context, 1);
        addView(j, tye.d(-1, -2.0f, es7.D1, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        vub.X(textView, xtb.G6, stbVar);
        j.addView(textView, tye.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        vub.X(textView2, xtb.y6, stbVar);
        j.addView(textView2, tye.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        nm nmVar = new nm(context);
        this.b = nmVar;
        nmVar.setTypeface(ol.o());
        nmVar.setTextSize(1, 13.0f);
        addView(nmVar, tye.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            stb stbVar = this.a;
            Paint e = stbVar != null ? stbVar.e("paintDivider") : xtb.j0;
            if (e != null) {
                canvas.drawLine(pf6.a0 ? 0.0f : ol.M(17.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(17.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
