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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nw5 extends FrameLayout implements tue {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ qw5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw5(qw5 qw5Var, Context context) {
        super(context);
        this.f = qw5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(ave.J(46, ave.v0(null, ave.L7, false), ave.v0(null, ave.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, g2i.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        os2.t(textView, 1, 16.0f);
        bwe.X(textView, ave.A6, null);
        addView(textView, g2i.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, ave.s6, null);
        addView(textView2, g2i.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        int v0 = ave.v0(null, ave.L7, false);
        int v02 = ave.v0(null, ave.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(ave.J(46, v0, v02));
            invalidate();
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
