// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gu1 extends dy1 {
    public e4a e;
    public int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ rx1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(rx1 rx1Var, Context context, boolean z) {
        super(context);
        this.n = rx1Var;
        this.h = z;
    }

    @Override // dy1
    public final void d() {
        try {
            int themedColor = this.n.getThemedColor(ord.gf);
            if (this.e != null) {
                Drawable background = getBackground();
                Drawable drawable = this.e;
                if (background == drawable) {
                    if (themedColor != this.f) {
                        ord.G1(drawable, 436207615 & themedColor, true);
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
            e4a U = ord.U(an.M(19.0f), themedColor & 436207615, this.h ? an.M(4.0f) : 0, an.M(3.0f), 0, an.M(3.0f));
            this.e = U;
            setBackground(U);
            if (getImageView() != null) {
                getImageView().setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            this.f = themedColor;
            if (getTextView() != null) {
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // dy1
    public final void setEditButton(boolean z) {
        super.setEditButton(z);
        if (this.h) {
            getTextView().setMaxWidth(z ? an.M(116.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID);
        }
    }
}
