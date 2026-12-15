// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c9b extends LinearLayout {
    public final int a;
    public final ayb b;
    public final mf0 c;
    public final wva d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public c9b(int i, ayb aybVar, Context context) {
        super(context);
        this.a = i;
        this.b = aybVar;
        setOrientation(0);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        addView(mf0Var, j3f.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j3f.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        wva wvaVar = new wva(context);
        this.d = wvaVar;
        int i2 = eyb.A6;
        gzb.W(wvaVar, i2, aybVar);
        wvaVar.setTextSize(16);
        wvaVar.setTypeface(bm.o());
        sv7.i(wvaVar);
        linearLayout.addView(wvaVar, j3f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        gzb.X(textView, i2, aybVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = dt8.m(linearLayout, textView, j3f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = eyb.t6;
        gzb.X(m, i3, aybVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, j3f.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        zu2.s(textView2, i2, aybVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = dt8.m(linearLayout2, textView2, j3f.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        gzb.X(m2, i3, aybVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, j3f.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), eyb.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.r ? 68.0f : 58.0f), TLObject.FLAG_30));
    }
}
