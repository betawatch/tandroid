// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final sva a;
    public final ImageView b;

    public ra(Context context, rxb rxbVar) {
        super(context);
        sva svaVar = new sva(context);
        this.a = svaVar;
        svaVar.setTextSize(16);
        svaVar.setGravity(fi6.a0 ? 5 : 3);
        int i = vxb.F6;
        xyb.W(svaVar, i, rxbVar);
        svaVar.setTag(Integer.valueOf(i));
        addView(svaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        svaVar.l(fi6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = vxb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.x(this, drawable, i2, rxbVar, mode);
        xyb.x(this, drawable2, vxb.e7, rxbVar, mode);
        imageView.setImageDrawable(new lp2(drawable, drawable2));
        xyb.h(vxb.b5, rxbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        sva svaVar = this.a;
        int textHeight = ((i4 - i2) - svaVar.getTextHeight()) / 2;
        boolean z2 = fi6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - svaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        svaVar.layout(M, textHeight, svaVar.getMeasuredWidth() + M, svaVar.getMeasuredHeight() + textHeight);
        int M2 = !fi6.a0 ? bm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - bm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(zs8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
