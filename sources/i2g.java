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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class i2g extends LinearLayout implements tue {
    public final wue a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public i2g(Context context, wue wueVar) {
        super(context);
        setOrientation(0);
        this.a = wueVar;
        setPadding(pm.M(20.0f), 0, pm.M(13.0f), 0);
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(0, pm.M(10.0f), 0, pm.M(10.0f));
        addView(j, g2i.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.r1("fonts/rmono.ttf"));
        TextView l = dd8.l(j, textView, g2i.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, g2i.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, g2i.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.t6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // tue
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        this.b.setTextColor(ave.u0(i, wueVar));
        int i2 = ave.t6;
        this.c.setTextColor(ave.u0(i2, wueVar));
        this.d.setColorFilter(new PorterDuffColorFilter(ave.u0(i2, wueVar), PorterDuff.Mode.SRC_IN));
    }
}
