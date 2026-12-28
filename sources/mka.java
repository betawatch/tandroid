// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class mka extends LinearLayout {
    public TextView a;
    public kd6 b;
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
        kd6 kd6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i != 0) {
            if (i == 1) {
                textView2.setText(ki6.M0(2131742149, null));
                kd6Var.setText(ki6.M0(2131742148, null));
                textView.setText(ki6.M0(2131742146, null));
                textView3.setVisibility(0);
                textView3.setText(ki6.M0(2131742147, null));
                return;
            }
            if (i == 2) {
                textView2.setText(ki6.M0(2131749185, null));
                kd6Var.setText(ki6.M0(2131749186, null));
                textView.setText(ki6.M0(2131749187, null));
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        textView2.setText(ki6.a0(null, null, 2131752079, emb.l(new StringBuilder("+"), gj7.w1(i2).b2(Long.valueOf(b6f.h(i2).n)).phone, sf8.g())));
        String M0 = ki6.M0(2131752078, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf("**");
        int lastIndexOf = M0.lastIndexOf("**");
        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
            try {
                spannableStringBuilder.setSpan(new h3f(ki6.M0(2131752077, null), (she) null), indexOf, lastIndexOf - 2, 33);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        kd6Var.setText(spannableStringBuilder);
        textView.setText(ki6.M0(2131752075, null));
        textView3.setVisibility(0);
        textView3.setText(ki6.M0(2131752076, null));
    }
}
