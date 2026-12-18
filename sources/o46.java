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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o46 extends FrameLayout implements c6c {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ r46 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o46(r46 r46Var, Context context) {
        super(context);
        this.f = r46Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(j6c.I(46, j6c.v0(null, j6c.L7, false), j6c.v0(null, j6c.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, zdf.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        xv2.t(textView, 1, 16.0f);
        m7c.X(textView, j6c.A6, null);
        addView(textView, zdf.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.s6, null);
        addView(textView2, zdf.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(58.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        int v0 = j6c.v0(null, j6c.L7, false);
        int v02 = j6c.v0(null, j6c.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(j6c.I(46, v0, v02));
            invalidate();
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
