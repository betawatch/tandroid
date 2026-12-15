// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class nla extends LinearLayout {
    public TextView a;
    public gd6 b;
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
        gd6 gd6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i != 0) {
            if (i == 1) {
                textView2.setText(ii6.M0(2131742260, null));
                gd6Var.setText(ii6.M0(2131742259, null));
                textView.setText(ii6.M0(2131742257, null));
                textView3.setVisibility(0);
                textView3.setText(ii6.M0(2131742258, null));
                return;
            }
            if (i == 2) {
                textView2.setText(ii6.M0(2131749264, null));
                gd6Var.setText(ii6.M0(2131749265, null));
                textView.setText(ii6.M0(2131749266, null));
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        textView2.setText(ii6.a0(null, null, 2131752115, l4c.k(new StringBuilder("+"), mj7.s1(i2).X1(Long.valueOf(glc.h(i2).n)).phone, wf8.g())));
        String M0 = ii6.M0(2131752114, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf("**");
        int lastIndexOf = M0.lastIndexOf("**");
        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
            try {
                spannableStringBuilder.setSpan(new mic(ii6.M0(2131752113, null), (xwb) null), indexOf, lastIndexOf - 2, 33);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        gd6Var.setText(spannableStringBuilder);
        textView.setText(ii6.M0(2131752111, null));
        textView3.setVisibility(0);
        textView3.setText(ii6.M0(2131752112, null));
    }
}
