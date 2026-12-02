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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kj4 extends FrameLayout implements xsb {
    public era a;
    public ImageView b;
    public co2 c;
    public int d;
    public int e;

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.N6));
        hashSet.add(Integer.valueOf(etb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        era eraVar = this.a;
        int textHeight = ((i4 - i2) - eraVar.getTextHeight()) / 2;
        if (ue6.a0) {
            M = (getMeasuredWidth() - eraVar.getMeasuredWidth()) - gl.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = gl.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        eraVar.layout(M, textHeight, eraVar.getMeasuredWidth() + M, eraVar.getMeasuredHeight() + textHeight);
        int M2 = !ue6.a0 ? gl.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - gl.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = gl.a;
        this.a.measure(zo8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, gl.M(50.0f));
    }

    @Override // xsb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof co2) {
                    co2 co2Var = (co2) imageView.getDrawable();
                    int w0 = etb.w0(null, etb.N6, false);
                    int w02 = etb.w0(null, etb.k7, false);
                    if (co2Var == this.c && w0 == this.d && w02 == this.e) {
                        return;
                    }
                    this.c = co2Var;
                    this.d = w0;
                    this.e = w02;
                    Drawable drawable = co2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = co2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
