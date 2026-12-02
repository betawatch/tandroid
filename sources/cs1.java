// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cs1 extends zv1 {
    public rf0 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ov1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs1(ov1 ov1Var, Context context, boolean z) {
        super(context);
        this.n = ov1Var;
        this.h = z;
    }

    @Override // zv1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(etb.nf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        etb.F1(drawable, 436207615 & themedColor, true);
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
            rf0 W = etb.W(gl.M(19.0f), themedColor & 436207615, this.h ? gl.M(4.0f) : 0, gl.M(3.0f), 0, gl.M(3.0f));
            this.e = W;
            setBackground(W);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // zv1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? gl.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
