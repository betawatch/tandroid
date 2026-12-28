// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cc extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final TextView c;

    public cc(wie wieVar, Context context, boolean z) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = aje.A6;
        cke.s(imageView, i, wieVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, nqh.d(24, 24.0f, 51, 20.0f, 11.46f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.d(-1, -2.0f, 23, 64.0f, z ? 2.0f : 9.8f, 24.0f, z ? 4.0f : 9.8f));
        TextView textView = new TextView(context);
        this.b = textView;
        cke.X(textView, i, wieVar);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 14.0f);
        TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 55, 0, 0, 0, 1), context);
        this.c = l;
        cke.X(l, aje.t6, wieVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, nqh.t(-1, -2, 55, 0, 0, 0, 0));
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
