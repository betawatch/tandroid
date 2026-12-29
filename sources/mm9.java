// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mm9 extends TextView {
    public final to2 a;

    public mm9(Context context, ule uleVar) {
        super(context);
        int i = yle.s8;
        int u0 = yle.u0(i, uleVar);
        ane.X(this, i, uleVar);
        qw9 X = yle.X(yle.q1(0.08f, u0), yle.q1(0.15f, u0), nm.M(13.0f), nm.M(13.0f));
        wme K = ane.K(0.08f, i);
        wme K2 = ane.K(0.15f, i);
        setBackground(X);
        ane.j(this, X, K, K2, uleVar);
        setPadding(nm.M(11.0f), 0, nm.M(11.0f), 0);
        setGravity(17);
        setTypeface(nm.o());
        u0i.a(this);
        to2 to2Var = new to2(R.drawable.arrows_select, 0);
        this.a = to2Var;
        to2Var.K = 0.8f;
        float M = nm.M(1.0f);
        to2Var.r = 0.0f;
        to2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(wm9 wm9Var) {
        to2 to2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        to2 to2Var2 = null;
        if (wm9Var != wm9.d) {
            if (wm9Var == wm9.b || wm9Var == wm9.c) {
                to2 to2Var3 = new to2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(to2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) fj6.M0(wm9Var.a, null));
                to2Var2 = to2Var3;
            } else if (wm9Var == wm9.e) {
                to2Var = new to2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) fj6.M0(2131745668, null));
            }
            if (to2Var2 != null) {
                float M = nm.M(1.0f);
                to2Var2.r = 0.0f;
                to2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        to2Var = new to2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fj6.M0(2131745670, null));
        to2Var2 = to2Var;
        if (to2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
