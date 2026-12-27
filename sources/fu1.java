// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fu1 extends cy1 {
    public f3a e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ qx1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(qx1 qx1Var, Context context, boolean z) {
        super(context);
        this.n = qx1Var;
        this.h = z;
    }

    @Override // cy1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(fqd.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        fqd.G1(drawable, 436207615 & themedColor, true);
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
            f3a U = fqd.U(an.M(19.0f), themedColor & 436207615, this.h ? an.M(4.0f) : 0, an.M(3.0f), 0, an.M(3.0f));
            this.e = U;
            setBackground(U);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // cy1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? an.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
