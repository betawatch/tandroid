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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nwc extends LinearLayout implements e8c {
    public final h8c a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public int r;

    public nwc(Context context, h8c h8cVar) {
        super(context);
        setOrientation(0);
        this.a = h8cVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, mgf.t(40, 40, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, cn.M(10.0f), 0, cn.M(10.0f));
        addView(linearLayout, mgf.q(0, -2, 1.0f, 23, 0, 0, 32, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 7, 0, 0, 0, 0), context);
        this.e = l;
        l.setTextSize(1, 13.0f);
        linearLayout.addView(l, mgf.s(-1, -2, 7, 0.0f, 4.33f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2, mgf.t(40, 40, 21, 12, 0, 12, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // e8c
    public final void updateColors() {
        int i = this.n ? l8c.k7 : this.h ? l8c.h6 : l8c.A6;
        h8c h8cVar = this.a;
        int u0 = l8c.u0(i, h8cVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        ImageView imageView2 = this.b;
        if (u0 != i2 || imageView2.getColorFilter() == null || imageView.getColorFilter() == null) {
            this.r = u0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(u0, mode));
            imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        }
        this.d.setTextColor(l8c.u0(this.n ? l8c.j7 : this.h ? l8c.h6 : l8c.A6, h8cVar));
        this.e.setTextColor(l8c.u0(this.n ? l8c.j7 : this.h ? l8c.h6 : l8c.s6, h8cVar));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
