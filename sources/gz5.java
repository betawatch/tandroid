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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gz5 extends FrameLayout implements oxb {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ jz5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz5(jz5 jz5Var, Context context) {
        super(context);
        this.f = jz5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(vxb.I(46, vxb.v0(null, vxb.L7, false), vxb.v0(null, vxb.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, x2f.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        zu2.r(textView, 1, 16.0f);
        xyb.X(textView, vxb.A6, null);
        addView(textView, x2f.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        xyb.X(textView2, vxb.s6, null);
        addView(textView2, x2f.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), TLObject.FLAG_30));
    }

    @Override // oxb
    public final void updateColors() {
        int v0 = vxb.v0(null, vxb.L7, false);
        int v02 = vxb.v0(null, vxb.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(vxb.I(46, v0, v02));
            invalidate();
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
