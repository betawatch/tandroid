// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pa extends FrameLayout {
    public final bwa a;
    public final ImageView b;

    public pa(Context context, ule uleVar) {
        super(context);
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        bwaVar.setTextSize(16);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        int i = yle.F6;
        ane.W(bwaVar, i, uleVar);
        bwaVar.setTag(Integer.valueOf(i));
        addView(bwaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        bwaVar.l(fj6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = yle.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.x(this, drawable, i2, uleVar, mode);
        ane.x(this, drawable2, yle.e7, uleVar, mode);
        imageView.setImageDrawable(new wo2(drawable, drawable2));
        ane.h(yle.b5, uleVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        bwa bwaVar = this.a;
        int textHeight = ((i4 - i2) - bwaVar.getTextHeight()) / 2;
        boolean z2 = fj6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - bwaVar.getMeasuredWidth()) - nm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = nm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        bwaVar.layout(M, textHeight, bwaVar.getMeasuredWidth() + M, bwaVar.getMeasuredHeight() + textHeight);
        int M2 = !fj6.a0 ? nm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - nm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(nu8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, nm.M(50.0f));
    }
}
