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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class mzc extends LinearLayout implements ptb {
    public final stb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public mzc(Context context, stb stbVar) {
        super(context);
        setOrientation(0);
        this.a = stbVar;
        setPadding(ol.M(20.0f), 0, ol.M(13.0f), 0);
        LinearLayout j = dn9.j(context, 1);
        j.setPadding(0, ol.M(10.0f), 0, ol.M(10.0f));
        addView(j, tye.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ol.o1("fonts/rmono.ttf"));
        TextView m = op8.m(j, textView, tye.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, tye.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, tye.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.z6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // ptb
    public final void updateColors() {
        int i = xtb.G6;
        stb stbVar = this.a;
        this.b.setTextColor(xtb.v0(i, stbVar));
        int i2 = xtb.z6;
        this.c.setTextColor(xtb.v0(i2, stbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(xtb.v0(i2, stbVar), PorterDuff.Mode.SRC_IN));
    }
}
