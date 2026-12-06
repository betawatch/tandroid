// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sr8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final db6 c;
    public LinearLayout d;
    public final i18 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ tr8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, sr8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [at8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [hr8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [xnc] */
    public sr8(tr8 tr8Var, Context context, int i) {
        super(context);
        oh0 oh0Var;
        this.n = tr8Var;
        byte b = 1;
        setOrientation(1);
        ps8 ps8Var = (ps8) tr8Var.j1.get(i);
        byte b2 = ps8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            oh0 yr3Var = new yr3(context, tr8Var.H0);
            yr3Var.b.setOnScrollListener(new mr8(tr8Var, b));
            oh0Var = yr3Var;
        } else if (b2 == 14 || b2 == 28) {
            oh0 qb4Var = new qb4(b2 == 28 ? 1 : 0, tr8Var.H0, context);
            qb4Var.b.setOnScrollListener(new mr8(tr8Var, b3));
            oh0Var = qb4Var;
        } else {
            oh0Var = b2 == 5 ? new nr8(context, tr8Var.a) : b2 == 10 ? new hr8(context, tr8Var.H0) : new xnc(context, tr8Var.s1, tr8Var.a, ps8Var.a, tr8Var.H0);
        }
        this.f = oh0Var;
        addView(oh0Var);
        this.e = oh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = svb.j5;
        xg4.w(textView, i2, tr8Var.H0, 1, 20.0f);
        addView(textView, n0f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        db6 db6Var = new db6(context, null);
        this.c = db6Var;
        db6Var.setGravity(1);
        db6Var.setTextSize(1, 15.0f);
        qwb.X(db6Var, i2, tr8Var.H0);
        if (!tr8Var.u1) {
            db6Var.setLines(2);
        }
        addView(db6Var, n0f.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof oh0) {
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
        boolean z = viewGroup instanceof oh0;
        tr8 tr8Var = this.n;
        if (z) {
            ((oh0) viewGroup).setTopOffset(tr8Var.B1);
        }
        viewGroup.getLayoutParams().height = tr8Var.p1;
        db6 db6Var = this.c;
        db6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - ul.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = ul.M(16.0f);
            textView.setVisibility(8);
            db6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
