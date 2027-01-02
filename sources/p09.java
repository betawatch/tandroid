// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p09 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final /* synthetic */ f19 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p09(f19 f19Var, Context context) {
        super(context);
        this.c = f19Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(f19Var.y);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        addView(textView, f2i.d(-1, -1.0f, 51, 15.0f, 8.0f, 15.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 13.0f);
        textView2.setTypeface(pm.o());
        textView2.setGravity(17);
        textView2.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        textView2.setText(md6.M0(2131743227, null));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(620756991);
        gradientDrawable.setCornerRadius(pm.M(13.0f));
        textView2.setBackground(gradientDrawable);
        textView2.setOnClickListener(new cl8(this, (byte) 12));
        addView(textView2, f2i.d(-2, 26.0f, 21, 0.0f, 4.0f, 12.0f, 0.0f));
    }
}
