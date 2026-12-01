// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class dha extends LinearLayout {
    public TextView a;
    public t96 b;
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
        t96 t96Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i != 0) {
            if (i == 1) {
                textView2.setText(ve6.M0(2131742353, null));
                t96Var.setText(ve6.M0(2131742352, null));
                textView.setText(ve6.M0(2131742350, null));
                textView3.setVisibility(0);
                textView3.setText(ve6.M0(2131742351, null));
                return;
            }
            if (i == 2) {
                textView2.setText(ve6.M0(2131749289, null));
                t96Var.setText(ve6.M0(2131749290, null));
                textView.setText(ve6.M0(2131749291, null));
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        textView2.setText(ve6.a0(null, null, 2131752113, nsb.l(new StringBuilder("+"), fg7.s1(i2).X1(Long.valueOf(bgc.h(i2).n)).phone, ob8.f())));
        String M0 = ve6.M0(2131752112, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf("**");
        int lastIndexOf = M0.lastIndexOf("**");
        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
            try {
                spannableStringBuilder.setSpan(new jdc(ve6.M0(2131752111, null), (urb) null), indexOf, lastIndexOf - 2, 33);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        t96Var.setText(spannableStringBuilder);
        textView.setText(ve6.M0(2131752109, null));
        textView3.setVisibility(0);
        textView3.setText(ve6.M0(2131752110, null));
    }
}
