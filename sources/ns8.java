// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ns8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final hc6 c;
    public LinearLayout d;
    public final c28 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ os8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ns8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [wt8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [cs8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [hoc] */
    public ns8(os8 os8Var, Context context, int i) {
        super(context);
        vh0 vh0Var;
        this.n = os8Var;
        byte b = 1;
        setOrientation(1);
        kt8 kt8Var = (kt8) os8Var.j1.get(i);
        byte b2 = kt8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            vh0 as3Var = new as3(context, os8Var.H0);
            as3Var.b.setOnScrollListener(new hs8(os8Var, b));
            vh0Var = as3Var;
        } else if (b2 == 14 || b2 == 28) {
            vh0 tb4Var = new tb4(b2 == 28 ? 1 : 0, os8Var.H0, context);
            tb4Var.b.setOnScrollListener(new hs8(os8Var, b3));
            vh0Var = tb4Var;
        } else {
            vh0Var = b2 == 5 ? new is8(context, os8Var.a) : b2 == 10 ? new cs8(context, os8Var.H0) : new hoc(context, os8Var.s1, os8Var.a, kt8Var.a, os8Var.H0);
        }
        this.f = vh0Var;
        addView(vh0Var);
        this.e = vh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = jwb.j5;
        ah4.w(textView, i2, os8Var.H0, 1, 20.0f);
        addView(textView, b1f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        hc6 hc6Var = new hc6(context, null);
        this.c = hc6Var;
        hc6Var.setGravity(1);
        hc6Var.setTextSize(1, 15.0f);
        hxb.X(hc6Var, i2, os8Var.H0);
        if (!os8Var.u1) {
            hc6Var.setLines(2);
        }
        addView(hc6Var, b1f.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof vh0) {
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
        boolean z = viewGroup instanceof vh0;
        os8 os8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(os8Var.B1);
        }
        viewGroup.getLayoutParams().height = os8Var.p1;
        hc6 hc6Var = this.c;
        hc6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - am.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = am.M(16.0f);
            textView.setVisibility(8);
            hc6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
