// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sk9 extends TextView {
    public final wo2 a;

    public sk9(Context context, iwb iwbVar) {
        super(context);
        int i = nwb.y8;
        int w0 = nwb.w0(i, iwbVar);
        lxb.X(this, i, iwbVar);
        pg0 Z = nwb.Z(nwb.r1(0.08f, w0), nwb.r1(0.15f, w0), bm.M(13.0f), bm.M(13.0f));
        hxb K = lxb.K(0.08f, i);
        hxb K2 = lxb.K(0.15f, i);
        setBackground(Z);
        lxb.j(this, Z, K, K2, iwbVar);
        setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
        setGravity(17);
        setTypeface(bm.o());
        w7f.a(this);
        wo2 wo2Var = new wo2(R.drawable.arrows_select, 0);
        this.a = wo2Var;
        wo2Var.H = 0.8f;
        float M = bm.M(1.0f);
        wo2Var.r = 0.0f;
        wo2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(zk9 zk9Var) {
        wo2 wo2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        wo2 wo2Var2 = null;
        if (zk9Var == zk9.d) {
            wo2Var = new wo2(R.drawable.mini_gift_sorting_date, 0);
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) kh6.M0(2131745805, null));
        } else {
            if (zk9Var != zk9.c) {
                if (zk9Var == zk9.e) {
                    wo2Var = new wo2(R.drawable.mini_gift_sorting_num, 0);
                    spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) kh6.M0(2131745803, null));
                }
                if (wo2Var2 != null) {
                    float M = bm.M(1.0f);
                    wo2Var2.r = 0.0f;
                    wo2Var2.s = M;
                }
                setText(spannableStringBuilder);
            }
            wo2Var = new wo2(R.drawable.mini_gift_sorting_price, 0);
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) kh6.M0(2131745801, null));
        }
        wo2Var2 = wo2Var;
        if (wo2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
