// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lu1 extends iy1 {
    public k3a e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ wx1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu1(wx1 wx1Var, Context context, boolean z) {
        super(context);
        this.n = wx1Var;
        this.h = z;
    }

    @Override // iy1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(d7c.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        d7c.G1(drawable, 436207615 & themedColor, true);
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
            k3a U = d7c.U(cn.M(19.0f), themedColor & 436207615, this.h ? cn.M(4.0f) : 0, cn.M(3.0f), 0, cn.M(3.0f));
            this.e = U;
            setBackground(U);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // iy1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? cn.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
