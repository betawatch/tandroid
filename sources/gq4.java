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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gq4 extends FrameLayout implements w6c {
    public q4b a;
    public ImageView b;
    public qr2 c;
    public int d;
    public int e;

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.H6));
        hashSet.add(Integer.valueOf(d7c.e7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        q4b q4bVar = this.a;
        int textHeight = ((i4 - i2) - q4bVar.getTextHeight()) / 2;
        if (uo6.a0) {
            M = (getMeasuredWidth() - q4bVar.getMeasuredWidth()) - cn.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = cn.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        q4bVar.layout(M, textHeight, q4bVar.getMeasuredWidth() + M, q4bVar.getMeasuredHeight() + textHeight);
        int M2 = !uo6.a0 ? cn.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - cn.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cn.a;
        this.a.measure(k09.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, cn.M(50.0f));
    }

    @Override // w6c
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof qr2) {
                    qr2 qr2Var = (qr2) imageView.getDrawable();
                    int v0 = d7c.v0(null, d7c.H6, false);
                    int v02 = d7c.v0(null, d7c.e7, false);
                    if (qr2Var == this.c && v0 == this.d && v02 == this.e) {
                        return;
                    }
                    this.c = qr2Var;
                    this.d = v0;
                    this.e = v02;
                    Drawable drawable = qr2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = qr2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
