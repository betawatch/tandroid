// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lda extends LinearLayout {
    public final lra a;
    public final TextView b;
    public final TextView c;

    public lda(Context context, rtb rtbVar) {
        super(context);
        setLayoutParams(new ad9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = ol.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        lra lraVar = new lra(context);
        this.a = lraVar;
        addView(lraVar, sye.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = wtb.E8;
        uub.X(textView, i2, rtbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        uub.Y(textView2, uub.g(i2, ds7.m1), rtbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
