// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final vva a;
    public final ImageView b;

    public ra(Context context, yxb yxbVar) {
        super(context);
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        vvaVar.setTextSize(16);
        vvaVar.setGravity(hi6.a0 ? 5 : 3);
        int i = cyb.F6;
        ezb.W(vvaVar, i, yxbVar);
        vvaVar.setTag(Integer.valueOf(i));
        addView(vvaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        vvaVar.l(hi6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = cyb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.x(this, drawable, i2, yxbVar, mode);
        ezb.x(this, drawable2, cyb.e7, yxbVar, mode);
        imageView.setImageDrawable(new lp2(drawable, drawable2));
        ezb.h(cyb.b5, yxbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        vva vvaVar = this.a;
        int textHeight = ((i4 - i2) - vvaVar.getTextHeight()) / 2;
        boolean z2 = hi6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - vvaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        vvaVar.layout(M, textHeight, vvaVar.getMeasuredWidth() + M, vvaVar.getMeasuredHeight() + textHeight);
        int M2 = !hi6.a0 ? bm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - bm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(ct8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
