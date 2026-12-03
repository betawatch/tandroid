// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class erb extends frb {
    public Drawable E;
    public int F;
    public boolean G;
    public final rtb x;
    public ColorDrawable y;

    public erb(Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.x = rtbVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = wtb.b7;
        rtb rtbVar = this.x;
        Drawable V0 = wtb.V0(context, i, wtb.v0(i2, rtbVar));
        ColorDrawable colorDrawable = new ColorDrawable(wtb.v0(wtb.a7, rtbVar));
        this.y = colorDrawable;
        this.E = V0;
        po2 po2Var = new po2(colorDrawable, V0, 0, 0);
        po2Var.x = true;
        setBackground(po2Var);
    }

    @Override // frb, otb
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            rtb rtbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(wtb.v0(wtb.a7, rtbVar));
            }
            if (this.E != null) {
                int v0 = wtb.v0(wtb.b7, rtbVar);
                if (v0 == this.F && this.G) {
                    return;
                }
                this.F = v0;
                this.G = true;
                this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
