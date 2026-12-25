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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u56 extends FrameLayout implements w6c {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ x56 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u56(x56 x56Var, Context context) {
        super(context);
        this.f = x56Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(d7c.J(46, d7c.v0(null, d7c.L7, false), d7c.v0(null, d7c.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, eff.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        yw2.t(textView, 1, 16.0f);
        f8c.X(textView, d7c.A6, null);
        addView(textView, eff.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, d7c.s6, null);
        addView(textView2, eff.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        int v0 = d7c.v0(null, d7c.L7, false);
        int v02 = d7c.v0(null, d7c.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(d7c.J(46, v0, v02));
            invalidate();
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
