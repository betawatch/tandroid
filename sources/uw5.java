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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uw5 extends FrameLayout implements ptb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ xw5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw5(xw5 xw5Var, Context context) {
        super(context);
        this.f = xw5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(xtb.L(46, xtb.w0(null, xtb.R7, false), xtb.w0(null, xtb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, tye.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        wt2.t(textView, 1, 16.0f);
        vub.X(textView, xtb.G6, null);
        addView(textView, tye.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        vub.X(textView2, xtb.y6, null);
        addView(textView2, tye.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(58.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        int w0 = xtb.w0(null, xtb.R7, false);
        int w02 = xtb.w0(null, xtb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (w0 == this.d && w02 == this.e) {
                return;
            }
            this.d = w0;
            this.e = w02;
            imageView.setBackground(xtb.L(46, w0, w02));
            invalidate();
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
