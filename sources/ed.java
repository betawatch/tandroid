// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ed extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final ImageView c;

    public ed(fd fdVar, Context context) {
        super(context);
        setMinimumHeight(an.M(55.0f));
        int i = qo6.a0 ? 5 : 3;
        int u0 = ord.u0(ord.y8, fdVar.d);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(u0);
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(i);
        int i2 = i | 48;
        addView(textView, tzg.d(-1, -2.0f, i2, 16.0f, 7.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(ord.q1(0.5f, u0));
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(i);
        addView(textView2, tzg.d(-1, -2.0f, i2, 16.0f, 30.0f, 16.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_check);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        addView(imageView, tzg.d(24, 24.0f, (qo6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public static void b(TextView textView, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        boolean z = qo6.a0;
        if ((z ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin) == i) {
            return;
        }
        if (z) {
            marginLayoutParams.leftMargin = i;
        } else {
            marginLayoutParams.rightMargin = i;
        }
        textView.requestLayout();
    }

    public final void a(bic bicVar, boolean z) {
        String str = bicVar.name;
        TextView textView = this.a;
        textView.setText(str);
        String str2 = !TextUtils.isEmpty(bicVar.description) ? bicVar.description : bicVar.id;
        TextView textView2 = this.b;
        textView2.setText(str2);
        this.c.setVisibility(z ? 0 : 4);
        b(textView, an.M(z ? 44.0f : 16.0f));
        b(textView2, an.M(z ? 44.0f : 16.0f));
    }
}
