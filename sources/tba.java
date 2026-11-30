// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tba extends LinearLayout {
    public final ppa a;
    public final TextView b;
    public final TextView c;

    public tba(Context context, trb trbVar) {
        super(context);
        setLayoutParams(new gb9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = hl.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        ppa ppaVar = new ppa(context);
        this.a = ppaVar;
        addView(ppaVar, rwe.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = xrb.E8;
        vsb.X(textView, i2, trbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        vsb.Y(textView2, vsb.g(i2, lq7.m1), trbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
