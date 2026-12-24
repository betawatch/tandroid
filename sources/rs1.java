// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rs1 extends lw1 {
    public tx9 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ zv1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(zv1 zv1Var, Context context, boolean z) {
        super(context);
        this.n = zv1Var;
        this.h = z;
    }

    @Override // lw1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(p0c.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        p0c.F1(drawable, 436207615 & themedColor, true);
                    }
                    if (getImageView() != null && (themedColor != this.f || getImageView().getColorFilter() == null)) {
                        getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    this.f = themedColor;
                    if (getTextView() != null || getTextView().getCurrentTextColor() == themedColor) {
                    }
                    getTextView().setTextColor(themedColor);
                    return;
                }
            }
            tx9 U = p0c.U(bm.M(19.0f), themedColor & 436207615, this.h ? bm.M(4.0f) : 0, bm.M(3.0f), 0, bm.M(3.0f));
            this.e = U;
            setBackground(U);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // lw1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? bm.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
