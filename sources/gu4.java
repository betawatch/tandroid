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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gu4 extends LinearLayout {
    public final d51 a;
    public final d51 b;
    public final d51 c;
    public final long d;

    public gu4(Context context, int i) {
        super(context);
        TLRPC.TL_emojiList a = qb0.a(i);
        setOrientation(1);
        de0 de0Var = new de0(context);
        de0Var.setImageDrawable(new j49(R.raw.utyan_gallery, gl.M(110.0f), gl.M(110.0f)));
        if (!gl.P1()) {
            addView(de0Var, que.r(ep7.u1, ep7.u1, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        nrb.X(textView, pqb.G6, null);
        textView.setGravity(1);
        textView.setText(sc6.M0(2131750436, null));
        textView.setTypeface(gl.o());
        addView(textView, que.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.c7, null);
        textView2.setGravity(1);
        textView2.setText(sc6.M0(pdc.h(i).p() ? 2131750431 : 2131750432, null));
        textView2.setMaxWidth(gl.M(260.0f));
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, que.t(-2, -2, 49, 0, 0, 0, 14));
        d51 d51Var = new d51(null, context, true);
        this.a = d51Var;
        d51Var.f();
        d51Var.i(sc6.M0(2131750435, null), false, true);
        addView(d51Var, que.r(-2, 44, 49));
        d51 d51Var2 = new d51(null, context, false);
        this.b = d51Var2;
        d51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new fn2(R.drawable.outline_attach_camera_24, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) sc6.M0(2131750433, null));
        d51Var2.i(spannableStringBuilder, false, true);
        addView(d51Var2, que.t(-2, 44, 49, 0, 8, 0, 0));
        d51 d51Var3 = new d51(null, context, false);
        this.c = d51Var3;
        d51Var3.f();
        d51Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d = 0L;
        } else {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new gm(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        }
        spannableStringBuilder2.append((CharSequence) sc6.M0(2131743444, null));
        d51Var3.i(spannableStringBuilder2, false, true);
        addView(d51Var3, que.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), TLObject.FLAG_30);
        d51 d51Var = this.a;
        d51Var.setUseWrapContent(true);
        d51 d51Var2 = this.b;
        d51Var2.setUseWrapContent(true);
        d51 d51Var3 = this.c;
        d51Var3.setUseWrapContent(true);
        d51Var.measure(makeMeasureSpec, makeMeasureSpec2);
        d51Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        d51Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        d51Var.setUseWrapContent(false);
        d51Var2.setUseWrapContent(false);
        d51Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(d51Var.getMeasuredWidth(), d51Var2.getMeasuredWidth()), d51Var3.getMeasuredWidth());
        d51Var.getLayoutParams().width = gl.M(80.0f) + max;
        d51Var2.getLayoutParams().width = gl.M(80.0f) + max;
        d51Var3.getLayoutParams().width = gl.M(80.0f) + max;
        super.onMeasure(i, i2);
    }

    public void setUseAnEmojiVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }
}
