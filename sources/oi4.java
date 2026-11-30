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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oi4 extends FrameLayout implements qrb {
    public xpa a;
    public ImageView b;
    public jn2 c;
    public int d;
    public int e;

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.N6));
        hashSet.add(Integer.valueOf(xrb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        xpa xpaVar = this.a;
        int textHeight = ((i4 - i2) - xpaVar.getTextHeight()) / 2;
        if (xd6.a0) {
            M = (getMeasuredWidth() - xpaVar.getMeasuredWidth()) - hl.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = hl.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        xpaVar.layout(M, textHeight, xpaVar.getMeasuredWidth() + M, xpaVar.getMeasuredHeight() + textHeight);
        int M2 = !xd6.a0 ? hl.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - hl.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = hl.a;
        this.a.measure(tn8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, hl.M(50.0f));
    }

    @Override // qrb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof jn2) {
                    jn2 jn2Var = (jn2) imageView.getDrawable();
                    int w0 = xrb.w0(null, xrb.N6, false);
                    int w02 = xrb.w0(null, xrb.k7, false);
                    if (jn2Var == this.c && w0 == this.d && w02 == this.e) {
                        return;
                    }
                    this.c = jn2Var;
                    this.d = w0;
                    this.e = w02;
                    Drawable drawable = jn2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = jn2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
