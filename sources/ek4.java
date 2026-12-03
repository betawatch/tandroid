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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ek4 extends FrameLayout implements otb {
    public tra a;
    public ImageView b;
    public po2 c;
    public int d;
    public int e;

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.N6));
        hashSet.add(Integer.valueOf(wtb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        tra traVar = this.a;
        int textHeight = ((i4 - i2) - traVar.getTextHeight()) / 2;
        if (of6.a0) {
            M = (getMeasuredWidth() - traVar.getMeasuredWidth()) - ol.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = ol.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        traVar.layout(M, textHeight, traVar.getMeasuredWidth() + M, traVar.getMeasuredHeight() + textHeight);
        int M2 = !of6.a0 ? ol.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - ol.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = ol.a;
        this.a.measure(np8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, ol.M(50.0f));
    }

    @Override // otb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof po2) {
                    po2 po2Var = (po2) imageView.getDrawable();
                    int w0 = wtb.w0(null, wtb.N6, false);
                    int w02 = wtb.w0(null, wtb.k7, false);
                    if (po2Var == this.c && w0 == this.d && w02 == this.e) {
                        return;
                    }
                    this.c = po2Var;
                    this.d = w0;
                    this.e = w02;
                    Drawable drawable = po2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = po2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }
}
