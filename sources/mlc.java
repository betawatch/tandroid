// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mlc extends LinearLayout implements xxb {
    public final ayb a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public int r;

    public mlc(Context context, ayb aybVar) {
        super(context);
        setOrientation(0);
        this.a = aybVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, j3f.t(40, 40, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(10.0f), 0, bm.M(10.0f));
        addView(linearLayout, j3f.q(0, -2, 1.0f, 23, 0, 0, 32, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = dt8.m(linearLayout, textView, j3f.t(-1, -2, 7, 0, 0, 0, 0), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        linearLayout.addView(m, j3f.s(-1, -2, 7, 0.0f, 4.33f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2, j3f.t(40, 40, 21, 12, 0, 12, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xxb
    public final void updateColors() {
        int i = this.n ? eyb.k7 : this.h ? eyb.h6 : eyb.A6;
        ayb aybVar = this.a;
        int u0 = eyb.u0(i, aybVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        ImageView imageView2 = this.b;
        if (u0 != i2 || imageView2.getColorFilter() == null || imageView.getColorFilter() == null) {
            this.r = u0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(u0, mode));
            imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        }
        this.d.setTextColor(eyb.u0(this.n ? eyb.j7 : this.h ? eyb.h6 : eyb.A6, aybVar));
        this.e.setTextColor(eyb.u0(this.n ? eyb.j7 : this.h ? eyb.h6 : eyb.s6, aybVar));
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
