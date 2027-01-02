// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fn8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final x76 c;
    public LinearLayout d;
    public final jy7 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ gn8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, fn8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [ho8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [tm8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [rof] */
    public fn8(gn8 gn8Var, Context context, int i) {
        super(context);
        ei0 ei0Var;
        this.n = gn8Var;
        byte b = 1;
        setOrientation(1);
        zn8 zn8Var = (zn8) gn8Var.m1.get(i);
        byte b2 = zn8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            ei0 hq3Var = new hq3(context, gn8Var.K0);
            hq3Var.b.setOnScrollListener(new zm8(gn8Var, b));
            ei0Var = hq3Var;
        } else if (b2 == 14 || b2 == 28) {
            ei0 j94Var = new j94(b2 == 28 ? 1 : 0, gn8Var.K0, context);
            j94Var.b.setOnScrollListener(new zm8(gn8Var, b3));
            ei0Var = j94Var;
        } else {
            ei0Var = b2 == 5 ? new an8(context, gn8Var.a) : b2 == 10 ? new tm8(context, gn8Var.K0) : new rof(context, gn8Var.v1, gn8Var.a, zn8Var.a, gn8Var.K0);
        }
        this.f = ei0Var;
        addView(ei0Var);
        this.e = ei0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = eve.d5;
        vd4.x(textView, i2, gn8Var.K0, 1, 20.0f);
        addView(textView, f2i.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        x76 x76Var = new x76(context, null);
        this.c = x76Var;
        x76Var.setGravity(1);
        x76Var.setTextSize(1, 15.0f);
        fwe.X(x76Var, i2, gn8Var.K0);
        if (!gn8Var.x1) {
            x76Var.setLines(2);
        }
        addView(x76Var, f2i.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof ei0) {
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
        boolean z = viewGroup instanceof ei0;
        gn8 gn8Var = this.n;
        if (z) {
            ((ei0) viewGroup).setTopOffset(gn8Var.E1);
        }
        viewGroup.getLayoutParams().height = gn8Var.s1;
        x76 x76Var = this.c;
        x76Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = pm.M(16.0f);
            textView.setVisibility(8);
            x76Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
