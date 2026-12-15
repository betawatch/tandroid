// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nt8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final dd6 c;
    public LinearLayout d;
    public final d38 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ ot8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, nt8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [wu8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [ct8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [aqc] */
    public nt8(ot8 ot8Var, Context context, int i) {
        super(context);
        vh0 vh0Var;
        this.n = ot8Var;
        byte b = 1;
        setOrientation(1);
        ku8 ku8Var = (ku8) ot8Var.j1.get(i);
        byte b2 = ku8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            vh0 os3Var = new os3(context, ot8Var.H0);
            os3Var.b.setOnScrollListener(new ht8(ot8Var, b));
            vh0Var = os3Var;
        } else if (b2 == 14 || b2 == 28) {
            vh0 hc4Var = new hc4(b2 == 28 ? 1 : 0, ot8Var.H0, context);
            hc4Var.b.setOnScrollListener(new ht8(ot8Var, b3));
            vh0Var = hc4Var;
        } else {
            vh0Var = b2 == 5 ? new it8(context, ot8Var.a) : b2 == 10 ? new ct8(context, ot8Var.H0) : new aqc(context, ot8Var.s1, ot8Var.a, ku8Var.a, ot8Var.H0);
        }
        this.f = vh0Var;
        addView(vh0Var);
        this.e = vh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = vxb.d5;
        zu2.s(textView, i2, ot8Var.H0, 1, 20.0f);
        addView(textView, x2f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        dd6 dd6Var = new dd6(context, null);
        this.c = dd6Var;
        dd6Var.setGravity(1);
        dd6Var.setTextSize(1, 15.0f);
        xyb.X(dd6Var, i2, ot8Var.H0);
        if (!ot8Var.u1) {
            dd6Var.setLines(2);
        }
        addView(dd6Var, x2f.t(-1, -2, 1, 21, 10, 21, 16));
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
        ot8 ot8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(ot8Var.B1);
        }
        viewGroup.getLayoutParams().height = ot8Var.p1;
        dd6 dd6Var = this.c;
        dd6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            dd6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
