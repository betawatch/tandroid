// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rr1 extends vu1 {
    public km9 e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ ku1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr1(ku1 ku1Var, Context context, boolean z) {
        super(context);
        this.n = ku1Var;
        this.h = z;
    }

    @Override // vu1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(eve.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        eve.G1(drawable, 436207615 & themedColor, true);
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
            km9 U = eve.U(pm.M(19.0f), themedColor & 436207615, this.h ? pm.M(4.0f) : 0, pm.M(3.0f), 0, pm.M(3.0f));
            this.e = U;
            setBackground(U);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // vu1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? pm.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
