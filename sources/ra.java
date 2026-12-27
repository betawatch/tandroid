// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final i5b a;
    public final ImageView b;

    public ra(Context context, krd krdVar) {
        super(context);
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        i5bVar.setTextSize(16);
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        int i = ord.F6;
        qsd.W(i5bVar, i, krdVar);
        i5bVar.setTag(Integer.valueOf(i));
        addView(i5bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        i5bVar.l(qo6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = ord.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.x(this, drawable, i2, krdVar, mode);
        qsd.x(this, drawable2, ord.e7, krdVar, mode);
        imageView.setImageDrawable(new kr2(drawable, drawable2));
        qsd.h(ord.b5, krdVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        i5b i5bVar = this.a;
        int textHeight = ((i4 - i2) - i5bVar.getTextHeight()) / 2;
        boolean z2 = qo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - i5bVar.getMeasuredWidth()) - an.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = an.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        i5bVar.layout(M, textHeight, i5bVar.getMeasuredWidth() + M, i5bVar.getMeasuredHeight() + textHeight);
        int M2 = !qo6.a0 ? an.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - an.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(g19.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, an.M(50.0f));
    }
}
