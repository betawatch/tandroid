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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dx5 extends FrameLayout implements evb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ gx5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx5(gx5 gx5Var, Context context) {
        super(context);
        this.f = gx5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(lvb.L(46, lvb.w0(null, lvb.R7, false), lvb.w0(null, lvb.Y7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, j0f.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        zt2.s(textView, 1, 16.0f);
        jwb.X(textView, lvb.G6, null);
        addView(textView, j0f.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        jwb.X(textView2, lvb.y6, null);
        addView(textView2, j0f.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(58.0f), TLObject.FLAG_30));
    }

    @Override // evb
    public final void updateColors() {
        int w0 = lvb.w0(null, lvb.R7, false);
        int w02 = lvb.w0(null, lvb.Y7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (w0 == this.d && w02 == this.e) {
                return;
            }
            this.d = w0;
            this.e = w02;
            imageView.setBackground(lvb.L(46, w0, w02));
            invalidate();
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
