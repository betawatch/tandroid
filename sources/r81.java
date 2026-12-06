// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r81 extends FrameLayout {
    public final ii2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ n81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r81(n81 n81Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = n81Var;
        ii2 ii2Var = new ii2(21, null, context);
        this.a = ii2Var;
        ii2Var.setDrawBackgroundAsArc(14);
        ii2Var.b(svb.i7, svb.g7, svb.k7);
        View view = new View(getContext());
        view.setOnClickListener(new k1(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        qwb.X(textView, svb.n6, null);
        if (fg6.a0) {
            addView(ii2Var, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, n0f.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, n0f.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, n0f.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(ii2Var, n0f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, n0f.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, n0f.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, n0f.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (fg6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - ul.M(48.0f), getMeasuredHeight() - 1, svb.j0);
            } else {
                canvas.drawLine(getMeasuredWidth() - ul.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, svb.j0);
            }
        }
    }
}
