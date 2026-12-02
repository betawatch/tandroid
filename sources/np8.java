// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class np8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final t96 c;
    public LinearLayout d;
    public final ez7 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ op8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, np8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [vq8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [cp8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [flc] */
    public np8(op8 op8Var, Context context, int i) {
        super(context);
        wg0 wg0Var;
        this.n = op8Var;
        byte b = 1;
        setOrientation(1);
        kq8 kq8Var = (kq8) op8Var.j1.get(i);
        byte b2 = kq8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            wg0 yq3Var = new yq3(context, op8Var.H0);
            yq3Var.b.setOnScrollListener(new hp8(op8Var, b));
            wg0Var = yq3Var;
        } else if (b2 == 14 || b2 == 28) {
            wg0 sa4Var = new sa4(b2 == 28 ? 1 : 0, op8Var.H0, context);
            sa4Var.b.setOnScrollListener(new hp8(op8Var, b3));
            wg0Var = sa4Var;
        } else {
            wg0Var = b2 == 5 ? new ip8(context, op8Var.a) : b2 == 10 ? new cp8(context, op8Var.H0) : new flc(context, op8Var.s1, op8Var.a, kq8Var.a, op8Var.H0);
        }
        this.f = wg0Var;
        addView(wg0Var);
        this.e = wg0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = etb.j5;
        nf4.x(textView, i2, op8Var.H0, 1, 20.0f);
        addView(textView, vxe.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        t96 t96Var = new t96(context, null);
        this.c = t96Var;
        t96Var.setGravity(1);
        t96Var.setTextSize(1, 15.0f);
        cub.X(t96Var, i2, op8Var.H0);
        if (!op8Var.u1) {
            t96Var.setLines(2);
        }
        addView(t96Var, vxe.t(-1, -2, 1, 21, 10, 21, 16));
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
        op8 op8Var = this.n;
        if (z) {
            ((wg0) viewGroup).setTopOffset(op8Var.B1);
        }
        viewGroup.getLayoutParams().height = op8Var.p1;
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
