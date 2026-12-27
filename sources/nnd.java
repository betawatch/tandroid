// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nnd extends ond {
    public Drawable H;
    public int I;
    public boolean J;
    public final bqd x;
    public ColorDrawable y;

    public nnd(Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.x = bqdVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = fqd.V6;
        bqd bqdVar = this.x;
        Drawable X0 = fqd.X0(context, i, fqd.u0(i2, bqdVar));
        ColorDrawable colorDrawable = new ColorDrawable(fqd.u0(fqd.U6, bqdVar));
        this.y = colorDrawable;
        this.H = X0;
        jr2 jr2Var = new jr2(colorDrawable, X0, 0, 0);
        jr2Var.x = true;
        setBackground(jr2Var);
    }

    @Override // ond, ypd
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            bqd bqdVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(fqd.u0(fqd.U6, bqdVar));
            }
            if (this.H != null) {
                int u0 = fqd.u0(fqd.V6, bqdVar);
                if (u0 == this.I && this.J) {
                    return;
                }
                this.I = u0;
                this.J = true;
                this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
