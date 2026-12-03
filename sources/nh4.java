// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nh4 extends FrameLayout {
    public final TextView a;
    public final ImageView b;
    public boolean c;

    public nh4(Context context) {
        super(context);
        int i;
        int i2;
        TextView textView = new TextView(context);
        this.a = textView;
        uub.X(textView, wtb.q6, null);
        wt2.r(16.0f, 1, 2131751670, textView, null);
        textView.setGravity(of6.a0 ? 5 : 3);
        if (of6.a0) {
            i2 = 16;
            i = 0;
        } else {
            i = 16;
            i2 = 0;
        }
        textView.setPadding(i2, 0, i, 0);
        boolean z = of6.a0;
        addView(textView, sye.d(-1, -2.0f, 23, z ? 0.0f : 64.0f, 0.0f, z ? 64.0f : 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
        int i3 = wtb.Fi;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.x(this, drawable, i3, null, mode);
        uub.x(this, drawable2, wtb.k7, null, mode);
        imageView.setImageDrawable(new po2(drawable, drawable2));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        boolean z2 = of6.a0;
        addView(imageView, sye.d(32, 32.0f, (z2 ? 5 : 3) | 16, z2 ? 0.0f : 16.0f, 0.0f, z2 ? 16.0f : 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            TextView textView = this.a;
            canvas.drawRect(textView.getLeft(), getMeasuredHeight() - 1, textView.getRight(), getMeasuredHeight(), wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(45.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        this.a.setAlpha(z ? 1.0f : 0.5f);
        this.b.setAlpha(z ? 1.0f : 0.5f);
    }
}
