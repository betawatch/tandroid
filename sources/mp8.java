// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mp8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final t96 c;
    public LinearLayout d;
    public final dz7 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ np8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, mp8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [uq8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [bp8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [clc] */
    public mp8(np8 np8Var, Context context, int i) {
        super(context);
        wg0 wg0Var;
        this.n = np8Var;
        byte b = 1;
        setOrientation(1);
        jq8 jq8Var = (jq8) np8Var.j1.get(i);
        byte b2 = jq8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            wg0 zq3Var = new zq3(context, np8Var.H0);
            zq3Var.b.setOnScrollListener(new gp8(np8Var, b));
            wg0Var = zq3Var;
        } else if (b2 == 14 || b2 == 28) {
            wg0 ta4Var = new ta4(b2 == 28 ? 1 : 0, np8Var.H0, context);
            ta4Var.b.setOnScrollListener(new gp8(np8Var, b3));
            wg0Var = ta4Var;
        } else {
            wg0Var = b2 == 5 ? new hp8(context, np8Var.a) : b2 == 10 ? new bp8(context, np8Var.H0) : new clc(context, np8Var.s1, np8Var.a, jq8Var.a, np8Var.H0);
        }
        this.f = wg0Var;
        addView(wg0Var);
        this.e = wg0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = ctb.j5;
        of4.x(textView, i2, np8Var.H0, 1, 20.0f);
        addView(textView, uxe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        t96 t96Var = new t96(context, null);
        this.c = t96Var;
        t96Var.setGravity(1);
        t96Var.setTextSize(1, 15.0f);
        aub.X(t96Var, i2, np8Var.H0);
        if (!np8Var.u1) {
            t96Var.setLines(2);
        }
        addView(t96Var, uxe.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof wg0) {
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
        boolean z = viewGroup instanceof wg0;
        np8 np8Var = this.n;
        if (z) {
            ((wg0) viewGroup).setTopOffset(np8Var.B1);
        }
        viewGroup.getLayoutParams().height = np8Var.p1;
        t96 t96Var = this.c;
        t96Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = gl.M(16.0f);
            textView.setVisibility(8);
            t96Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
