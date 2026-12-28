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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fm4 extends FrameLayout implements tie {
    public hua a;
    public ImageView b;
    public vo2 c;
    public int d;
    public int e;

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.H6));
        hashSet.add(Integer.valueOf(aje.e7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        hua huaVar = this.a;
        int textHeight = ((i4 - i2) - huaVar.getTextHeight()) / 2;
        if (ki6.a0) {
            M = (getMeasuredWidth() - huaVar.getMeasuredWidth()) - nm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = nm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        huaVar.layout(M, textHeight, huaVar.getMeasuredWidth() + M, huaVar.getMeasuredHeight() + textHeight);
        int M2 = !ki6.a0 ? nm.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - nm.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = nm.a;
        this.a.measure(vs8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, nm.M(50.0f));
    }

    @Override // tie
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof vo2) {
                    vo2 vo2Var = (vo2) imageView.getDrawable();
                    int v0 = aje.v0(null, aje.H6, false);
                    int v02 = aje.v0(null, aje.e7, false);
                    if (vo2Var == this.c && v0 == this.d && v02 == this.e) {
                        return;
                    }
                    this.c = vo2Var;
                    this.d = v0;
                    this.e = v02;
                    Drawable drawable = vo2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = vo2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
