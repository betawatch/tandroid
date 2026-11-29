// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oa extends FrameLayout {
    public final yoa a;
    public final ImageView b;

    public oa(Context context, wqb wqbVar) {
        super(context);
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        yoaVar.setTextSize(16);
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        int i = brb.L6;
        asb.W(yoaVar, i, wqbVar);
        yoaVar.setTag(Integer.valueOf(i));
        addView(yoaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        yoaVar.l(nd6.M0(2131753564, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = brb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.x(this, drawable, i2, wqbVar, mode);
        asb.x(this, drawable2, brb.k7, wqbVar, mode);
        imageView.setImageDrawable(new go2(drawable, drawable2));
        asb.h(brb.h5, wqbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int L;
        int i5 = i3 - i;
        yoa yoaVar = this.a;
        int textHeight = ((i4 - i2) - yoaVar.getTextHeight()) / 2;
        boolean z2 = nd6.a0;
        ImageView imageView = this.b;
        if (z2) {
            L = (getMeasuredWidth() - yoaVar.getMeasuredWidth()) - hm.L(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            L = hm.L(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        yoaVar.layout(L, textHeight, yoaVar.getMeasuredWidth() + L, yoaVar.getMeasuredHeight() + textHeight);
        int L2 = !nd6.a0 ? hm.L(24.0f) : (i5 - imageView.getMeasuredWidth()) - hm.L(24.0f);
        imageView.layout(L2, 0, imageView.getMeasuredWidth() + L2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(um8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, hm.L(50.0f));
    }
}
