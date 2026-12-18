// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qt1 extends lx1 {
    public w2a e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ zw1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt1(zw1 zw1Var, Context context, boolean z) {
        super(context);
        this.n = zw1Var;
        this.h = z;
    }

    @Override // lx1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(j6c.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        j6c.F1(drawable, 436207615 & themedColor, true);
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
            w2a T = j6c.T(cm.M(19.0f), themedColor & 436207615, this.h ? cm.M(4.0f) : 0, cm.M(3.0f), 0, cm.M(3.0f));
            this.e = T;
            setBackground(T);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // lx1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? cm.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
