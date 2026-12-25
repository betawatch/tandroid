// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l4c extends m4c {
    public Drawable H;
    public int I;
    public boolean J;
    public final z6c x;
    public ColorDrawable y;

    public l4c(Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.x = z6cVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = d7c.V6;
        z6c z6cVar = this.x;
        Drawable X0 = d7c.X0(context, i, d7c.u0(i2, z6cVar));
        ColorDrawable colorDrawable = new ColorDrawable(d7c.u0(d7c.U6, z6cVar));
        this.y = colorDrawable;
        this.H = X0;
        qr2 qr2Var = new qr2(colorDrawable, X0, 0, 0);
        qr2Var.x = true;
        setBackground(qr2Var);
    }

    @Override // m4c, w6c
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            z6c z6cVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(d7c.u0(d7c.U6, z6cVar));
            }
            if (this.H != null) {
                int u0 = d7c.u0(d7c.V6, z6cVar);
                if (u0 == this.I && this.J) {
                    return;
                }
                this.I = u0;
                this.J = true;
                this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
