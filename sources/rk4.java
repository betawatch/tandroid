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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rk4 extends FrameLayout implements kvb {
    public tta a;
    public ImageView b;
    public uo2 c;
    public int d;
    public int e;

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.N6));
        hashSet.add(Integer.valueOf(svb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        tta ttaVar = this.a;
        int textHeight = ((i4 - i2) - ttaVar.getTextHeight()) / 2;
        if (fg6.a0) {
            M = (getMeasuredWidth() - ttaVar.getMeasuredWidth()) - ul.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = ul.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        ttaVar.layout(M, textHeight, ttaVar.getMeasuredWidth() + M, ttaVar.getMeasuredHeight() + textHeight);
        int M2 = !fg6.a0 ? ul.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - ul.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = ul.a;
        this.a.measure(er8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, ul.M(50.0f));
    }

    @Override // kvb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof uo2) {
                    uo2 uo2Var = (uo2) imageView.getDrawable();
                    int x0 = svb.x0(null, svb.N6, false);
                    int x02 = svb.x0(null, svb.k7, false);
                    if (uo2Var == this.c && x0 == this.d && x02 == this.e) {
                        return;
                    }
                    this.c = uo2Var;
                    this.d = x0;
                    this.e = x02;
                    Drawable drawable = uo2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = uo2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(x02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
