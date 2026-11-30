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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bv5 extends FrameLayout implements qrb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ ev5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv5(ev5 ev5Var, Context context) {
        super(context);
        this.f = ev5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(xrb.L(46, xrb.w0(null, xrb.R7, false), xrb.w0(null, xrb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, rwe.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ls2.s(textView, 1, 16.0f);
        vsb.X(textView, xrb.G6, null);
        addView(textView, rwe.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, xrb.y6, null);
        addView(textView2, rwe.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(58.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        int w0 = xrb.w0(null, xrb.R7, false);
        int w02 = xrb.w0(null, xrb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (w0 == this.d && w02 == this.e) {
                return;
            }
            this.d = w0;
            this.e = w02;
            imageView.setBackground(xrb.L(46, w0, w02));
            invalidate();
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
