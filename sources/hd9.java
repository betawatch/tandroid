// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hd9 extends TextView {
    public final jm2 a;

    public hd9(Context context, ave aveVar) {
        super(context);
        int i = eve.s8;
        int u0 = eve.u0(i, aveVar);
        fwe.X(this, i, aveVar);
        km9 X = eve.X(eve.q1(0.08f, u0), eve.q1(0.15f, u0), pm.M(13.0f), pm.M(13.0f));
        bwe K = fwe.K(0.08f, i);
        bwe K2 = fwe.K(0.15f, i);
        setBackground(X);
        fwe.j(this, X, K, K2, aveVar);
        setPadding(pm.M(11.0f), 0, pm.M(11.0f), 0);
        setGravity(17);
        setTypeface(pm.o());
        bai.a(this);
        jm2 jm2Var = new jm2(R.drawable.arrows_select, 0);
        this.a = jm2Var;
        jm2Var.K = 0.8f;
        float M = pm.M(1.0f);
        jm2Var.r = 0.0f;
        jm2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(od9 od9Var) {
        jm2 jm2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        jm2 jm2Var2 = null;
        if (od9Var != od9.d) {
            if (od9Var == od9.b || od9Var == od9.c) {
                jm2 jm2Var3 = new jm2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(jm2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) md6.M0(od9Var.a, null));
                jm2Var2 = jm2Var3;
            } else if (od9Var == od9.e) {
                jm2Var = new jm2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) md6.M0(2131745668, null));
            }
            if (jm2Var2 != null) {
                float M = pm.M(1.0f);
                jm2Var2.r = 0.0f;
                jm2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        jm2Var = new jm2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) md6.M0(2131745670, null));
        jm2Var2 = jm2Var;
        if (jm2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
