// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kk9 extends TextView {
    public final wo2 a;

    public kk9(Context context, ewb ewbVar) {
        super(context);
        int i = jwb.y8;
        int w0 = jwb.w0(i, ewbVar);
        hxb.X(this, i, ewbVar);
        pg0 Z = jwb.Z(jwb.r1(0.08f, w0), jwb.r1(0.15f, w0), am.M(13.0f), am.M(13.0f));
        dxb K = hxb.K(0.08f, i);
        dxb K2 = hxb.K(0.15f, i);
        setBackground(Z);
        hxb.j(this, Z, K, K2, ewbVar);
        setPadding(am.M(11.0f), 0, am.M(11.0f), 0);
        setGravity(17);
        setTypeface(am.o());
        n7f.a(this);
        wo2 wo2Var = new wo2(R.drawable.arrows_select, 0);
        this.a = wo2Var;
        wo2Var.H = 0.8f;
        float M = am.M(1.0f);
        wo2Var.r = 0.0f;
        wo2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(rk9 rk9Var) {
        wo2 wo2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        wo2 wo2Var2 = null;
        if (rk9Var != rk9.d) {
            if (rk9Var == rk9.b || rk9Var == rk9.c) {
                wo2 wo2Var3 = new wo2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(wo2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) jh6.M0(rk9Var.a, null));
                wo2Var2 = wo2Var3;
            } else if (rk9Var == rk9.e) {
                wo2Var = new wo2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) jh6.M0(2131745795, null));
            }
            if (wo2Var2 != null) {
                float M = am.M(1.0f);
                wo2Var2.r = 0.0f;
                wo2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        wo2Var = new wo2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) jh6.M0(2131745797, null));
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
