// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cv8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final od6 c;
    public LinearLayout d;
    public final j58 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ dv8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, cv8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [jw8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [qu8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [qgf] */
    public cv8(dv8 dv8Var, Context context, int i) {
        super(context);
        li0 li0Var;
        this.n = dv8Var;
        byte b = 1;
        setOrientation(1);
        zv8 zv8Var = (zv8) dv8Var.m1.get(i);
        byte b2 = zv8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            li0 ht3Var = new ht3(context, dv8Var.K0);
            ht3Var.b.setOnScrollListener(new wu8(dv8Var, b));
            li0Var = ht3Var;
        } else if (b2 == 14 || b2 == 28) {
            li0 cd4Var = new cd4(b2 == 28 ? 1 : 0, dv8Var.K0, context);
            cd4Var.b.setOnScrollListener(new wu8(dv8Var, b3));
            li0Var = cd4Var;
        } else {
            li0Var = b2 == 5 ? new xu8(context, dv8Var.a) : b2 == 10 ? new qu8(context, dv8Var.K0) : new qgf(context, dv8Var.v1, dv8Var.a, zv8Var.a, dv8Var.K0);
        }
        this.f = li0Var;
        addView(li0Var);
        this.e = li0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = yle.d5;
        sh4.w(textView, i2, dv8Var.K0, 1, 20.0f);
        addView(textView, euh.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        od6 od6Var = new od6(context, null);
        this.c = od6Var;
        od6Var.setGravity(1);
        od6Var.setTextSize(1, 15.0f);
        ane.X(od6Var, i2, dv8Var.K0);
        if (!dv8Var.x1) {
            od6Var.setLines(2);
        }
        addView(od6Var, euh.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof li0) {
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
        boolean z = viewGroup instanceof li0;
        dv8 dv8Var = this.n;
        if (z) {
            ((li0) viewGroup).setTopOffset(dv8Var.E1);
        }
        viewGroup.getLayoutParams().height = dv8Var.s1;
        od6 od6Var = this.c;
        od6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = nm.M(16.0f);
            textView.setVisibility(8);
            od6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
