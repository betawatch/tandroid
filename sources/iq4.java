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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iq4 extends FrameLayout implements e8c {
    public p5b a;
    public ImageView b;
    public sr2 c;
    public int d;
    public int e;

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.H6));
        hashSet.add(Integer.valueOf(l8c.e7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        p5b p5bVar = this.a;
        int textHeight = ((i4 - i2) - p5bVar.getTextHeight()) / 2;
        if (xo6.a0) {
            M = (getMeasuredWidth() - p5bVar.getMeasuredWidth()) - cn.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = cn.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        p5bVar.layout(M, textHeight, p5bVar.getMeasuredWidth() + M, p5bVar.getMeasuredHeight() + textHeight);
        int M2 = !xo6.a0 ? cn.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - cn.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cn.a;
        this.a.measure(j19.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, cn.M(50.0f));
    }

    @Override // e8c
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof sr2) {
                    sr2 sr2Var = (sr2) imageView.getDrawable();
                    int v0 = l8c.v0(null, l8c.H6, false);
                    int v02 = l8c.v0(null, l8c.e7, false);
                    if (sr2Var == this.c && v0 == this.d && v02 == this.e) {
                        return;
                    }
                    this.c = sr2Var;
                    this.d = v0;
                    this.e = v02;
                    Drawable drawable = sr2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = sr2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
