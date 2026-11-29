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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pi4 extends FrameLayout implements tqb {
    public yoa a;
    public ImageView b;
    public go2 c;
    public int d;
    public int e;

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.N6));
        hashSet.add(Integer.valueOf(brb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int L;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        yoa yoaVar = this.a;
        int textHeight = ((i4 - i2) - yoaVar.getTextHeight()) / 2;
        if (nd6.a0) {
            L = (getMeasuredWidth() - yoaVar.getMeasuredWidth()) - hm.L(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            L = hm.L(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        yoaVar.layout(L, textHeight, yoaVar.getMeasuredWidth() + L, yoaVar.getMeasuredHeight() + textHeight);
        int L2 = !nd6.a0 ? hm.L(20.0f) : (i5 - imageView.getMeasuredWidth()) - hm.L(20.0f);
        imageView.layout(L2, 0, imageView.getMeasuredWidth() + L2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = hm.a;
        this.a.measure(um8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, hm.L(50.0f));
    }

    @Override // tqb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof go2) {
                    go2 go2Var = (go2) imageView.getDrawable();
                    int w0 = brb.w0(null, brb.N6, false);
                    int w02 = brb.w0(null, brb.k7, false);
                    if (go2Var == this.c && w0 == this.d && w02 == this.e) {
                        return;
                    }
                    this.c = go2Var;
                    this.d = w0;
                    this.e = w02;
                    Drawable drawable = go2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = go2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
