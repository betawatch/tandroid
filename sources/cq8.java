// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class cq8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final na6 c;
    public LinearLayout d;
    public final uz7 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ dq8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, cq8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [kr8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [rp8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [amc] */
    public cq8(dq8 dq8Var, Context context, int i) {
        super(context);
        jh0 jh0Var;
        this.n = dq8Var;
        byte b = 1;
        setOrientation(1);
        zq8 zq8Var = (zq8) dq8Var.j1.get(i);
        byte b2 = zq8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            jh0 sr3Var = new sr3(context, dq8Var.H0);
            sr3Var.b.setOnScrollListener(new wp8(dq8Var, b));
            jh0Var = sr3Var;
        } else if (b2 == 14 || b2 == 28) {
            jh0 nb4Var = new nb4(b2 == 28 ? 1 : 0, dq8Var.H0, context);
            nb4Var.b.setOnScrollListener(new wp8(dq8Var, b3));
            jh0Var = nb4Var;
        } else {
            jh0Var = b2 == 5 ? new xp8(context, dq8Var.a) : b2 == 10 ? new rp8(context, dq8Var.H0) : new amc(context, dq8Var.s1, dq8Var.a, zq8Var.a, dq8Var.H0);
        }
        this.f = jh0Var;
        addView(jh0Var);
        this.e = jh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = xtb.j5;
        jg4.w(textView, i2, dq8Var.H0, 1, 20.0f);
        addView(textView, tye.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        na6 na6Var = new na6(context, null);
        this.c = na6Var;
        na6Var.setGravity(1);
        na6Var.setTextSize(1, 15.0f);
        vub.X(na6Var, i2, dq8Var.H0);
        if (!dq8Var.u1) {
            na6Var.setLines(2);
        }
        addView(na6Var, tye.t(-1, -2, 1, 21, 10, 21, 16));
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
        dq8 dq8Var = this.n;
        if (z) {
            ((jh0) viewGroup).setTopOffset(dq8Var.B1);
        }
        viewGroup.getLayoutParams().height = dq8Var.p1;
        na6 na6Var = this.c;
        na6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = ol.M(16.0f);
            textView.setVisibility(8);
            na6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
