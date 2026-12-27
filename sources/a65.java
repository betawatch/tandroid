// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a65 extends FrameLayout {
    public final u55 a;
    public final w55 b;
    public final /* synthetic */ c65 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a65(c65 c65Var, Context context) {
        super(context);
        int i = c65Var.y1;
        this.c = c65Var;
        int i2 = c65.U1;
        u55 u55Var = new u55(context, c65Var.K0);
        this.a = u55Var;
        addView(u55Var, hyg.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(c65Var.x1);
        textView.setText(oo6.M0(2131745226, null));
        addView(textView, hyg.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        byte b = c65Var.k1;
        if (b != 0 && c65Var.o1 != Integer.MAX_VALUE) {
            u55Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(an.M(8.0f), 0, an.M(14.0f), 0);
        textView2.setText(oo6.M0(2131745699, null));
        textView2.setOnClickListener(new ok3(this, (byte) 28));
        addView(textView2, hyg.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(b == 0 ? 0 : 8);
        w55 w55Var = this.b;
        if (w55Var != null) {
            w55Var.b(c65Var.w1, false);
            return;
        }
        w55 w55Var2 = new w55(i);
        this.b = w55Var2;
        w55Var2.b(c65Var.w1, false);
        this.b.setBounds(0, 0, an.M(18.0f), an.M(18.0f));
        textView2.setCompoundDrawables(null, null, this.b, null);
        textView2.setCompoundDrawablePadding(an.M(2.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
