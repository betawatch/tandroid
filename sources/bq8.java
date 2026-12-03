// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bq8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final ma6 c;
    public LinearLayout d;
    public final tz7 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ cq8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, bq8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [jr8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [qp8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [zlc] */
    public bq8(cq8 cq8Var, Context context, int i) {
        super(context);
        jh0 jh0Var;
        this.n = cq8Var;
        byte b = 1;
        setOrientation(1);
        yq8 yq8Var = (yq8) cq8Var.j1.get(i);
        byte b2 = yq8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            jh0 sr3Var = new sr3(context, cq8Var.H0);
            sr3Var.b.setOnScrollListener(new vp8(cq8Var, b));
            jh0Var = sr3Var;
        } else if (b2 == 14 || b2 == 28) {
            jh0 mb4Var = new mb4(b2 == 28 ? 1 : 0, cq8Var.H0, context);
            mb4Var.b.setOnScrollListener(new vp8(cq8Var, b3));
            jh0Var = mb4Var;
        } else {
            jh0Var = b2 == 5 ? new wp8(context, cq8Var.a) : b2 == 10 ? new qp8(context, cq8Var.H0) : new zlc(context, cq8Var.s1, cq8Var.a, yq8Var.a, cq8Var.H0);
        }
        this.f = jh0Var;
        addView(jh0Var);
        this.e = jh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = wtb.j5;
        ig4.w(textView, i2, cq8Var.H0, 1, 20.0f);
        addView(textView, sye.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        ma6 ma6Var = new ma6(context, null);
        this.c = ma6Var;
        ma6Var.setGravity(1);
        ma6Var.setTextSize(1, 15.0f);
        uub.X(ma6Var, i2, cq8Var.H0);
        if (!cq8Var.u1) {
            ma6Var.setLines(2);
        }
        addView(ma6Var, sye.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof jh0) {
            setTranslationY(0.0f);
            return super.drawChild(canvas, view, j);
        }
        setTranslationY(this.n.B1);
        canvas.save();
        canvas.clipRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView = this.b;
        textView.setVisibility(0);
        ViewGroup viewGroup = this.f;
        boolean z = viewGroup instanceof jh0;
        cq8 cq8Var = this.n;
        if (z) {
            ((jh0) viewGroup).setTopOffset(cq8Var.B1);
        }
        viewGroup.getLayoutParams().height = cq8Var.p1;
        ma6 ma6Var = this.c;
        ma6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = ol.M(16.0f);
            textView.setVisibility(8);
            ma6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
