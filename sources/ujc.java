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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ujc extends LinearLayout implements fwb {
    public final iwb a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public int r;

    public ujc(Context context, iwb iwbVar) {
        super(context);
        setOrientation(0);
        this.a = iwbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, k1f.t(40, 40, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(10.0f), 0, bm.M(10.0f));
        addView(linearLayout, k1f.q(0, -2, 1.0f, 23, 0, 0, 32, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 7, 0, 0, 0, 0), context);
        this.e = m;
        m.setTextSize(1, 13.0f);
        linearLayout.addView(m, k1f.s(-1, -2, 7, 0.0f, 4.33f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2, k1f.t(40, 40, 21, 12, 0, 12, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // fwb
    public final void updateColors() {
        int i = this.n ? nwb.q7 : this.h ? nwb.n6 : nwb.G6;
        iwb iwbVar = this.a;
        int w0 = nwb.w0(i, iwbVar);
        int i2 = this.r;
        ImageView imageView = this.f;
        ImageView imageView2 = this.b;
        if (w0 != i2 || imageView2.getColorFilter() == null || imageView.getColorFilter() == null) {
            this.r = w0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView2.setColorFilter(new PorterDuffColorFilter(w0, mode));
            imageView.setColorFilter(new PorterDuffColorFilter(w0, mode));
        }
        this.d.setTextColor(nwb.w0(this.n ? nwb.p7 : this.h ? nwb.n6 : nwb.G6, iwbVar));
        this.e.setTextColor(nwb.w0(this.n ? nwb.p7 : this.h ? nwb.n6 : nwb.y6, iwbVar));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
