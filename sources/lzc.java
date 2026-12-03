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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class lzc extends LinearLayout implements otb {
    public final rtb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public lzc(Context context, rtb rtbVar) {
        super(context);
        setOrientation(0);
        this.a = rtbVar;
        setPadding(ol.M(20.0f), 0, ol.M(13.0f), 0);
        LinearLayout j = cn9.j(context, 1);
        j.setPadding(0, ol.M(10.0f), 0, ol.M(10.0f));
        addView(j, sye.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ol.o1("fonts/rmono.ttf"));
        TextView m = np8.m(j, textView, sye.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, sye.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, sye.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.z6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // otb
    public final void updateColors() {
        int i = wtb.G6;
        rtb rtbVar = this.a;
        this.b.setTextColor(wtb.v0(i, rtbVar));
        int i2 = wtb.z6;
        this.c.setTextColor(wtb.v0(i2, rtbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(wtb.v0(i2, rtbVar), PorterDuff.Mode.SRC_IN));
    }
}
