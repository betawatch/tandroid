// default package

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m25 extends LinearLayout {
    public final y71 a;
    public final y71 b;
    public final y71 c;
    public final long d;

    public m25(Context context, int i) {
        super(context);
        TLRPC.TL_emojiList a = ie0.a(i);
        setOrientation(1);
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageDrawable(new qi9(R.raw.utyan_gallery, an.M(110.0f), an.M(110.0f)));
        if (!an.S1()) {
            addView(vg0Var, hyg.r(q28.u1, q28.u1, 49));
        }
        TextView k = dd9.k(context, 1, 20.0f);
        hrd.X(k, fqd.A6, null);
        k.setGravity(1);
        k.setText(oo6.M0(2131750363, null));
        k.setTypeface(an.o());
        addView(k, hyg.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        hrd.X(textView, fqd.W6, null);
        textView.setGravity(1);
        textView.setText(oo6.M0(aee.h(i).p() ? 2131750358 : 2131750359, null));
        textView.setMaxWidth(an.M(260.0f));
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView, hyg.t(-2, -2, 49, 0, 0, 0, 14));
        y71 y71Var = new y71(null, context, true);
        this.a = y71Var;
        y71Var.f();
        y71Var.i(oo6.M0(2131750362, null), false, true);
        addView(y71Var, hyg.r(-2, 44, 49));
        y71 y71Var2 = new y71(null, context, false);
        this.b = y71Var2;
        y71Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new gr2(R.drawable.outline_attach_camera_24, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) oo6.M0(2131750360, null));
        y71Var2.i(spannableStringBuilder, false, true);
        addView(y71Var2, hyg.t(-2, 44, 49, 0, 8, 0, 0));
        y71 y71Var3 = new y71(null, context, false);
        this.c = y71Var3;
        y71Var3.f();
        y71Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d = 0L;
        } else {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new ao(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        }
        spannableStringBuilder2.append((CharSequence) oo6.M0(2131743246, null));
        y71Var3.i(spannableStringBuilder2, false, true);
        addView(y71Var3, hyg.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(an.M(44.0f), TLObject.FLAG_30);
        y71 y71Var = this.a;
        y71Var.setUseWrapContent(true);
        y71 y71Var2 = this.b;
        y71Var2.setUseWrapContent(true);
        y71 y71Var3 = this.c;
        y71Var3.setUseWrapContent(true);
        y71Var.measure(makeMeasureSpec, makeMeasureSpec2);
        y71Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        y71Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        y71Var.setUseWrapContent(false);
        y71Var2.setUseWrapContent(false);
        y71Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(y71Var.getMeasuredWidth(), y71Var2.getMeasuredWidth()), y71Var3.getMeasuredWidth());
        y71Var.getLayoutParams().width = an.M(80.0f) + max;
        y71Var2.getLayoutParams().width = an.M(80.0f) + max;
        y71Var3.getLayoutParams().width = an.M(80.0f) + max;
        super.onMeasure(i, i2);
    }

    public void setUseAnEmojiVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }
}
