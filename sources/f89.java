// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f89 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final /* synthetic */ w89 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f89(w89 w89Var, Context context) {
        super(context);
        this.c = w89Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(w89Var.y);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        addView(textView, l3f.d(-1, -1.0f, 51, 15.0f, 8.0f, 15.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 13.0f);
        textView2.setTypeface(bm.o());
        textView2.setGravity(17);
        textView2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView2.setText(ki6.M0(2131743434, null));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(620756991);
        gradientDrawable.setCornerRadius(bm.M(13.0f));
        textView2.setBackground(gradientDrawable);
        textView2.setOnClickListener(new su8(this, (byte) 9));
        addView(textView2, l3f.d(-2, 26.0f, 21, 0.0f, 4.0f, 12.0f, 0.0f));
    }
}
