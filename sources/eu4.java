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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eu4 extends LinearLayout {
    public final e61 a;
    public final e61 b;
    public final e61 c;
    public final long d;

    public eu4(Context context, int i) {
        super(context);
        vtb a = ld0.a(i);
        setOrientation(1);
        vf0 vf0Var = new vf0(context);
        vf0Var.setImageDrawable(new n39(R.raw.utyan_gallery, pm.M(110.0f), pm.M(110.0f)));
        if (!pm.S1()) {
            addView(vf0Var, f2i.r(jq7.u1, jq7.u1, 49));
        }
        TextView k = s98.k(context, 1, 20.0f);
        fwe.X(k, eve.A6, null);
        k.setGravity(1);
        k.setText(md6.M0(2131750363, null));
        k.setTypeface(pm.o());
        addView(k, f2i.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, eve.W6, null);
        textView.setGravity(1);
        textView.setText(md6.M0(yhf.h(i).p() ? 2131750358 : 2131750359, null));
        textView.setMaxWidth(pm.M(260.0f));
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView, f2i.t(-2, -2, 49, 0, 0, 0, 14));
        e61 e61Var = new e61(null, context, true);
        this.a = e61Var;
        e61Var.f();
        e61Var.i(md6.M0(2131750362, null), false, true);
        addView(e61Var, f2i.r(-2, 44, 49));
        e61 e61Var2 = new e61(null, context, false);
        this.b = e61Var2;
        e61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new jm2(R.drawable.outline_attach_camera_24, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) md6.M0(2131750360, null));
        e61Var2.i(spannableStringBuilder, false, true);
        addView(e61Var2, f2i.t(-2, 44, 49, 0, 8, 0, 0));
        e61 e61Var3 = new e61(null, context, false);
        this.c = e61Var3;
        e61Var3.f();
        e61Var3.setVisibility(8);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
        ArrayList<Long> arrayList = a.document_id;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d = 0L;
        } else {
            long longValue = a.document_id.get(0).longValue();
            this.d = longValue;
            spannableStringBuilder2.setSpan(new pn(longValue, (Paint.FontMetricsInt) null), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) "  ");
        }
        spannableStringBuilder2.append((CharSequence) md6.M0(2131743148, null));
        e61Var3.i(spannableStringBuilder2, false, true);
        addView(e61Var3, f2i.t(-2, 44, 49, 0, 1, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.M(44.0f), TLObject.FLAG_30);
        e61 e61Var = this.a;
        e61Var.setUseWrapContent(true);
        e61 e61Var2 = this.b;
        e61Var2.setUseWrapContent(true);
        e61 e61Var3 = this.c;
        e61Var3.setUseWrapContent(true);
        e61Var.measure(makeMeasureSpec, makeMeasureSpec2);
        e61Var2.measure(makeMeasureSpec, makeMeasureSpec2);
        e61Var3.measure(makeMeasureSpec, makeMeasureSpec2);
        e61Var.setUseWrapContent(false);
        e61Var2.setUseWrapContent(false);
        e61Var3.setUseWrapContent(false);
        int max = Math.max(Math.max(e61Var.getMeasuredWidth(), e61Var2.getMeasuredWidth()), e61Var3.getMeasuredWidth());
        e61Var.getLayoutParams().width = pm.M(80.0f) + max;
        e61Var2.getLayoutParams().width = pm.M(80.0f) + max;
        e61Var3.getLayoutParams().width = pm.M(80.0f) + max;
        super.onMeasure(i, i2);
    }

    public void setUseAnEmojiVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
    }
}
