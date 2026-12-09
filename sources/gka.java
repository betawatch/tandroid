// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class gka extends LinearLayout {
    public TextView a;
    public ic6 b;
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
        ic6 ic6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i != 0) {
            if (i == 1) {
                textView2.setText(kh6.M0(2131742294, null));
                ic6Var.setText(kh6.M0(2131742293, null));
                textView.setText(kh6.M0(2131742291, null));
                textView3.setVisibility(0);
                textView3.setText(kh6.M0(2131742292, null));
                return;
            }
            if (i == 2) {
                textView2.setText(kh6.M0(2131749281, null));
                ic6Var.setText(kh6.M0(2131749282, null));
                textView.setText(kh6.M0(2131749283, null));
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        textView2.setText(kh6.a0(null, null, 2131752114, kwb.k(new StringBuilder("+"), xi7.s1(i2).X1(Long.valueOf(njc.h(i2).n)).phone, ze8.g())));
        String M0 = kh6.M0(2131752113, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf("**");
        int lastIndexOf = M0.lastIndexOf("**");
        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
            try {
                spannableStringBuilder.setSpan(new wgc(kh6.M0(2131752112, null), (fvb) null), indexOf, lastIndexOf - 2, 33);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        ic6Var.setText(spannableStringBuilder);
        textView.setText(kh6.M0(2131752110, null));
        textView3.setVisibility(0);
        textView3.setText(kh6.M0(2131752111, null));
    }
}
