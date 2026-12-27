// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ka1 extends FrameLayout {
    public final vk2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ ga1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka1(ga1 ga1Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = ga1Var;
        vk2 vk2Var = new vk2(21, null, context);
        this.a = vk2Var;
        vk2Var.setDrawBackgroundAsArc(14);
        vk2Var.b(fqd.c7, fqd.a7, fqd.e7);
        View view = new View(getContext());
        view.setOnClickListener(new s91(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        hrd.X(textView, fqd.h6, null);
        if (oo6.a0) {
            addView(vk2Var, hyg.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, hyg.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, hyg.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, hyg.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(vk2Var, hyg.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, hyg.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, hyg.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, hyg.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (oo6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - an.M(48.0f), getMeasuredHeight() - 1, fqd.h0);
            } else {
                canvas.drawLine(getMeasuredWidth() - an.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, fqd.h0);
            }
        }
    }
}
