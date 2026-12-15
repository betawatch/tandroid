// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final yva a;
    public final ImageView b;

    public ra(Context context, cyb cybVar) {
        super(context);
        yva yvaVar = new yva(context);
        this.a = yvaVar;
        yvaVar.setTextSize(16);
        yvaVar.setGravity(ki6.a0 ? 5 : 3);
        int i = gyb.F6;
        izb.W(yvaVar, i, cybVar);
        yvaVar.setTag(Integer.valueOf(i));
        addView(yvaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        yvaVar.l(ki6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = gyb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.x(this, drawable, i2, cybVar, mode);
        izb.x(this, drawable2, gyb.e7, cybVar, mode);
        imageView.setImageDrawable(new lp2(drawable, drawable2));
        izb.h(gyb.b5, cybVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        yva yvaVar = this.a;
        int textHeight = ((i4 - i2) - yvaVar.getTextHeight()) / 2;
        boolean z2 = ki6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - yvaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        yvaVar.layout(M, textHeight, yvaVar.getMeasuredWidth() + M, yvaVar.getMeasuredHeight() + textHeight);
        int M2 = !ki6.a0 ? bm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - bm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(ft8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
