// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class lja extends LinearLayout {
    public TextView a;
    public db6 b;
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
        db6 db6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i != 0) {
            if (i == 1) {
                textView2.setText(fg6.M0(2131742303, null));
                db6Var.setText(fg6.M0(2131742302, null));
                textView.setText(fg6.M0(2131742300, null));
                textView3.setVisibility(0);
                textView3.setText(fg6.M0(2131742301, null));
                return;
            }
            if (i == 2) {
                textView2.setText(fg6.M0(2131749290, null));
                db6Var.setText(fg6.M0(2131749291, null));
                textView.setText(fg6.M0(2131749292, null));
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        textView2.setText(fg6.a0(null, null, 2131752114, pvb.k(new StringBuilder("+"), qh7.s1(i2).X1(Long.valueOf(uic.h(i2).n)).phone, ud8.g())));
        String M0 = fg6.M0(2131752113, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf("**");
        int lastIndexOf = M0.lastIndexOf("**");
        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
            try {
                spannableStringBuilder.setSpan(new cgc(fg6.M0(2131752112, null), (jub) null), indexOf, lastIndexOf - 2, 33);
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        db6Var.setText(spannableStringBuilder);
        textView.setText(fg6.M0(2131752110, null));
        textView3.setVisibility(0);
        textView3.setText(fg6.M0(2131752111, null));
    }
}
