// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ps1 extends mw1 {
    public fg0 e;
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
            int themedColor = this.n.getThemedColor(lvb.nf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        lvb.F1(drawable, 436207615 & themedColor, true);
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
            fg0 W = lvb.W(pl.M(19.0f), themedColor & 436207615, this.h ? pl.M(4.0f) : 0, pl.M(3.0f), 0, pl.M(3.0f));
            this.e = W;
            setBackground(W);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // mw1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? pl.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
