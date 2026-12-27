// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b65 extends FrameLayout {
    public final v55 a;
    public final x55 b;
    public final /* synthetic */ d65 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b65(d65 d65Var, Context context) {
        super(context);
        int i = d65Var.y1;
        this.c = d65Var;
        int i2 = d65.U1;
        v55 v55Var = new v55(context, d65Var.K0);
        this.a = v55Var;
        addView(v55Var, tzg.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(d65Var.x1);
        textView.setText(qo6.M0(2131745226, null));
        addView(textView, tzg.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        byte b = d65Var.k1;
        if (b != 0 && d65Var.o1 != Integer.MAX_VALUE) {
            v55Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(an.M(8.0f), 0, an.M(14.0f), 0);
        textView2.setText(qo6.M0(2131745699, null));
        textView2.setOnClickListener(new pk3(this, (byte) 28));
        addView(textView2, tzg.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(b == 0 ? 0 : 8);
        x55 x55Var = this.b;
        if (x55Var != null) {
            x55Var.b(d65Var.w1, false);
            return;
        }
        x55 x55Var2 = new x55(i);
        this.b = x55Var2;
        x55Var2.b(d65Var.w1, false);
        this.b.setBounds(0, 0, an.M(18.0f), an.M(18.0f));
        textView2.setCompoundDrawables(null, null, this.b, null);
        textView2.setCompoundDrawablePadding(an.M(2.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
