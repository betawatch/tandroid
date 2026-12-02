// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class oa extends FrameLayout {
    public final ura a;
    public final ImageView b;

    public oa(Context context, stb stbVar) {
        super(context);
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setTextSize(16);
        uraVar.setGravity(pf6.a0 ? 5 : 3);
        int i = xtb.L6;
        vub.W(uraVar, i, stbVar);
        uraVar.setTag(Integer.valueOf(i));
        addView(uraVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        uraVar.l(pf6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = xtb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.x(this, drawable, i2, stbVar, mode);
        vub.x(this, drawable2, xtb.k7, stbVar, mode);
        imageView.setImageDrawable(new po2(drawable, drawable2));
        vub.h(xtb.h5, stbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        ura uraVar = this.a;
        int textHeight = ((i4 - i2) - uraVar.getTextHeight()) / 2;
        boolean z2 = pf6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - uraVar.getMeasuredWidth()) - ol.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = ol.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        uraVar.layout(M, textHeight, uraVar.getMeasuredWidth() + M, uraVar.getMeasuredHeight() + textHeight);
        int M2 = !pf6.a0 ? ol.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - ol.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(op8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, ol.M(50.0f));
    }
}
