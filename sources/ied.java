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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ied extends LinearLayout implements c6c {
    public final f6c a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public ied(Context context, f6c f6cVar) {
        super(context);
        setOrientation(0);
        this.a = f6cVar;
        setPadding(cm.M(20.0f), 0, cm.M(13.0f), 0);
        LinearLayout k = le9.k(context, 1);
        k.setPadding(0, cm.M(10.0f), 0, cm.M(10.0f));
        addView(k, zdf.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.q1("fonts/rmono.ttf"));
        TextView m = wz8.m(k, textView, zdf.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        k.addView(m, zdf.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, zdf.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.t6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // c6c
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.b.setTextColor(j6c.u0(i, f6cVar));
        int i2 = j6c.t6;
        this.c.setTextColor(j6c.u0(i2, f6cVar));
        this.d.setColorFilter(new PorterDuffColorFilter(j6c.u0(i2, f6cVar), PorterDuff.Mode.SRC_IN));
    }
}
