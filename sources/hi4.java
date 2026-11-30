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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hi4 extends FrameLayout implements hqb {
    public qoa a;
    public ImageView b;
    public in2 c;
    public int d;
    public int e;

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.N6));
        hashSet.add(Integer.valueOf(pqb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        qoa qoaVar = this.a;
        int textHeight = ((i4 - i2) - qoaVar.getTextHeight()) / 2;
        if (sc6.a0) {
            M = (getMeasuredWidth() - qoaVar.getMeasuredWidth()) - gl.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = gl.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        qoaVar.layout(M, textHeight, qoaVar.getMeasuredWidth() + M, qoaVar.getMeasuredHeight() + textHeight);
        int M2 = !sc6.a0 ? gl.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - gl.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = gl.a;
        this.a.measure(km8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, gl.M(50.0f));
    }

    @Override // hqb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof in2) {
                    in2 in2Var = (in2) imageView.getDrawable();
                    int w0 = pqb.w0(null, pqb.N6, false);
                    int w02 = pqb.w0(null, pqb.k7, false);
                    if (in2Var == this.c && w0 == this.d && w02 == this.e) {
                        return;
                    }
                    this.c = in2Var;
                    this.d = w0;
                    this.e = w02;
                    Drawable drawable = in2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = in2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
