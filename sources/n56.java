// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n56 extends FrameLayout implements ypd {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ q56 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n56(q56 q56Var, Context context) {
        super(context);
        this.f = q56Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(fqd.J(46, fqd.v0(null, fqd.L7, false), fqd.v0(null, fqd.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, hyg.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        rw2.t(textView, 1, 16.0f);
        hrd.X(textView, fqd.A6, null);
        addView(textView, hyg.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        hrd.X(textView2, fqd.s6, null);
        addView(textView2, hyg.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        int v0 = fqd.v0(null, fqd.L7, false);
        int v02 = fqd.v0(null, fqd.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(fqd.J(46, v0, v02));
            invalidate();
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
