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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qye extends LinearLayout implements ypd {
    public final bqd a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public qye(Context context, bqd bqdVar) {
        super(context);
        setOrientation(0);
        this.a = bqdVar;
        setPadding(an.M(20.0f), 0, an.M(13.0f), 0);
        LinearLayout j = dd9.j(context, 1);
        j.setPadding(0, an.M(10.0f), 0, an.M(10.0f));
        addView(j, hyg.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.r1("fonts/rmono.ttf"));
        TextView l = dd9.l(j, textView, hyg.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, hyg.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, hyg.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.t6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.b.setTextColor(fqd.u0(i, bqdVar));
        int i2 = fqd.t6;
        this.c.setTextColor(fqd.u0(i2, bqdVar));
        this.d.setColorFilter(new PorterDuffColorFilter(fqd.u0(i2, bqdVar), PorterDuff.Mode.SRC_IN));
    }
}
