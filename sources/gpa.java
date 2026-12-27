// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gpa extends LinearLayout {
    public final z3b a;
    public final TextView b;
    public final TextView c;

    public gpa(Context context, bqd bqdVar) {
        super(context);
        setLayoutParams(new co9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = an.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        z3b z3bVar = new z3b(context);
        this.a = z3bVar;
        addView(z3bVar, hyg.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = fqd.y8;
        hrd.X(textView, i2, bqdVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        hrd.Y(textView2, hrd.g(i2, q28.m1), bqdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
