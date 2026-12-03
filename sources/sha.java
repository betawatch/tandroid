// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class sha extends LinearLayout {
    public TextView a;
    public ma6 b;
    public TextView c;
    public TextView d;
    public int e;
    public int f;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setType(int i) {
        int i2 = this.f;
        TextView textView = this.c;
        ma6 ma6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i != 0) {
            if (i == 1) {
                textView2.setText(of6.M0(2131742347, null));
                ma6Var.setText(of6.M0(2131742346, null));
                textView.setText(of6.M0(2131742344, null));
                textView3.setVisibility(0);
                textView3.setText(of6.M0(2131742345, null));
                return;
            }
            if (i == 2) {
                textView2.setText(of6.M0(2131749289, null));
                ma6Var.setText(of6.M0(2131749290, null));
                textView.setText(of6.M0(2131749291, null));
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        textView2.setText(of6.a0(null, null, 2131752113, ttb.k(new StringBuilder("+"), yg7.s1(i2).X1(Long.valueOf(xgc.h(i2).n)).phone, ec8.g())));
        String M0 = of6.M0(2131752112, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf("**");
        int lastIndexOf = M0.lastIndexOf("**");
        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
            try {
                spannableStringBuilder.setSpan(new fec(of6.M0(2131752111, null), (osb) null), indexOf, lastIndexOf - 2, 33);
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        ma6Var.setText(spannableStringBuilder);
        textView.setText(of6.M0(2131752109, null));
        textView3.setVisibility(0);
        textView3.setText(of6.M0(2131752110, null));
    }
}
