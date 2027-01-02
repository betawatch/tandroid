// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p81 extends FrameLayout {
    public final cg2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ l81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p81(l81 l81Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = l81Var;
        cg2 cg2Var = new cg2(21, null, context);
        this.a = cg2Var;
        cg2Var.setDrawBackgroundAsArc(14);
        cg2Var.b(eve.c7, eve.a7, eve.e7);
        View view = new View(getContext());
        view.setOnClickListener(new x71(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        fwe.X(textView, eve.h6, null);
        if (md6.a0) {
            addView(cg2Var, f2i.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, f2i.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, f2i.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, f2i.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(cg2Var, f2i.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, f2i.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, f2i.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, f2i.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (md6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - pm.M(48.0f), getMeasuredHeight() - 1, eve.h0);
            } else {
                canvas.drawLine(getMeasuredWidth() - pm.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, eve.h0);
            }
        }
    }
}
