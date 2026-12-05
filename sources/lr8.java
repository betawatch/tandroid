// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lr8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final ya6 c;
    public LinearLayout d;
    public final b18 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ mr8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, lr8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [ts8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [ar8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [qnc] */
    public lr8(mr8 mr8Var, Context context, int i) {
        super(context);
        kh0 kh0Var;
        this.n = mr8Var;
        byte b = 1;
        setOrientation(1);
        is8 is8Var = (is8) mr8Var.j1.get(i);
        byte b2 = is8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            kh0 ur3Var = new ur3(context, mr8Var.H0);
            ur3Var.b.setOnScrollListener(new fr8(mr8Var, b));
            kh0Var = ur3Var;
        } else if (b2 == 14 || b2 == 28) {
            kh0 mb4Var = new mb4(b2 == 28 ? 1 : 0, mr8Var.H0, context);
            mb4Var.b.setOnScrollListener(new fr8(mr8Var, b3));
            kh0Var = mb4Var;
        } else {
            kh0Var = b2 == 5 ? new gr8(context, mr8Var.a) : b2 == 10 ? new ar8(context, mr8Var.H0) : new qnc(context, mr8Var.s1, mr8Var.a, is8Var.a, mr8Var.H0);
        }
        this.f = kh0Var;
        addView(kh0Var);
        this.e = kh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = lvb.j5;
        tg4.x(textView, i2, mr8Var.H0, 1, 20.0f);
        addView(textView, j0f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        ya6 ya6Var = new ya6(context, null);
        this.c = ya6Var;
        ya6Var.setGravity(1);
        ya6Var.setTextSize(1, 15.0f);
        jwb.X(ya6Var, i2, mr8Var.H0);
        if (!mr8Var.u1) {
            ya6Var.setLines(2);
        }
        addView(ya6Var, j0f.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof kh0) {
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
        boolean z = viewGroup instanceof kh0;
        mr8 mr8Var = this.n;
        if (z) {
            ((kh0) viewGroup).setTopOffset(mr8Var.B1);
        }
        viewGroup.getLayoutParams().height = mr8Var.p1;
        ya6 ya6Var = this.c;
        ya6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - pl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = pl.M(16.0f);
            textView.setVisibility(8);
            ya6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
