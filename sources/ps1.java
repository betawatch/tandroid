// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ps1 extends mw1 {
    public eg0 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ bw1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(bw1 bw1Var, Context context, boolean z) {
        super(context);
        this.n = bw1Var;
        this.h = z;
    }

    @Override // mw1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(wtb.nf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        wtb.F1(drawable, 436207615 & themedColor, true);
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
            eg0 W = wtb.W(ol.M(19.0f), themedColor & 436207615, this.h ? ol.M(4.0f) : 0, ol.M(3.0f), 0, ol.M(3.0f));
            this.e = W;
            setBackground(W);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // mw1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? ol.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
