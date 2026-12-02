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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fk4 extends FrameLayout implements ptb {
    public ura a;
    public ImageView b;
    public po2 c;
    public int d;
    public int e;

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.N6));
        hashSet.add(Integer.valueOf(xtb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        ura uraVar = this.a;
        int textHeight = ((i4 - i2) - uraVar.getTextHeight()) / 2;
        if (pf6.a0) {
            M = (getMeasuredWidth() - uraVar.getMeasuredWidth()) - ol.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = ol.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        uraVar.layout(M, textHeight, uraVar.getMeasuredWidth() + M, uraVar.getMeasuredHeight() + textHeight);
        int M2 = !pf6.a0 ? ol.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - ol.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = ol.a;
        this.a.measure(op8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, ol.M(50.0f));
    }

    @Override // ptb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof po2) {
                    po2 po2Var = (po2) imageView.getDrawable();
                    int w0 = xtb.w0(null, xtb.N6, false);
                    int w02 = xtb.w0(null, xtb.k7, false);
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
                ve4.g(e, true);
            }
        }
    }
}
