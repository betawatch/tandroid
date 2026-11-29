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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tu5 extends FrameLayout implements tqb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ wu5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu5(wu5 wu5Var, Context context) {
        super(context);
        this.f = wu5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(brb.L(46, brb.w0(null, brb.R7, false), brb.w0(null, brb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, dve.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ht2.t(textView, 1, 16.0f);
        asb.X(textView, brb.G6, null);
        addView(textView, dve.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.y6, null);
        addView(textView2, dve.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(58.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        int w0 = brb.w0(null, brb.R7, false);
        int w02 = brb.w0(null, brb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (w0 == this.d && w02 == this.e) {
                return;
            }
            this.d = w0;
            this.e = w02;
            imageView.setBackground(brb.L(46, w0, w02));
            invalidate();
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
