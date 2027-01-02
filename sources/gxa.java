// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gxa extends LinearLayout {
    public final int a;
    public final ave b;
    public final vf0 c;
    public final nka d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public gxa(int i, ave aveVar, Context context) {
        super(context);
        this.a = i;
        this.b = aveVar;
        setOrientation(0);
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(46.0f));
        addView(vf0Var, f2i.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        nka nkaVar = new nka(context);
        this.d = nkaVar;
        int i2 = eve.A6;
        fwe.W(nkaVar, i2, aveVar);
        nkaVar.setTextSize(16);
        nkaVar.setTypeface(pm.o());
        jq7.i(nkaVar);
        linearLayout.addView(nkaVar, f2i.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        fwe.X(textView, i2, aveVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView i3 = dja.i(linearLayout, textView, f2i.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = i3;
        int i4 = eve.t6;
        fwe.X(i3, i4, aveVar);
        i3.setTextSize(1, 14.0f);
        linearLayout.addView(i3, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, f2i.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        vd4.x(textView2, i2, aveVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView i5 = dja.i(linearLayout2, textView2, f2i.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = i5;
        fwe.X(i5, i4, aveVar);
        i5.setTextSize(1, 13.0f);
        i5.setGravity(5);
        linearLayout2.addView(i5, f2i.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(pm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), eve.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.r ? 68.0f : 58.0f), TLObject.FLAG_30));
    }
}
