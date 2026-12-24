// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r5c extends s5c {
    public Drawable H;
    public int I;
    public boolean J;
    public final h8c x;
    public ColorDrawable y;

    public r5c(Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.x = h8cVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = l8c.V6;
        h8c h8cVar = this.x;
        Drawable X0 = l8c.X0(context, i, l8c.u0(i2, h8cVar));
        ColorDrawable colorDrawable = new ColorDrawable(l8c.u0(l8c.U6, h8cVar));
        this.y = colorDrawable;
        this.H = X0;
        sr2 sr2Var = new sr2(colorDrawable, X0, 0, 0);
        sr2Var.x = true;
        setBackground(sr2Var);
    }

    @Override // s5c, e8c
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            h8c h8cVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(l8c.u0(l8c.U6, h8cVar));
            }
            if (this.H != null) {
                int u0 = l8c.u0(l8c.V6, h8cVar);
                if (u0 == this.I && this.J) {
                    return;
                }
                this.I = u0;
                this.J = true;
                this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
