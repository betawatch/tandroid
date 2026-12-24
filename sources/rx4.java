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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rx4 extends LinearLayout {
    public final l61 a;
    public final l61 b;
    public final l61 c;
    public final long d;

    public rx4(Context context, int i) {
        super(context);
        TLRPC.TL_emojiList a = zc0.a(i);
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new cd9(R.raw.utyan_gallery, bm.M(110.0f), bm.M(110.0f)));
        if (!bm.S1()) {
            addView(mf0Var, n6f.r(xw7.u1, xw7.u1, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        r1c.X(textView, p0c.A6, null);
        textView.setGravity(1);
        textView.setText(wi6.M0(2131750397, null));
        textView.setTypeface(bm.o());
        addView(textView, n6f.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, p0c.W6, null);
        textView2.setGravity(1);
        textView2.setText(wi6.M0(znc.h(i).p() ? 2131750392 : 2131750393, null));
        textView2.setMaxWidth(bm.M(260.0f));
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, n6f.t(-2, -2, 49, 0, 0, 0, 14));
        l61 l61Var = new l61(null, context, true);
        this.a = l61Var;
        l61Var.f();
        l61Var.i(wi6.M0(2131750396, null), false, true);
        addView(l61Var, n6f.r(-2, 44, 49));
        l61 l61Var2 = new l61(null, context, false);
        this.b = l61Var2;
        l61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new gp2(R.drawable.outline_attach_camera_24, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) wi6.M0(2131750394, null));
        l61Var2.i(spannableStringBuilder, false, true);
        addView(l61Var2, n6f.t(-2, 44, 49, 0, 8, 0, 0));
        l61 l61Var3 = new l61(null, context, false);
        this.c = l61Var3;
        l61Var3.f();
        l61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d = 0L;
        } else {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new bn(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        }
        spannableStringBuilder2.append((CharSequence) wi6.M0(2131743274, null));
        l61Var3.i(spannableStringBuilder2, false, true);
        addView(l61Var3, n6f.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), TLObject.FLAG_30);
        l61 l61Var = this.a;
        l61Var.setUseWrapContent(true);
        l61 l61Var2 = this.b;
        l61Var2.setUseWrapContent(true);
        l61 l61Var3 = this.c;
        l61Var3.setUseWrapContent(true);
        l61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        l61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        l61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        l61Var.setUseWrapContent(false);
        l61Var2.setUseWrapContent(false);
        l61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(l61Var.getMeasuredWidth(), l61Var2.getMeasuredWidth()), l61Var3.getMeasuredWidth());
        l61Var.getLayoutParams().width = bm.M(80.0f) + max;
        l61Var2.getLayoutParams().width = bm.M(80.0f) + max;
        l61Var3.getLayoutParams().width = bm.M(80.0f) + max;
        super.onMeasure(i, i2);
    }

    public void setUseAnEmojiVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }
}
