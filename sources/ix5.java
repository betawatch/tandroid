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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ix5 extends FrameLayout implements kvb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ lx5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix5(lx5 lx5Var, Context context) {
        super(context);
        this.f = lx5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(svb.L(46, svb.x0(null, svb.R7, false), svb.x0(null, svb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, n0f.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        gu2.s(textView, 1, 16.0f);
        qwb.X(textView, svb.G6, null);
        addView(textView, n0f.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.y6, null);
        addView(textView2, n0f.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(58.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        int x0 = svb.x0(null, svb.R7, false);
        int x02 = svb.x0(null, svb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (x0 == this.d && x02 == this.e) {
                return;
            }
            this.d = x0;
            this.e = x02;
            imageView.setBackground(svb.L(46, x0, x02));
            invalidate();
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
