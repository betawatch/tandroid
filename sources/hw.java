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
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hw extends HorizontalScrollView implements xue, ix {
    public final ik5 a;
    public final FrameLayout b;
    public final ImageView c;
    public int d;

    public hw(Activity activity, ik5 ik5Var) {
        super(activity);
        this.a = ik5Var;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        addView(frameLayout, f2i.c(-2.0f, -2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, f2i.c(-2.0f, -2));
        updateColors();
    }

    @Override // ix
    public int getBoundLeft() {
        if (this.d > getMeasuredWidth()) {
            return 0;
        }
        return (getMeasuredWidth() - this.d) / 2;
    }

    @Override // ix
    public int getBoundRight() {
        return this.d > getMeasuredWidth() ? getMeasuredWidth() : (getMeasuredWidth() + this.d) / 2;
    }

    @Override // ix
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

    public void setBlock(xjc xjcVar) {
        c16 a;
        ImageView imageView = this.c;
        imageView.setImageBitmap(null);
        ik5 ik5Var = this.a;
        ik5Var.getClass();
        int M = pm.M(18.0f);
        ik5Var.getClass();
        imageView.setPadding(M, 0, pm.M(18.0f), 0);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
        ik5Var.getClass();
        this.d = pm.M(36.0f);
        if (xjcVar == null || (a = c16.a(xjcVar.source, pm.M(20.0f), false)) == null) {
            return;
        }
        imageView.setImageBitmap(a.a);
        int D = qm8.D(ik5Var, 36.0f, a.b);
        this.d = D;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(D, a.c));
    }

    @Override // xue
    public final void updateColors() {
        ((l) this.a).getClass();
        this.c.setColorFilter(new PorterDuffColorFilter(eve.t0(eve.A6), PorterDuff.Mode.SRC_IN));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
