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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hl4 extends FrameLayout implements h0c {
    public xxa a;
    public ImageView b;
    public jp2 c;
    public int d;
    public int e;

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.H6));
        hashSet.add(Integer.valueOf(p0c.e7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        xxa xxaVar = this.a;
        int textHeight = ((i4 - i2) - xxaVar.getTextHeight()) / 2;
        if (wi6.a0) {
            M = (getMeasuredWidth() - xxaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        xxaVar.layout(M, textHeight, xxaVar.getMeasuredWidth() + M, xxaVar.getMeasuredHeight() + textHeight);
        int M2 = !wi6.a0 ? bm.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - bm.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = bm.a;
        this.a.measure(vu8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }

    @Override // h0c
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof jp2) {
                    jp2 jp2Var = (jp2) imageView.getDrawable();
                    int v0 = p0c.v0(null, p0c.H6, false);
                    int v02 = p0c.v0(null, p0c.e7, false);
                    if (jp2Var == this.c && v0 == this.d && v02 == this.e) {
                        return;
                    }
                    this.c = jp2Var;
                    this.d = v0;
                    this.e = v02;
                    Drawable drawable = jp2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = jp2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
