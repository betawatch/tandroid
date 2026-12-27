// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v19 extends LinearLayout {
    public int a;
    public final TextView b;
    public final pj6 c;
    public LinearLayout d;
    public final jb8 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ w19 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, v19] */
    /* JADX WARN: Type inference failed for: r15v10, types: [d39] */
    /* JADX WARN: Type inference failed for: r15v9, types: [j19] */
    /* JADX WARN: Type inference failed for: r3v5, types: [ime] */
    public v19(w19 w19Var, Context context, int i) {
        super(context);
        ej0 ej0Var;
        this.n = w19Var;
        byte b = 1;
        setOrientation(1);
        s29 s29Var = (s29) w19Var.m1.get(i);
        byte b2 = s29Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            ej0 iw3Var = new iw3(context, w19Var.K0);
            iw3Var.b.setOnScrollListener(new p19(w19Var, b));
            ej0Var = iw3Var;
        } else if (b2 == 14 || b2 == 28) {
            ej0 ug4Var = new ug4(b2 == 28 ? 1 : 0, w19Var.K0, context);
            ug4Var.b.setOnScrollListener(new p19(w19Var, b3));
            ej0Var = ug4Var;
        } else {
            ej0Var = b2 == 5 ? new q19(context, w19Var.a) : b2 == 10 ? new j19(context, w19Var.K0) : new ime(context, w19Var.v1, w19Var.a, s29Var.a, w19Var.K0);
        }
        this.f = ej0Var;
        addView(ej0Var);
        this.e = ej0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = ord.d5;
        kl4.w(textView, i2, w19Var.K0, 1, 20.0f);
        addView(textView, tzg.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        pj6 pj6Var = new pj6(context, null);
        this.c = pj6Var;
        pj6Var.setGravity(1);
        pj6Var.setTextSize(1, 15.0f);
        qsd.X(pj6Var, i2, w19Var.K0);
        if (!w19Var.x1) {
            pj6Var.setLines(2);
        }
        addView(pj6Var, tzg.t(-1, -2, 1, 21, 10, 21, 16));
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
        w19 w19Var = this.n;
        if (z) {
            ((ej0) viewGroup).setTopOffset(w19Var.E1);
        }
        viewGroup.getLayoutParams().height = w19Var.s1;
        pj6 pj6Var = this.c;
        pj6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = an.M(16.0f);
            textView.setVisibility(8);
            pj6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
