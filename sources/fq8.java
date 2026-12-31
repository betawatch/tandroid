// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fq8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final aa6 c;
    public LinearLayout d;
    public final z08 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ gq8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, fq8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [kr8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [tp8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [sof] */
    public fq8(gq8 gq8Var, Context context, int i) {
        super(context);
        fi0 fi0Var;
        this.n = gq8Var;
        byte b = 1;
        setOrientation(1);
        ar8 ar8Var = (ar8) gq8Var.m1.get(i);
        byte b2 = ar8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            fi0 rr3Var = new rr3(context, gq8Var.K0);
            rr3Var.b.setOnScrollListener(new zp8(gq8Var, b));
            fi0Var = rr3Var;
        } else if (b2 == 14 || b2 == 28) {
            fi0 bb4Var = new bb4(b2 == 28 ? 1 : 0, gq8Var.K0, context);
            bb4Var.b.setOnScrollListener(new zp8(gq8Var, b3));
            fi0Var = bb4Var;
        } else {
            fi0Var = b2 == 5 ? new aq8(context, gq8Var.a) : b2 == 10 ? new tp8(context, gq8Var.K0) : new sof(context, gq8Var.v1, gq8Var.a, ar8Var.a, gq8Var.K0);
        }
        this.f = fi0Var;
        addView(fi0Var);
        this.e = fi0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = ave.d5;
        of4.x(textView, i2, gq8Var.K0, 1, 20.0f);
        addView(textView, g2i.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        aa6 aa6Var = new aa6(context, null);
        this.c = aa6Var;
        aa6Var.setGravity(1);
        aa6Var.setTextSize(1, 15.0f);
        bwe.X(aa6Var, i2, gq8Var.K0);
        if (!gq8Var.x1) {
            aa6Var.setLines(2);
        }
        addView(aa6Var, g2i.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof fi0) {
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
        boolean z = viewGroup instanceof fi0;
        gq8 gq8Var = this.n;
        if (z) {
            ((fi0) viewGroup).setTopOffset(gq8Var.E1);
        }
        viewGroup.getLayoutParams().height = gq8Var.s1;
        aa6 aa6Var = this.c;
        aa6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = pm.M(16.0f);
            textView.setVisibility(8);
            aa6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
