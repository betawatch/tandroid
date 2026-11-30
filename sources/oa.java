// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oa extends FrameLayout {
    public final xpa a;
    public final ImageView b;

    public oa(Context context, trb trbVar) {
        super(context);
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setTextSize(16);
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        int i = xrb.L6;
        vsb.W(xpaVar, i, trbVar);
        xpaVar.setTag(Integer.valueOf(i));
        addView(xpaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        xpaVar.l(xd6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = xrb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.x(this, drawable, i2, trbVar, mode);
        vsb.x(this, drawable2, xrb.k7, trbVar, mode);
        imageView.setImageDrawable(new jn2(drawable, drawable2));
        vsb.h(xrb.h5, trbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        xpa xpaVar = this.a;
        int textHeight = ((i4 - i2) - xpaVar.getTextHeight()) / 2;
        boolean z2 = xd6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - xpaVar.getMeasuredWidth()) - hl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = hl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        xpaVar.layout(M, textHeight, xpaVar.getMeasuredWidth() + M, xpaVar.getMeasuredHeight() + textHeight);
        int M2 = !xd6.a0 ? hl.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - hl.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(tn8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, hl.M(50.0f));
    }
}
