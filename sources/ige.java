// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ige extends jge {
    public Drawable H;
    public int I;
    public boolean J;
    public final wie x;
    public ColorDrawable y;

    public ige(Context context, wie wieVar) {
        super(context, wieVar);
        this.x = wieVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = aje.V6;
        wie wieVar = this.x;
        Drawable X0 = aje.X0(context, i, aje.u0(i2, wieVar));
        ColorDrawable colorDrawable = new ColorDrawable(aje.u0(aje.U6, wieVar));
        this.y = colorDrawable;
        this.H = X0;
        vo2 vo2Var = new vo2(colorDrawable, X0, 0, 0);
        vo2Var.x = true;
        setBackground(vo2Var);
    }

    @Override // jge, tie
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            wie wieVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(aje.u0(aje.U6, wieVar));
            }
            if (this.H != null) {
                int u0 = aje.u0(aje.V6, wieVar);
                if (u0 == this.I && this.J) {
                    return;
                }
                this.I = u0;
                this.J = true;
                this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
