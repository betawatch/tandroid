// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ad extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final ImageView c;

    public ad(bd bdVar, Context context) {
        super(context);
        int i = nd6.a0 ? 5 : 3;
        int v0 = brb.v0(brb.E8, bdVar.d);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(v0);
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(i);
        int i2 = i | 48;
        addView(textView, dve.d(-1, -2.0f, i2, 16.0f, 7.0f, 44.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(brb.p1(0.5f, v0));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(i);
        addView(textView2, dve.d(-1, -2.0f, i2, 16.0f, 30.0f, 44.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_text_check);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        addView(imageView, dve.d(24, 24.0f, (nd6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
    }
}
