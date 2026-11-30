// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ho8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final v86 c;
    public LinearLayout d;
    public final zx7 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ io8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ho8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [qp8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [wn8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [xjc] */
    public ho8(io8 io8Var, Context context, int i) {
        super(context);
        lg0 lg0Var;
        this.n = io8Var;
        byte b = 1;
        setOrientation(1);
        fp8 fp8Var = (fp8) io8Var.n1.get(i);
        byte b2 = fp8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            lg0 eq3Var = new eq3(context, io8Var.J0);
            eq3Var.b.setOnScrollListener(new bo8(io8Var, b));
            lg0Var = eq3Var;
        } else if (b2 == 14 || b2 == 28) {
            lg0 x94Var = new x94(b2 == 28 ? 1 : 0, io8Var.J0, context);
            x94Var.b.setOnScrollListener(new bo8(io8Var, b3));
            lg0Var = x94Var;
        } else {
            lg0Var = b2 == 5 ? new co8(context, io8Var.a) : b2 == 10 ? new wn8(context, io8Var.J0) : new xjc(context, io8Var.w1, io8Var.a, fp8Var.a, io8Var.J0);
        }
        this.f = lg0Var;
        addView(lg0Var);
        this.e = lg0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = xrb.j5;
        se4.x(textView, i2, io8Var.J0, 1, 20.0f);
        addView(textView, rwe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        v86 v86Var = new v86(context, null);
        this.c = v86Var;
        v86Var.setGravity(1);
        v86Var.setTextSize(1, 15.0f);
        vsb.X(v86Var, i2, io8Var.J0);
        if (!io8Var.y1) {
            v86Var.setLines(2);
        }
        addView(v86Var, rwe.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof lg0) {
            setTranslationY(0.0f);
            return super.drawChild(canvas, view, j);
        }
        setTranslationY(this.n.F1);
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
        boolean z = viewGroup instanceof lg0;
        io8 io8Var = this.n;
        if (z) {
            ((lg0) viewGroup).setTopOffset(io8Var.F1);
        }
        viewGroup.getLayoutParams().height = io8Var.t1;
        v86 v86Var = this.c;
        v86Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - hl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = hl.M(16.0f);
            textView.setVisibility(8);
            v86Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
