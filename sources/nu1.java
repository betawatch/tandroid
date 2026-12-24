// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nu1 extends ky1 {
    public l4a e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ yx1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu1(yx1 yx1Var, Context context, boolean z) {
        super(context);
        this.n = yx1Var;
        this.h = z;
    }

    @Override // ky1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(l8c.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        l8c.G1(drawable, 436207615 & themedColor, true);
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
            l4a U = l8c.U(cn.M(19.0f), themedColor & 436207615, this.h ? cn.M(4.0f) : 0, cn.M(3.0f), 0, cn.M(3.0f));
            this.e = U;
            setBackground(U);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // ky1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? cn.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
