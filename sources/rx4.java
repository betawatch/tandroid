// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rx4 extends FrameLayout {
    public final lx4 a;
    public final nx4 b;
    public final /* synthetic */ sx4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx4(sx4 sx4Var, Context context) {
        super(context);
        int i = sx4Var.y1;
        this.c = sx4Var;
        int i2 = sx4.U1;
        lx4 lx4Var = new lx4(context, sx4Var.K0);
        this.a = lx4Var;
        addView(lx4Var, f2i.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(sx4Var.x1);
        textView.setText(md6.M0(2131745193, null));
        addView(textView, f2i.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        byte b = sx4Var.k1;
        if (b != 0 && sx4Var.o1 != Integer.MAX_VALUE) {
            lx4Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(pm.M(8.0f), 0, pm.M(14.0f), 0);
        textView2.setText(md6.M0(2131745666, null));
        textView2.setOnClickListener(new af3(this, (byte) 28));
        addView(textView2, f2i.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(b == 0 ? 0 : 8);
        nx4 nx4Var = this.b;
        if (nx4Var != null) {
            nx4Var.b(sx4Var.w1, false);
            return;
        }
        nx4 nx4Var2 = new nx4(i);
        this.b = nx4Var2;
        nx4Var2.b(sx4Var.w1, false);
        this.b.setBounds(0, 0, pm.M(18.0f), pm.M(18.0f));
        textView2.setCompoundDrawables(null, null, this.b, null);
        textView2.setCompoundDrawablePadding(pm.M(2.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
