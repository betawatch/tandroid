// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lv extends HorizontalScrollView implements otb, pw {
    public final rm5 a;
    public final FrameLayout b;
    public final ImageView c;
    public int d;

    public lv(Activity activity, rm5 rm5Var) {
        super(activity);
        this.a = rm5Var;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        addView(frameLayout, sye.c(-2.0f, -2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, sye.c(-2.0f, -2));
        updateColors();
    }

    @Override // pw
    public int getBoundLeft() {
        if (this.d > getMeasuredWidth()) {
            return 0;
        }
        return (getMeasuredWidth() - this.d) / 2;
    }

    @Override // pw
    public int getBoundRight() {
        return this.d > getMeasuredWidth() ? getMeasuredWidth() : (getMeasuredWidth() + this.d) / 2;
    }

    @Override // pw
    public int getLastLineBoundRight() {
        return getBoundRight();
    }

    public int getMinWidth() {
        return this.d;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = this.d;
        if (i6 > i5) {
            super.onLayout(z, i, i2, i3, i4);
        } else {
            FrameLayout frameLayout = this.b;
            frameLayout.layout((i5 - i6) / 2, 0, (i5 + i6) / 2, frameLayout.getMeasuredHeight());
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setBlock(TL_iv.pageBlockMath pageblockmath) {
        m36 a;
        ImageView imageView = this.c;
        imageView.setImageBitmap(null);
        rm5 rm5Var = this.a;
        rm5Var.getClass();
        int M = ol.M(18.0f);
        rm5Var.getClass();
        imageView.setPadding(M, 0, ol.M(18.0f), 0);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
        rm5Var.getClass();
        this.d = ol.M(36.0f);
        if (pageblockmath == null || (a = m36.a(pageblockmath.source, ol.M(20.0f), false)) == null) {
            return;
        }
        imageView.setImageBitmap(a.a);
        int C = np8.C(rm5Var, 36.0f, a.b);
        this.d = C;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(C, a.c));
    }

    @Override // otb
    public final void updateColors() {
        ((o) this.a).getClass();
        this.c.setColorFilter(new PorterDuffColorFilter(wtb.u0(wtb.G6), PorterDuff.Mode.SRC_IN));
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
