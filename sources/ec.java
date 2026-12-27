// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ec extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final TextView c;

    public ec(bqd bqdVar, Context context, boolean z) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = fqd.A6;
        hrd.s(imageView, i, bqdVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, hyg.d(24, 24.0f, 51, 20.0f, 11.46f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.d(-1, -2.0f, 23, 64.0f, z ? 2.0f : 9.8f, 24.0f, z ? 4.0f : 9.8f));
        TextView textView = new TextView(context);
        this.b = textView;
        hrd.X(textView, i, bqdVar);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 14.0f);
        TextView l = dd9.l(linearLayout, textView, hyg.t(-1, -2, 55, 0, 0, 0, 1), context);
        this.c = l;
        hrd.X(l, fqd.t6, bqdVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, hyg.t(-1, -2, 55, 0, 0, 0, 0));
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.a.setImageResource(i);
        this.b.setText(charSequence);
        this.c.setText(charSequence2);
    }

    public void setText(CharSequence charSequence) {
        this.c.setText(charSequence);
    }
}
