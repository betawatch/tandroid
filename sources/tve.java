// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tve extends FrameLayout implements ypd {
    public final bqd a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public tve(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        setPadding(an.M(36.0f), an.M(8.0f), an.M(36.0f), an.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, hyg.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        rw2.t(textView, 1, 14.0f);
        TextView l = dd9.l(linearLayout, textView, hyg.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = l;
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, hyg.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.t6));
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(fqd.u0(i, bqdVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(fqd.u0(i, bqdVar));
        this.d.setTextColor(fqd.u0(fqd.t6, bqdVar));
    }
}
