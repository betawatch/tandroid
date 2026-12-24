// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final p5b a;
    public final ImageView b;

    public ra(Context context, h8c h8cVar) {
        super(context);
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        p5bVar.setTextSize(16);
        p5bVar.setGravity(xo6.a0 ? 5 : 3);
        int i = l8c.F6;
        n9c.W(p5bVar, i, h8cVar);
        p5bVar.setTag(Integer.valueOf(i));
        addView(p5bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        p5bVar.l(xo6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = l8c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.x(this, drawable, i2, h8cVar, mode);
        n9c.x(this, drawable2, l8c.e7, h8cVar, mode);
        imageView.setImageDrawable(new sr2(drawable, drawable2));
        n9c.h(l8c.b5, h8cVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        p5b p5bVar = this.a;
        int textHeight = ((i4 - i2) - p5bVar.getTextHeight()) / 2;
        boolean z2 = xo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - p5bVar.getMeasuredWidth()) - cn.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = cn.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        p5bVar.layout(M, textHeight, p5bVar.getMeasuredWidth() + M, p5bVar.getMeasuredHeight() + textHeight);
        int M2 = !xo6.a0 ? cn.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - cn.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(j19.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, cn.M(50.0f));
    }
}
