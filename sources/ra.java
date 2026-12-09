// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final qua a;
    public final ImageView b;

    public ra(Context context, iwb iwbVar) {
        super(context);
        qua quaVar = new qua(context);
        this.a = quaVar;
        quaVar.setTextSize(16);
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        int i = nwb.L6;
        lxb.W(quaVar, i, iwbVar);
        quaVar.setTag(Integer.valueOf(i));
        addView(quaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        quaVar.l(kh6.M0(2131753589, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = nwb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.x(this, drawable, i2, iwbVar, mode);
        lxb.x(this, drawable2, nwb.k7, iwbVar, mode);
        imageView.setImageDrawable(new zo2(drawable, drawable2));
        lxb.h(nwb.h5, iwbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        qua quaVar = this.a;
        int textHeight = ((i4 - i2) - quaVar.getTextHeight()) / 2;
        boolean z2 = kh6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - quaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        quaVar.layout(M, textHeight, quaVar.getMeasuredWidth() + M, quaVar.getMeasuredHeight() + textHeight);
        int M2 = !kh6.a0 ? bm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - bm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(js8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
