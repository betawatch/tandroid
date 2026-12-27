// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class at9 extends TextView {
    public final gr2 a;

    public at9(Context context, bqd bqdVar) {
        super(context);
        int i = fqd.s8;
        int u0 = fqd.u0(i, bqdVar);
        hrd.X(this, i, bqdVar);
        f3a X = fqd.X(fqd.q1(0.08f, u0), fqd.q1(0.15f, u0), an.M(13.0f), an.M(13.0f));
        drd K = hrd.K(0.08f, i);
        drd K2 = hrd.K(0.15f, i);
        setBackground(X);
        hrd.j(this, X, K, K2, bqdVar);
        setPadding(an.M(11.0f), 0, an.M(11.0f), 0);
        setGravity(17);
        setTypeface(an.o());
        y4h.a(this);
        gr2 gr2Var = new gr2(R.drawable.arrows_select, 0);
        this.a = gr2Var;
        gr2Var.K = 0.8f;
        float M = an.M(1.0f);
        gr2Var.r = 0.0f;
        gr2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(jt9 jt9Var) {
        gr2 gr2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        gr2 gr2Var2 = null;
        if (jt9Var != jt9.d) {
            if (jt9Var == jt9.b || jt9Var == jt9.c) {
                gr2 gr2Var3 = new gr2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(gr2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) oo6.M0(jt9Var.a, null));
                gr2Var2 = gr2Var3;
            } else if (jt9Var == jt9.e) {
                gr2Var = new gr2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) oo6.M0(2131745701, null));
            }
            if (gr2Var2 != null) {
                float M = an.M(1.0f);
                gr2Var2.r = 0.0f;
                gr2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        gr2Var = new gr2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) oo6.M0(2131745703, null));
        gr2Var2 = gr2Var;
        if (gr2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
