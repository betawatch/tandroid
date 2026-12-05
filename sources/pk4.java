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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pk4 extends FrameLayout implements evb {
    public gta a;
    public ImageView b;
    public qo2 c;
    public int d;
    public int e;

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.N6));
        hashSet.add(Integer.valueOf(lvb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        gta gtaVar = this.a;
        int textHeight = ((i4 - i2) - gtaVar.getTextHeight()) / 2;
        if (ag6.a0) {
            M = (getMeasuredWidth() - gtaVar.getMeasuredWidth()) - pl.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = pl.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        gtaVar.layout(M, textHeight, gtaVar.getMeasuredWidth() + M, gtaVar.getMeasuredHeight() + textHeight);
        int M2 = !ag6.a0 ? pl.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - pl.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = pl.a;
        this.a.measure(xq8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, pl.M(50.0f));
    }

    @Override // evb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof qo2) {
                    qo2 qo2Var = (qo2) imageView.getDrawable();
                    int w0 = lvb.w0(null, lvb.N6, false);
                    int w02 = lvb.w0(null, lvb.k7, false);
                    if (qo2Var == this.c && w0 == this.d && w02 == this.e) {
                        return;
                    }
                    this.c = qo2Var;
                    this.d = w0;
                    this.e = w02;
                    Drawable drawable = qo2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = qo2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }
}
