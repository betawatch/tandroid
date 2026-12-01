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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class qyc extends LinearLayout implements vsb {
    public final ysb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public qyc(Context context, ysb ysbVar) {
        super(context);
        setOrientation(0);
        this.a = ysbVar;
        setPadding(gl.M(20.0f), 0, gl.M(13.0f), 0);
        LinearLayout i = mm9.i(context, 1);
        i.setPadding(0, gl.M(10.0f), 0, gl.M(10.0f));
        addView(i, uxe.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o1("fonts/rmono.ttf"));
        TextView m = yo8.m(i, textView, uxe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        i.addView(m, uxe.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, uxe.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.z6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // vsb
    public final void updateColors() {
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.b.setTextColor(ctb.v0(i, ysbVar));
        int i2 = ctb.z6;
        this.c.setTextColor(ctb.v0(i2, ysbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(ctb.v0(i2, ysbVar), PorterDuff.Mode.SRC_IN));
    }
}
