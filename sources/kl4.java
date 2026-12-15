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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kl4 extends FrameLayout implements xxb {
    public wva a;
    public ImageView b;
    public lp2 c;
    public int d;
    public int e;

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.H6));
        hashSet.add(Integer.valueOf(eyb.e7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        wva wvaVar = this.a;
        int textHeight = ((i4 - i2) - wvaVar.getTextHeight()) / 2;
        if (ii6.a0) {
            M = (getMeasuredWidth() - wvaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        wvaVar.layout(M, textHeight, wvaVar.getMeasuredWidth() + M, wvaVar.getMeasuredHeight() + textHeight);
        int M2 = !ii6.a0 ? bm.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - bm.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = bm.a;
        this.a.measure(dt8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }

    @Override // xxb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof lp2) {
                    lp2 lp2Var = (lp2) imageView.getDrawable();
                    int v0 = eyb.v0(null, eyb.H6, false);
                    int v02 = eyb.v0(null, eyb.e7, false);
                    if (lp2Var == this.c && v0 == this.d && v02 == this.e) {
                        return;
                    }
                    this.c = lp2Var;
                    this.d = v0;
                    this.e = v02;
                    Drawable drawable = lp2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = lp2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
