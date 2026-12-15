// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class mla extends LinearLayout {
    public TextView a;
    public fd6 b;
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
        fd6 fd6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i != 0) {
            if (i == 1) {
                textView2.setText(hi6.M0(2131742260, null));
                fd6Var.setText(hi6.M0(2131742259, null));
                textView.setText(hi6.M0(2131742257, null));
                textView3.setVisibility(0);
                textView3.setText(hi6.M0(2131742258, null));
                return;
            }
            if (i == 2) {
                textView2.setText(hi6.M0(2131749264, null));
                fd6Var.setText(hi6.M0(2131749265, null));
                textView.setText(hi6.M0(2131749266, null));
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        textView2.setText(hi6.a0(null, null, 2131752115, j4c.k(new StringBuilder("+"), lj7.s1(i2).X1(Long.valueOf(dlc.h(i2).n)).phone, vf8.g())));
        String M0 = hi6.M0(2131752114, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf("**");
        int lastIndexOf = M0.lastIndexOf("**");
        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
            try {
                spannableStringBuilder.setSpan(new kic(hi6.M0(2131752113, null), (vwb) null), indexOf, lastIndexOf - 2, 33);
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        fd6Var.setText(spannableStringBuilder);
        textView.setText(hi6.M0(2131752111, null));
        textView3.setVisibility(0);
        textView3.setText(hi6.M0(2131752112, null));
    }
}
