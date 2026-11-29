// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class taa extends LinearLayout {
    public final qoa a;
    public final TextView b;
    public final TextView c;

    public taa(Context context, wqb wqbVar) {
        super(context);
        setLayoutParams(new ja9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int L = hm.L(14.0f);
        int i = L / 2;
        setPadding(L, i, L, i);
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        addView(qoaVar, dve.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = brb.E8;
        asb.X(textView, i2, wqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        asb.Y(textView2, asb.g(i2, op7.m1), wqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
