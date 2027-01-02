// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b7a extends LinearLayout {
    public final dka a;
    public final TextView b;
    public final TextView c;

    public b7a(Context context, ave aveVar) {
        super(context);
        setLayoutParams(new l89(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = pm.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        dka dkaVar = new dka(context);
        this.a = dkaVar;
        addView(dkaVar, f2i.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = eve.y8;
        fwe.X(textView, i2, aveVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        fwe.Y(textView2, fwe.g(i2, jq7.m1), aveVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
