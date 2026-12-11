// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qa extends FrameLayout {
    public final kua a;
    public final ImageView b;

    public qa(Context context, ewb ewbVar) {
        super(context);
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        kuaVar.setTextSize(16);
        kuaVar.setGravity(jh6.a0 ? 5 : 3);
        int i = jwb.L6;
        hxb.W(kuaVar, i, ewbVar);
        kuaVar.setTag(Integer.valueOf(i));
        addView(kuaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        kuaVar.l(jh6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = jwb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.x(this, drawable, i2, ewbVar, mode);
        hxb.x(this, drawable2, jwb.k7, ewbVar, mode);
        imageView.setImageDrawable(new zo2(drawable, drawable2));
        hxb.h(jwb.h5, ewbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        kua kuaVar = this.a;
        int textHeight = ((i4 - i2) - kuaVar.getTextHeight()) / 2;
        boolean z2 = jh6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - kuaVar.getMeasuredWidth()) - am.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = am.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        kuaVar.layout(M, textHeight, kuaVar.getMeasuredWidth() + M, kuaVar.getMeasuredHeight() + textHeight);
        int M2 = !jh6.a0 ? am.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - am.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(zr8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, am.M(50.0f));
    }
}
