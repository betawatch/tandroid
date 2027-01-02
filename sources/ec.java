// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ec extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final TextView c;

    public ec(ave aveVar, Context context, boolean z) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = eve.A6;
        fwe.s(imageView, i, aveVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, f2i.d(24, 24.0f, 51, 20.0f, 11.46f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.d(-1, -2.0f, 23, 64.0f, z ? 2.0f : 9.8f, 24.0f, z ? 4.0f : 9.8f));
        TextView textView = new TextView(context);
        this.b = textView;
        fwe.X(textView, i, aveVar);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 14.0f);
        TextView i2 = dja.i(linearLayout, textView, f2i.t(-1, -2, 55, 0, 0, 0, 1), context);
        this.c = i2;
        fwe.X(i2, eve.t6, aveVar);
        i2.setTextSize(1, 14.0f);
        linearLayout.addView(i2, f2i.t(-1, -2, 55, 0, 0, 0, 0));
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
