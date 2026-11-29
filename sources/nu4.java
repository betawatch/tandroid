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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nu4 extends LinearLayout {
    public final c61 a;
    public final c61 b;
    public final c61 c;
    public final long d;

    public nu4(Context context, int i) {
        super(context);
        TLRPC.TL_emojiList a = qc0.a(i);
        setOrientation(1);
        df0 df0Var = new df0(context);
        df0Var.setImageDrawable(new q49(R.raw.utyan_gallery, hm.L(110.0f), hm.L(110.0f)));
        if (!hm.O1()) {
            addView(df0Var, dve.r(op7.u1, op7.u1, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        asb.X(textView, brb.G6, null);
        textView.setGravity(1);
        textView.setText(nd6.M0(2131750412, null));
        textView.setTypeface(hm.o());
        addView(textView, dve.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.c7, null);
        textView2.setGravity(1);
        textView2.setText(nd6.M0(aec.h(i).p() ? 2131750407 : 2131750408, null));
        textView2.setMaxWidth(hm.L(260.0f));
        textView2.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView2, dve.t(-2, -2, 49, 0, 0, 0, 14));
        c61 c61Var = new c61(null, context, true);
        this.a = c61Var;
        c61Var.f();
        c61Var.i(nd6.M0(2131750411, null), false, true);
        addView(c61Var, dve.r(-2, 44, 49));
        c61 c61Var2 = new c61(null, context, false);
        this.b = c61Var2;
        c61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new do2(R.drawable.outline_attach_camera_24, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) nd6.M0(2131750409, null));
        c61Var2.i(spannableStringBuilder, false, true);
        addView(c61Var2, dve.t(-2, 44, 49, 0, 8, 0, 0));
        c61 c61Var3 = new c61(null, context, false);
        this.c = c61Var3;
        c61Var3.f();
        c61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d = 0L;
        } else {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new hn(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        }
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131743420, null));
        c61Var3.i(spannableStringBuilder2, false, true);
        addView(c61Var3, dve.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hm.L(44.0f), TLObject.FLAG_30);
        c61 c61Var = this.a;
        c61Var.setUseWrapContent(true);
        c61 c61Var2 = this.b;
        c61Var2.setUseWrapContent(true);
        c61 c61Var3 = this.c;
        c61Var3.setUseWrapContent(true);
        c61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        c61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        c61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        c61Var.setUseWrapContent(false);
        c61Var2.setUseWrapContent(false);
        c61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(c61Var.getMeasuredWidth(), c61Var2.getMeasuredWidth()), c61Var3.getMeasuredWidth());
        c61Var.getLayoutParams().width = hm.L(80.0f) + max;
        c61Var2.getLayoutParams().width = hm.L(80.0f) + max;
        c61Var3.getLayoutParams().width = hm.L(80.0f) + max;
        super.onMeasure(i, i2);
    }

    public void setUseAnEmojiVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }
}
