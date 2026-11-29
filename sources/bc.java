// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bc extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final TextView c;

    public bc(wqb wqbVar, Context context, boolean z) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = brb.G6;
        asb.s(imageView, i, wqbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, dve.d(24, 24.0f, 51, 20.0f, 11.46f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.d(-1, -2.0f, 23, 64.0f, z ? 2.0f : 9.8f, 24.0f, z ? 4.0f : 9.8f));
        TextView textView = new TextView(context);
        this.b = textView;
        asb.X(textView, i, wqbVar);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 14.0f);
        TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 55, 0, 0, 0, 1), context);
        this.c = m;
        asb.X(m, brb.z6, wqbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, dve.t(-1, -2, 55, 0, 0, 0, 0));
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
