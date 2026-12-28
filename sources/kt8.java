// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kt8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final kd6 c;
    public LinearLayout d;
    public final q38 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ lt8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, kt8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [qu8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [ys8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [ucf] */
    public kt8(lt8 lt8Var, Context context, int i) {
        super(context);
        li0 li0Var;
        this.n = lt8Var;
        byte b = 1;
        setOrientation(1);
        gu8 gu8Var = (gu8) lt8Var.m1.get(i);
        byte b2 = gu8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            li0 gt3Var = new gt3(context, lt8Var.K0);
            gt3Var.b.setOnScrollListener(new et8(lt8Var, b));
            li0Var = gt3Var;
        } else if (b2 == 14 || b2 == 28) {
            li0 bd4Var = new bd4(b2 == 28 ? 1 : 0, lt8Var.K0, context);
            bd4Var.b.setOnScrollListener(new et8(lt8Var, b3));
            li0Var = bd4Var;
        } else {
            li0Var = b2 == 5 ? new ft8(context, lt8Var.a) : b2 == 10 ? new ys8(context, lt8Var.K0) : new ucf(context, lt8Var.v1, lt8Var.a, gu8Var.a, lt8Var.K0);
        }
        this.f = li0Var;
        addView(li0Var);
        this.e = li0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = aje.d5;
        rh4.w(textView, i2, lt8Var.K0, 1, 20.0f);
        addView(textView, nqh.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        kd6 kd6Var = new kd6(context, null);
        this.c = kd6Var;
        kd6Var.setGravity(1);
        kd6Var.setTextSize(1, 15.0f);
        cke.X(kd6Var, i2, lt8Var.K0);
        if (!lt8Var.x1) {
            kd6Var.setLines(2);
        }
        addView(kd6Var, nqh.t(-1, -2, 1, 21, 10, 21, 16));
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
        lt8 lt8Var = this.n;
        if (z) {
            ((li0) viewGroup).setTopOffset(lt8Var.E1);
        }
        viewGroup.getLayoutParams().height = lt8Var.s1;
        kd6 kd6Var = this.c;
        kd6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - nm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = nm.M(16.0f);
            textView.setVisibility(8);
            kd6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
