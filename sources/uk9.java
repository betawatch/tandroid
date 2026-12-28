// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uk9 extends TextView {
    public final so2 a;

    public uk9(Context context, wie wieVar) {
        super(context);
        int i = aje.s8;
        int u0 = aje.u0(i, wieVar);
        cke.X(this, i, wieVar);
        wu9 X = aje.X(aje.q1(0.08f, u0), aje.q1(0.15f, u0), nm.M(13.0f), nm.M(13.0f));
        yje K = cke.K(0.08f, i);
        yje K2 = cke.K(0.15f, i);
        setBackground(X);
        cke.j(this, X, K, K2, wieVar);
        setPadding(nm.M(11.0f), 0, nm.M(11.0f), 0);
        setGravity(17);
        setTypeface(nm.o());
        cxh.a(this);
        so2 so2Var = new so2(R.drawable.arrows_select, 0);
        this.a = so2Var;
        so2Var.K = 0.8f;
        float M = nm.M(1.0f);
        so2Var.r = 0.0f;
        so2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(cl9 cl9Var) {
        so2 so2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        so2 so2Var2 = null;
        if (cl9Var != cl9.d) {
            if (cl9Var == cl9.b || cl9Var == cl9.c) {
                so2 so2Var3 = new so2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(so2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ki6.M0(cl9Var.a, null));
                so2Var2 = so2Var3;
            } else if (cl9Var == cl9.e) {
                so2Var = new so2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ki6.M0(2131745701, null));
            }
            if (so2Var2 != null) {
                float M = nm.M(1.0f);
                so2Var2.r = 0.0f;
                so2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        so2Var = new so2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131745703, null));
        so2Var2 = so2Var;
        if (so2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
