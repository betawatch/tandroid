// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ah9 extends TextView {
    public final fn2 a;

    public ah9(Context context, wue wueVar) {
        super(context);
        int i = ave.s8;
        int u0 = ave.u0(i, wueVar);
        bwe.X(this, i, wueVar);
        rq9 X = ave.X(ave.q1(0.08f, u0), ave.q1(0.15f, u0), pm.M(13.0f), pm.M(13.0f));
        xve K = bwe.K(0.08f, i);
        xve K2 = bwe.K(0.15f, i);
        setBackground(X);
        bwe.j(this, X, K, K2, wueVar);
        setPadding(pm.M(11.0f), 0, pm.M(11.0f), 0);
        setGravity(17);
        setTypeface(pm.o());
        u8i.a(this);
        fn2 fn2Var = new fn2(R.drawable.arrows_select, 0);
        this.a = fn2Var;
        fn2Var.K = 0.8f;
        float M = pm.M(1.0f);
        fn2Var.r = 0.0f;
        fn2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(jh9 jh9Var) {
        fn2 fn2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        fn2 fn2Var2 = null;
        if (jh9Var != jh9.d) {
            if (jh9Var == jh9.b || jh9Var == jh9.c) {
                fn2 fn2Var3 = new fn2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(fn2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) rf6.M0(jh9Var.a, null));
                fn2Var2 = fn2Var3;
            } else if (jh9Var == jh9.e) {
                fn2Var = new fn2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) rf6.M0(2131745668, null));
            }
            if (fn2Var2 != null) {
                float M = pm.M(1.0f);
                fn2Var2.r = 0.0f;
                fn2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        fn2Var = new fn2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131745670, null));
        fn2Var2 = fn2Var;
        if (fn2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
