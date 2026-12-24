// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gu9 extends TextView {
    public final pr2 a;

    public gu9(Context context, h8c h8cVar) {
        super(context);
        int i = l8c.s8;
        int u0 = l8c.u0(i, h8cVar);
        n9c.X(this, i, h8cVar);
        l4a X = l8c.X(l8c.q1(0.08f, u0), l8c.q1(0.15f, u0), cn.M(13.0f), cn.M(13.0f));
        j9c K = n9c.K(0.08f, i);
        j9c K2 = n9c.K(0.15f, i);
        setBackground(X);
        n9c.j(this, X, K, K2, h8cVar);
        setPadding(cn.M(11.0f), 0, cn.M(11.0f), 0);
        setGravity(17);
        setTypeface(cn.o());
        anf.a(this);
        pr2 pr2Var = new pr2(R.drawable.arrows_select, 0);
        this.a = pr2Var;
        pr2Var.K = 0.8f;
        float M = cn.M(1.0f);
        pr2Var.r = 0.0f;
        pr2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(ou9 ou9Var) {
        pr2 pr2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        pr2 pr2Var2 = null;
        if (ou9Var != ou9.d) {
            if (ou9Var == ou9.b || ou9Var == ou9.c) {
                pr2 pr2Var3 = new pr2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(pr2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) xo6.M0(ou9Var.a, null));
                pr2Var2 = pr2Var3;
            } else if (ou9Var == ou9.e) {
                pr2Var = new pr2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) xo6.M0(2131745698, null));
            }
            if (pr2Var2 != null) {
                float M = cn.M(1.0f);
                pr2Var2.r = 0.0f;
                pr2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        pr2Var = new pr2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xo6.M0(2131745700, null));
        pr2Var2 = pr2Var;
        if (pr2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
