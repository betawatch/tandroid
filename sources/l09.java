// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l09 extends LinearLayout {
    public int a;
    public final TextView b;
    public final mi6 c;
    public LinearLayout d;
    public final y98 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ m09 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, l09] */
    /* JADX WARN: Type inference failed for: r15v10, types: [u19] */
    /* JADX WARN: Type inference failed for: r15v9, types: [zz8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [s0d] */
    public l09(m09 m09Var, Context context, int i) {
        super(context);
        hi0 hi0Var;
        this.n = m09Var;
        byte b = 1;
        setOrientation(1);
        j19 j19Var = (j19) m09Var.m1.get(i);
        byte b2 = j19Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            hi0 hv3Var = new hv3(context, m09Var.K0);
            hv3Var.b.setOnScrollListener(new f09(m09Var, b));
            hi0Var = hv3Var;
        } else if (b2 == 14 || b2 == 28) {
            hi0 xf4Var = new xf4(b2 == 28 ? 1 : 0, m09Var.K0, context);
            xf4Var.b.setOnScrollListener(new f09(m09Var, b3));
            hi0Var = xf4Var;
        } else {
            hi0Var = b2 == 5 ? new g09(context, m09Var.a) : b2 == 10 ? new zz8(context, m09Var.K0) : new s0d(context, m09Var.v1, m09Var.a, j19Var.a, m09Var.K0);
        }
        this.f = hi0Var;
        addView(hi0Var);
        this.e = hi0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = j6c.d5;
        nk4.w(textView, i2, m09Var.K0, 1, 20.0f);
        addView(textView, zdf.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        mi6 mi6Var = new mi6(context, null);
        this.c = mi6Var;
        mi6Var.setGravity(1);
        mi6Var.setTextSize(1, 15.0f);
        m7c.X(mi6Var, i2, m09Var.K0);
        if (!m09Var.x1) {
            mi6Var.setLines(2);
        }
        addView(mi6Var, zdf.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof hi0) {
            setTranslationY(0.0f);
            return super.drawChild(canvas, view, j);
        }
        setTranslationY(this.n.E1);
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
        boolean z = viewGroup instanceof hi0;
        m09 m09Var = this.n;
        if (z) {
            ((hi0) viewGroup).setTopOffset(m09Var.E1);
        }
        viewGroup.getLayoutParams().height = m09Var.s1;
        mi6 mi6Var = this.c;
        mi6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - cm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = cm.M(16.0f);
            textView.setVisibility(8);
            mi6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
