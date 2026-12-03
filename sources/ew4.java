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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ew4 extends LinearLayout {
    public final b61 a;
    public final b61 b;
    public final b61 c;
    public final long d;

    public ew4(Context context, int i) {
        super(context);
        TLRPC.TL_emojiList a = oc0.a(i);
        setOrientation(1);
        bf0 bf0Var = new bf0(context);
        bf0Var.setImageDrawable(new l79(R.raw.utyan_gallery, pl.M(110.0f), pl.M(110.0f)));
        if (!pl.Q1()) {
            addView(bf0Var, sye.r(es7.u1, es7.u1, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        uub.X(textView, wtb.G6, null);
        textView.setGravity(1);
        textView.setText(qf6.M0(2131750436, null));
        textView.setTypeface(pl.o());
        addView(textView, sye.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.c7, null);
        textView2.setGravity(1);
        textView2.setText(qf6.M0(ygc.h(i).p() ? 2131750431 : 2131750432, null));
        textView2.setMaxWidth(pl.M(260.0f));
        textView2.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView2, sye.t(-2, -2, 49, 0, 0, 0, 14));
        b61 b61Var = new b61(null, context, true);
        this.a = b61Var;
        b61Var.f();
        b61Var.i(qf6.M0(2131750435, null), false, true);
        addView(b61Var, sye.r(-2, 44, 49));
        b61 b61Var2 = new b61(null, context, false);
        this.b = b61Var2;
        b61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new no2(R.drawable.outline_attach_camera_24, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qf6.M0(2131750433, null));
        b61Var2.i(spannableStringBuilder, false, true);
        addView(b61Var2, sye.t(-2, 44, 49, 0, 8, 0, 0));
        b61 b61Var3 = new b61(null, context, false);
        this.c = b61Var3;
        b61Var3.f();
        b61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d = 0L;
        } else {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new pm(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        }
        spannableStringBuilder2.append((CharSequence) qf6.M0(2131743436, null));
        b61Var3.i(spannableStringBuilder2, false, true);
        addView(b61Var3, sye.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pl.M(44.0f), TLObject.FLAG_30);
        b61 b61Var = this.a;
        b61Var.setUseWrapContent(true);
        b61 b61Var2 = this.b;
        b61Var2.setUseWrapContent(true);
        b61 b61Var3 = this.c;
        b61Var3.setUseWrapContent(true);
        b61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        b61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        b61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        b61Var.setUseWrapContent(false);
        b61Var2.setUseWrapContent(false);
        b61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(b61Var.getMeasuredWidth(), b61Var2.getMeasuredWidth()), b61Var3.getMeasuredWidth());
        b61Var.getLayoutParams().width = pl.M(80.0f) + max;
        b61Var2.getLayoutParams().width = pl.M(80.0f) + max;
        b61Var3.getLayoutParams().width = pl.M(80.0f) + max;
        super.onMeasure(i, i2);
    }

    public void setUseAnEmojiVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }
}
