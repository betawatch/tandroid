// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ps9 extends TextView {
    public final mq2 a;

    public ps9(Context context, f6c f6cVar) {
        super(context);
        int i = j6c.s8;
        int u0 = j6c.u0(i, f6cVar);
        m7c.X(this, i, f6cVar);
        w2a W = j6c.W(j6c.p1(0.08f, u0), j6c.p1(0.15f, u0), cm.M(13.0f), cm.M(13.0f));
        i7c K = m7c.K(0.08f, i);
        i7c K2 = m7c.K(0.15f, i);
        setBackground(W);
        m7c.j(this, W, K, K2, f6cVar);
        setPadding(cm.M(11.0f), 0, cm.M(11.0f), 0);
        setGravity(17);
        setTypeface(cm.o());
        nkf.a(this);
        mq2 mq2Var = new mq2(R.drawable.arrows_select, 0);
        this.a = mq2Var;
        mq2Var.K = 0.8f;
        float M = cm.M(1.0f);
        mq2Var.r = 0.0f;
        mq2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(xs9 xs9Var) {
        mq2 mq2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        mq2 mq2Var2 = null;
        if (xs9Var != xs9.d) {
            if (xs9Var == xs9.b || xs9Var == xs9.c) {
                mq2 mq2Var3 = new mq2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(mq2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) on6.M0(xs9Var.a, null));
                mq2Var2 = mq2Var3;
            } else if (xs9Var == xs9.e) {
                mq2Var = new mq2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) on6.M0(2131745743, null));
            }
            if (mq2Var2 != null) {
                float M = cm.M(1.0f);
                mq2Var2.r = 0.0f;
                mq2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        mq2Var = new mq2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) on6.M0(2131745745, null));
        mq2Var2 = mq2Var;
        if (mq2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
