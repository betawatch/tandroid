// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ps1 extends kw1 {
    public hg0 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ zv1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(zv1 zv1Var, Context context, boolean z) {
        super(context);
        this.n = zv1Var;
        this.h = z;
    }

    @Override // kw1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(brb.nf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        brb.F1(drawable, 436207615 & themedColor, true);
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
            hg0 W = brb.W(hm.L(19.0f), themedColor & 436207615, this.h ? hm.L(4.0f) : 0, hm.L(3.0f), 0, hm.L(3.0f));
            this.e = W;
            setBackground(W);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // kw1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? hm.L(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
