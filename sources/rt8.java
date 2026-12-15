// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rt8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final gd6 c;
    public LinearLayout d;
    public final i38 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ st8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, rt8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [av8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [gt8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [kqc] */
    public rt8(st8 st8Var, Context context, int i) {
        super(context);
        vh0 vh0Var;
        this.n = st8Var;
        byte b = 1;
        setOrientation(1);
        ou8 ou8Var = (ou8) st8Var.j1.get(i);
        byte b2 = ou8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            vh0 rs3Var = new rs3(context, st8Var.H0);
            rs3Var.b.setOnScrollListener(new lt8(st8Var, b));
            vh0Var = rs3Var;
        } else if (b2 == 14 || b2 == 28) {
            vh0 kc4Var = new kc4(b2 == 28 ? 1 : 0, st8Var.H0, context);
            kc4Var.b.setOnScrollListener(new lt8(st8Var, b3));
            vh0Var = kc4Var;
        } else {
            vh0Var = b2 == 5 ? new mt8(context, st8Var.a) : b2 == 10 ? new gt8(context, st8Var.H0) : new kqc(context, st8Var.s1, st8Var.a, ou8Var.a, st8Var.H0);
        }
        this.f = vh0Var;
        addView(vh0Var);
        this.e = vh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = eyb.d5;
        zu2.s(textView, i2, st8Var.H0, 1, 20.0f);
        addView(textView, j3f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        gd6 gd6Var = new gd6(context, null);
        this.c = gd6Var;
        gd6Var.setGravity(1);
        gd6Var.setTextSize(1, 15.0f);
        gzb.X(gd6Var, i2, st8Var.H0);
        if (!st8Var.u1) {
            gd6Var.setLines(2);
        }
        addView(gd6Var, j3f.t(-1, -2, 1, 21, 10, 21, 16));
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
        st8 st8Var = this.n;
        if (z) {
            ((vh0) viewGroup).setTopOffset(st8Var.B1);
        }
        viewGroup.getLayoutParams().height = st8Var.p1;
        gd6 gd6Var = this.c;
        gd6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            gd6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
