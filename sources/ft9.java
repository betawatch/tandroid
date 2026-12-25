// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ft9 extends TextView {
    public final nr2 a;

    public ft9(Context context, z6c z6cVar) {
        super(context);
        int i = d7c.s8;
        int u0 = d7c.u0(i, z6cVar);
        f8c.X(this, i, z6cVar);
        k3a X = d7c.X(d7c.q1(0.08f, u0), d7c.q1(0.15f, u0), cn.M(13.0f), cn.M(13.0f));
        b8c K = f8c.K(0.08f, i);
        b8c K2 = f8c.K(0.15f, i);
        setBackground(X);
        f8c.j(this, X, K, K2, z6cVar);
        setPadding(cn.M(11.0f), 0, cn.M(11.0f), 0);
        setGravity(17);
        setTypeface(cn.o());
        slf.a(this);
        nr2 nr2Var = new nr2(R.drawable.arrows_select, 0);
        this.a = nr2Var;
        nr2Var.K = 0.8f;
        float M = cn.M(1.0f);
        nr2Var.r = 0.0f;
        nr2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(nt9 nt9Var) {
        nr2 nr2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        nr2 nr2Var2 = null;
        if (nt9Var != nt9.d) {
            if (nt9Var == nt9.b || nt9Var == nt9.c) {
                nr2 nr2Var3 = new nr2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(nr2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) uo6.M0(nt9Var.a, null));
                nr2Var2 = nr2Var3;
            } else if (nt9Var == nt9.e) {
                nr2Var = new nr2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) uo6.M0(2131745701, null));
            }
            if (nr2Var2 != null) {
                float M = cn.M(1.0f);
                nr2Var2.r = 0.0f;
                nr2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        nr2Var = new nr2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) uo6.M0(2131745703, null));
        nr2Var2 = nr2Var;
        if (nr2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
