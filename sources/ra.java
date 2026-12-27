// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final j4b a;
    public final ImageView b;

    public ra(Context context, bqd bqdVar) {
        super(context);
        j4b j4bVar = new j4b(context);
        this.a = j4bVar;
        j4bVar.setTextSize(16);
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        int i = fqd.F6;
        hrd.W(j4bVar, i, bqdVar);
        j4bVar.setTag(Integer.valueOf(i));
        addView(j4bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        j4bVar.l(oo6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = fqd.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.x(this, drawable, i2, bqdVar, mode);
        hrd.x(this, drawable2, fqd.e7, bqdVar, mode);
        imageView.setImageDrawable(new jr2(drawable, drawable2));
        hrd.h(fqd.b5, bqdVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        j4b j4bVar = this.a;
        int textHeight = ((i4 - i2) - j4bVar.getTextHeight()) / 2;
        boolean z2 = oo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - j4bVar.getMeasuredWidth()) - an.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = an.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        j4bVar.layout(M, textHeight, j4bVar.getMeasuredWidth() + M, j4bVar.getMeasuredHeight() + textHeight);
        int M2 = !oo6.a0 ? an.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - an.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(g09.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, an.M(50.0f));
    }
}
