// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class oa extends FrameLayout {
    public final ura a;
    public final ImageView b;

    public oa(Context context, stb stbVar) {
        super(context);
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setTextSize(16);
        uraVar.setGravity(qf6.a0 ? 5 : 3);
        int i = wtb.L6;
        uub.W(uraVar, i, stbVar);
        uraVar.setTag(Integer.valueOf(i));
        addView(uraVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        uraVar.l(qf6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = wtb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.x(this, drawable, i2, stbVar, mode);
        uub.x(this, drawable2, wtb.k7, stbVar, mode);
        imageView.setImageDrawable(new qo2(drawable, drawable2));
        uub.h(wtb.h5, stbVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        ura uraVar = this.a;
        int textHeight = ((i4 - i2) - uraVar.getTextHeight()) / 2;
        boolean z2 = qf6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - uraVar.getMeasuredWidth()) - pl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = pl.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        uraVar.layout(M, textHeight, uraVar.getMeasuredWidth() + M, uraVar.getMeasuredHeight() + textHeight);
        int M2 = !qf6.a0 ? pl.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - pl.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(op8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, pl.M(50.0f));
    }
}
