// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class phb extends LinearLayout {
    public final int a;
    public final bqd b;
    public final vg0 c;
    public final j4b d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public phb(int i, bqd bqdVar, Context context) {
        super(context);
        this.a = i;
        this.b = bqdVar;
        setOrientation(0);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(46.0f));
        addView(vg0Var, hyg.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        j4b j4bVar = new j4b(context);
        this.d = j4bVar;
        int i2 = fqd.A6;
        hrd.W(j4bVar, i2, bqdVar);
        j4bVar.setTextSize(16);
        j4bVar.setTypeface(an.o());
        q28.i(j4bVar);
        linearLayout.addView(j4bVar, hyg.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        hrd.X(textView, i2, bqdVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView l = dd9.l(linearLayout, textView, hyg.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = l;
        int i3 = fqd.t6;
        hrd.X(l, i3, bqdVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, hyg.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        jl4.w(textView2, i2, bqdVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView l2 = dd9.l(linearLayout2, textView2, hyg.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = l2;
        hrd.X(l2, i3, bqdVar);
        l2.setTextSize(1, 13.0f);
        l2.setGravity(5);
        linearLayout2.addView(l2, hyg.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(an.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), fqd.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.r ? 68.0f : 58.0f), TLObject.FLAG_30));
    }
}
