// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bp4 extends FrameLayout implements c6c {
    public t3b a;
    public ImageView b;
    public pq2 c;
    public int d;
    public int e;

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.H6));
        hashSet.add(Integer.valueOf(j6c.e7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        t3b t3bVar = this.a;
        int textHeight = ((i4 - i2) - t3bVar.getTextHeight()) / 2;
        if (on6.a0) {
            M = (getMeasuredWidth() - t3bVar.getMeasuredWidth()) - cm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = cm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        t3bVar.layout(M, textHeight, t3bVar.getMeasuredWidth() + M, t3bVar.getMeasuredHeight() + textHeight);
        int M2 = !on6.a0 ? cm.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - cm.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cm.a;
        this.a.measure(wz8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, cm.M(50.0f));
    }

    @Override // c6c
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof pq2) {
                    pq2 pq2Var = (pq2) imageView.getDrawable();
                    int v0 = j6c.v0(null, j6c.H6, false);
                    int v02 = j6c.v0(null, j6c.e7, false);
                    if (pq2Var == this.c && v0 == this.d && v02 == this.e) {
                        return;
                    }
                    this.c = pq2Var;
                    this.d = v0;
                    this.e = v02;
                    Drawable drawable = pq2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = pq2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
