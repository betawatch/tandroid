// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final xxa a;
    public final ImageView b;

    public ra(Context context, k0c k0cVar) {
        super(context);
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.setTextSize(16);
        xxaVar.setGravity(wi6.a0 ? 5 : 3);
        int i = p0c.F6;
        r1c.W(xxaVar, i, k0cVar);
        xxaVar.setTag(Integer.valueOf(i));
        addView(xxaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        xxaVar.l(wi6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = p0c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.x(this, drawable, i2, k0cVar, mode);
        r1c.x(this, drawable2, p0c.e7, k0cVar, mode);
        imageView.setImageDrawable(new jp2(drawable, drawable2));
        r1c.h(p0c.b5, k0cVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        xxa xxaVar = this.a;
        int textHeight = ((i4 - i2) - xxaVar.getTextHeight()) / 2;
        boolean z2 = wi6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - xxaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        xxaVar.layout(M, textHeight, xxaVar.getMeasuredWidth() + M, xxaVar.getMeasuredHeight() + textHeight);
        int M2 = !wi6.a0 ? bm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - bm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(vu8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
