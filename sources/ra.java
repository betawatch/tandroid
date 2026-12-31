// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final kpa a;
    public final ImageView b;

    public ra(Context context, wue wueVar) {
        super(context);
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        kpaVar.setTextSize(16);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        int i = ave.F6;
        bwe.W(kpaVar, i, wueVar);
        kpaVar.setTag(Integer.valueOf(i));
        addView(kpaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        kpaVar.l(rf6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = ave.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.x(this, drawable, i2, wueVar, mode);
        bwe.x(this, drawable2, ave.e7, wueVar, mode);
        imageView.setImageDrawable(new in2(drawable, drawable2));
        bwe.h(ave.b5, wueVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        kpa kpaVar = this.a;
        int textHeight = ((i4 - i2) - kpaVar.getTextHeight()) / 2;
        boolean z2 = rf6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - kpaVar.getMeasuredWidth()) - pm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = pm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        kpaVar.layout(M, textHeight, kpaVar.getMeasuredWidth() + M, kpaVar.getMeasuredHeight() + textHeight);
        int M2 = !rf6.a0 ? pm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - pm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(qp8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, pm.M(50.0f));
    }
}
