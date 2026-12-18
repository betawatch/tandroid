// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ra extends FrameLayout {
    public final t3b a;
    public final ImageView b;

    public ra(Context context, f6c f6cVar) {
        super(context);
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        t3bVar.setTextSize(16);
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        int i = j6c.F6;
        m7c.W(t3bVar, i, f6cVar);
        t3bVar.setTag(Integer.valueOf(i));
        addView(t3bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        t3bVar.l(on6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(R.drawable.poll_add_circle);
        Drawable drawable2 = getResources().getDrawable(R.drawable.poll_add_plus);
        int i2 = j6c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.x(this, drawable, i2, f6cVar, mode);
        m7c.x(this, drawable2, j6c.e7, f6cVar, mode);
        imageView.setImageDrawable(new pq2(drawable, drawable2));
        m7c.h(j6c.b5, f6cVar, this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        t3b t3bVar = this.a;
        int textHeight = ((i4 - i2) - t3bVar.getTextHeight()) / 2;
        boolean z2 = on6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - t3bVar.getMeasuredWidth()) - cm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        } else {
            M = cm.M(imageView.getVisibility() == 0 ? 68.0f : 23.0f);
        }
        t3bVar.layout(M, textHeight, t3bVar.getMeasuredWidth() + M, t3bVar.getMeasuredHeight() + textHeight);
        int M2 = !on6.a0 ? cm.M(24.0f) : (i5 - imageView.getMeasuredWidth()) - cm.M(24.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(wz8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, cm.M(50.0f));
    }
}
