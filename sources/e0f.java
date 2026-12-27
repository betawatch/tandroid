// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class e0f extends LinearLayout implements hrd {
    public final krd a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public e0f(Context context, krd krdVar) {
        super(context);
        setOrientation(0);
        this.a = krdVar;
        setPadding(an.M(20.0f), 0, an.M(13.0f), 0);
        LinearLayout j = de9.j(context, 1);
        j.setPadding(0, an.M(10.0f), 0, an.M(10.0f));
        addView(j, tzg.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.r1("fonts/rmono.ttf"));
        TextView l = de9.l(j, textView, tzg.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, tzg.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, tzg.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.t6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // hrd
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        this.b.setTextColor(ord.u0(i, krdVar));
        int i2 = ord.t6;
        this.c.setTextColor(ord.u0(i2, krdVar));
        this.d.setColorFilter(new PorterDuffColorFilter(ord.u0(i2, krdVar), PorterDuff.Mode.SRC_IN));
    }
}
