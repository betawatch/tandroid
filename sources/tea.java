// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tea extends LinearLayout {
    public final ysa a;
    public final TextView b;
    public final TextView c;

    public tea(Context context, hvb hvbVar) {
        super(context);
        setLayoutParams(new ge9(-1, -2));
        setOrientation(0);
        setGravity(16);
        int M = pl.M(14.0f);
        int i = M / 2;
        setPadding(M, i, M, i);
        ysa ysaVar = new ysa(context);
        this.a = ysaVar;
        addView(ysaVar, j0f.c(40.0f, 40));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.m(1.0f, 0, -1, 12, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        int i2 = lvb.E8;
        jwb.X(textView, i2, hvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setTag(textView);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        jwb.Y(textView2, jwb.g(i2, rt7.m1), hvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTag(textView2);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView2);
    }
}
