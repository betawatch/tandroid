// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class kba extends LinearLayout {
    public TextView a;
    public x76 b;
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
        x76 x76Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i != 0) {
            if (i == 1) {
                textView2.setText(md6.M0(2131742050, null));
                x76Var.setText(md6.M0(2131742049, null));
                textView.setText(md6.M0(2131742047, null));
                textView3.setVisibility(0);
                textView3.setText(md6.M0(2131742048, null));
                return;
            }
            if (i == 2) {
                textView2.setText(md6.M0(2131749185, null));
                x76Var.setText(md6.M0(2131749186, null));
                textView.setText(md6.M0(2131749187, null));
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        textView2.setText(md6.a0(null, null, 2131752079, dja.l(new StringBuilder("+"), rd7.w1(i2).b2(Long.valueOf(yhf.h(i2).n)).phone, x98.g())));
        String M0 = md6.M0(2131752078, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf("**");
        int lastIndexOf = M0.lastIndexOf("**");
        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
            try {
                spannableStringBuilder.setSpan(new dff(md6.M0(2131752077, null), (ute) null), indexOf, lastIndexOf - 2, 33);
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        x76Var.setText(spannableStringBuilder);
        textView.setText(md6.M0(2131752075, null));
        textView3.setVisibility(0);
        textView3.setText(md6.M0(2131752076, null));
    }
}
