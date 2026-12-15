// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sl9 extends TextView {
    public final ip2 a;

    public sl9(Context context, cyb cybVar) {
        super(context);
        int i = gyb.s8;
        int u0 = gyb.u0(i, cybVar);
        izb.X(this, i, cybVar);
        zv9 W = gyb.W(gyb.p1(0.08f, u0), gyb.p1(0.15f, u0), bm.M(13.0f), bm.M(13.0f));
        ezb K = izb.K(0.08f, i);
        ezb K2 = izb.K(0.15f, i);
        setBackground(W);
        izb.j(this, W, K, K2, cybVar);
        setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
        setGravity(17);
        setTypeface(bm.o());
        v9f.a(this);
        ip2 ip2Var = new ip2(R.drawable.arrows_select, 0);
        this.a = ip2Var;
        ip2Var.H = 0.8f;
        float M = bm.M(1.0f);
        ip2Var.r = 0.0f;
        ip2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(zl9 zl9Var) {
        ip2 ip2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        ip2 ip2Var2 = null;
        if (zl9Var != zl9.d) {
            if (zl9Var == zl9.b || zl9Var == zl9.c) {
                ip2 ip2Var3 = new ip2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(ip2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ki6.M0(zl9Var.a, null));
                ip2Var2 = ip2Var3;
            } else if (zl9Var == zl9.e) {
                ip2Var = new ip2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ki6.M0(2131745779, null));
            }
            if (ip2Var2 != null) {
                float M = bm.M(1.0f);
                ip2Var2.r = 0.0f;
                ip2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        ip2Var = new ip2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131745781, null));
        ip2Var2 = ip2Var;
        if (ip2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
