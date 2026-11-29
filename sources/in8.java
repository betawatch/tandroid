// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class in8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final n86 c;
    public LinearLayout d;
    public final cx7 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ jn8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, in8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [qo8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [xm8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [ajc] */
    public in8(jn8 jn8Var, Context context, int i) {
        super(context);
        mh0 mh0Var;
        this.n = jn8Var;
        byte b = 1;
        setOrientation(1);
        fo8 fo8Var = (fo8) jn8Var.n1.get(i);
        byte b2 = fo8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            mh0 yq3Var = new yq3(context, jn8Var.J0);
            yq3Var.b.setOnScrollListener(new cn8(jn8Var, b));
            mh0Var = yq3Var;
        } else if (b2 == 14 || b2 == 28) {
            mh0 pa4Var = new pa4(b2 == 28 ? 1 : 0, jn8Var.J0, context);
            pa4Var.b.setOnScrollListener(new cn8(jn8Var, b3));
            mh0Var = pa4Var;
        } else {
            mh0Var = b2 == 5 ? new dn8(context, jn8Var.a) : b2 == 10 ? new xm8(context, jn8Var.J0) : new ajc(context, jn8Var.w1, jn8Var.a, fo8Var.a, jn8Var.J0);
        }
        this.f = mh0Var;
        addView(mh0Var);
        this.e = mh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = brb.j5;
        te4.w(textView, i2, jn8Var.J0, 1, 20.0f);
        addView(textView, dve.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        n86 n86Var = new n86(context, null);
        this.c = n86Var;
        n86Var.setGravity(1);
        n86Var.setTextSize(1, 15.0f);
        asb.X(n86Var, i2, jn8Var.J0);
        if (!jn8Var.y1) {
            n86Var.setLines(2);
        }
        addView(n86Var, dve.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof mh0) {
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
        boolean z = viewGroup instanceof mh0;
        jn8 jn8Var = this.n;
        if (z) {
            ((mh0) viewGroup).setTopOffset(jn8Var.F1);
        }
        viewGroup.getLayoutParams().height = jn8Var.t1;
        n86 n86Var = this.c;
        n86Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - hm.L(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = hm.L(16.0f);
            textView.setVisibility(8);
            n86Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
