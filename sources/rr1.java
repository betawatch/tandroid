// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rr1 extends nv1 {
    public hf0 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ cv1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr1(cv1 cv1Var, Context context, boolean z) {
        super(context);
        this.n = cv1Var;
        this.h = z;
    }

    @Override // nv1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(pqb.nf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        pqb.F1(drawable, 436207615 & themedColor, true);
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
            hf0 W = pqb.W(gl.M(19.0f), themedColor & 436207615, this.h ? gl.M(4.0f) : 0, gl.M(3.0f), 0, gl.M(3.0f));
            this.e = W;
            setBackground(W);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // nv1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? gl.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
