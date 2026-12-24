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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class foc extends LinearLayout implements h0c {
    public final k0c a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public int r;

    public foc(Context context, k0c k0cVar) {
        super(context);
        setOrientation(0);
        this.a = k0cVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, o6f.t(40, 40, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(10.0f), 0, bm.M(10.0f));
        addView(linearLayout, o6f.q(0, -2, 1.0f, 23, 0, 0, 32, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        TextView j = nu9.j(linearLayout, textView, o6f.t(-1, -2, 7, 0, 0, 0, 0), context);
        this.e = j;
        j.setTextSize(1, 13.0f);
        linearLayout.addView(j, o6f.s(-1, -2, 7, 0.0f, 4.33f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2, o6f.t(40, 40, 21, 12, 0, 12, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // h0c
    public final void updateColors() {
        int i = this.n ? p0c.k7 : this.h ? p0c.h6 : p0c.A6;
        k0c k0cVar = this.a;
        int u0 = p0c.u0(i, k0cVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        ImageView imageView2 = this.b;
        if (u0 != i2 || imageView2.getColorFilter() == null || imageView.getColorFilter() == null) {
            this.r = u0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(u0, mode));
            imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        }
        this.d.setTextColor(p0c.u0(this.n ? p0c.j7 : this.h ? p0c.h6 : p0c.A6, k0cVar));
        this.e.setTextColor(p0c.u0(this.n ? p0c.j7 : this.h ? p0c.h6 : p0c.s6, k0cVar));
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
