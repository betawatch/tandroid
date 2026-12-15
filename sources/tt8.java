// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tt8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final id6 c;
    public LinearLayout d;
    public final l38 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ ut8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, tt8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [cv8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [it8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [mqc] */
    public tt8(ut8 ut8Var, Context context, int i) {
        super(context);
        vh0 vh0Var;
        this.n = ut8Var;
        byte b = 1;
        setOrientation(1);
        qu8 qu8Var = (qu8) ut8Var.j1.get(i);
        byte b2 = qu8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            vh0 rs3Var = new rs3(context, ut8Var.H0);
            rs3Var.b.setOnScrollListener(new nt8(ut8Var, b));
            vh0Var = rs3Var;
        } else if (b2 == 14 || b2 == 28) {
            vh0 kc4Var = new kc4(b2 == 28 ? 1 : 0, ut8Var.H0, context);
            kc4Var.b.setOnScrollListener(new nt8(ut8Var, b3));
            vh0Var = kc4Var;
        } else {
            vh0Var = b2 == 5 ? new ot8(context, ut8Var.a) : b2 == 10 ? new it8(context, ut8Var.H0) : new mqc(context, ut8Var.s1, ut8Var.a, qu8Var.a, ut8Var.H0);
        }
        this.f = vh0Var;
        addView(vh0Var);
        this.e = vh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = gyb.d5;
        zu2.s(textView, i2, ut8Var.H0, 1, 20.0f);
        addView(textView, l3f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        id6 id6Var = new id6(context, null);
        this.c = id6Var;
        id6Var.setGravity(1);
        id6Var.setTextSize(1, 15.0f);
        izb.X(id6Var, i2, ut8Var.H0);
        if (!ut8Var.u1) {
            id6Var.setLines(2);
        }
        addView(id6Var, l3f.t(-1, -2, 1, 21, 10, 21, 16));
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
        ut8 ut8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(ut8Var.B1);
        }
        viewGroup.getLayoutParams().height = ut8Var.p1;
        id6 id6Var = this.c;
        id6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            id6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
