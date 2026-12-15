// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d1d extends FrameLayout implements xxb {
    public final ayb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public d1d(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        setPadding(bm.M(36.0f), bm.M(8.0f), bm.M(36.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, j3f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j3f.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        zu2.r(textView, 1, 14.0f);
        TextView m = dt8.m(linearLayout, textView, j3f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, j3f.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.t6));
    }

    @Override // xxb
    public final void updateColors() {
        int i = eyb.A6;
        ayb aybVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(eyb.u0(i, aybVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(eyb.u0(i, aybVar));
        this.d.setTextColor(eyb.u0(eyb.t6, aybVar));
    }
}
