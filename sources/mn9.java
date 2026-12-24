// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mn9 extends TextView {
    public final gp2 a;

    public mn9(Context context, k0c k0cVar) {
        super(context);
        int i = p0c.s8;
        int u0 = p0c.u0(i, k0cVar);
        r1c.X(this, i, k0cVar);
        tx9 X = p0c.X(p0c.p1(0.08f, u0), p0c.p1(0.15f, u0), bm.M(13.0f), bm.M(13.0f));
        n1c K = r1c.K(0.08f, i);
        n1c K2 = r1c.K(0.15f, i);
        setBackground(X);
        r1c.j(this, X, K, K2, k0cVar);
        setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
        setGravity(17);
        setTypeface(bm.o());
        cdf.a(this);
        gp2 gp2Var = new gp2(R.drawable.arrows_select, 0);
        this.a = gp2Var;
        gp2Var.H = 0.8f;
        float M = bm.M(1.0f);
        gp2Var.r = 0.0f;
        gp2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(vn9 vn9Var) {
        gp2 gp2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        gp2 gp2Var2 = null;
        if (vn9Var != vn9.d) {
            if (vn9Var == vn9.b || vn9Var == vn9.c) {
                gp2 gp2Var3 = new gp2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(gp2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) wi6.M0(vn9Var.a, null));
                gp2Var2 = gp2Var3;
            } else if (vn9Var == vn9.e) {
                gp2Var = new gp2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) wi6.M0(2131745729, null));
            }
            if (gp2Var2 != null) {
                float M = bm.M(1.0f);
                gp2Var2.r = 0.0f;
                gp2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        gp2Var = new gp2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) wi6.M0(2131745731, null));
        gp2Var2 = gp2Var;
        if (gp2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
