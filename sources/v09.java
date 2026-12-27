// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v09 extends LinearLayout {
    public int a;
    public final TextView b;
    public final nj6 c;
    public LinearLayout d;
    public final ja8 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ w09 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, v09] */
    /* JADX WARN: Type inference failed for: r15v10, types: [d29] */
    /* JADX WARN: Type inference failed for: r15v9, types: [j09] */
    /* JADX WARN: Type inference failed for: r3v5, types: [tke] */
    public v09(w09 w09Var, Context context, int i) {
        super(context);
        ej0 ej0Var;
        this.n = w09Var;
        byte b = 1;
        setOrientation(1);
        s19 s19Var = (s19) w09Var.m1.get(i);
        byte b2 = s19Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            ej0 hw3Var = new hw3(context, w09Var.K0);
            hw3Var.b.setOnScrollListener(new p09(w09Var, b));
            ej0Var = hw3Var;
        } else if (b2 == 14 || b2 == 28) {
            ej0 tg4Var = new tg4(b2 == 28 ? 1 : 0, w09Var.K0, context);
            tg4Var.b.setOnScrollListener(new p09(w09Var, b3));
            ej0Var = tg4Var;
        } else {
            ej0Var = b2 == 5 ? new q09(context, w09Var.a) : b2 == 10 ? new j09(context, w09Var.K0) : new tke(context, w09Var.v1, w09Var.a, s19Var.a, w09Var.K0);
        }
        this.f = ej0Var;
        addView(ej0Var);
        this.e = ej0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = fqd.d5;
        jl4.w(textView, i2, w09Var.K0, 1, 20.0f);
        addView(textView, hyg.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        nj6 nj6Var = new nj6(context, null);
        this.c = nj6Var;
        nj6Var.setGravity(1);
        nj6Var.setTextSize(1, 15.0f);
        hrd.X(nj6Var, i2, w09Var.K0);
        if (!w09Var.x1) {
            nj6Var.setLines(2);
        }
        addView(nj6Var, hyg.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof ej0) {
            setTranslationY(0.0f);
            return super.drawChild(canvas, view, j);
        }
        setTranslationY(this.n.E1);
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
        boolean z = viewGroup instanceof ej0;
        w09 w09Var = this.n;
        if (z) {
            ((ej0) viewGroup).setTopOffset(w09Var.E1);
        }
        viewGroup.getLayoutParams().height = w09Var.s1;
        nj6 nj6Var = this.c;
        nj6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = an.M(16.0f);
            textView.setVisibility(8);
            nj6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
