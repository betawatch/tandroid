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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p56 extends FrameLayout implements hrd {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ s56 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p56(s56 s56Var, Context context) {
        super(context);
        this.f = s56Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(ord.J(46, ord.v0(null, ord.L7, false), ord.v0(null, ord.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, tzg.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        sw2.t(textView, 1, 16.0f);
        qsd.X(textView, ord.A6, null);
        addView(textView, tzg.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, ord.s6, null);
        addView(textView2, tzg.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        int v0 = ord.v0(null, ord.L7, false);
        int v02 = ord.v0(null, ord.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(ord.J(46, v0, v02));
            invalidate();
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
