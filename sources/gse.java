// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gse extends hse {
    public Drawable H;
    public int I;
    public boolean J;
    public final wue x;
    public ColorDrawable y;

    public gse(Context context, wue wueVar) {
        super(context, wueVar);
        this.x = wueVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = ave.V6;
        wue wueVar = this.x;
        Drawable X0 = ave.X0(context, i, ave.u0(i2, wueVar));
        ColorDrawable colorDrawable = new ColorDrawable(ave.u0(ave.U6, wueVar));
        this.y = colorDrawable;
        this.H = X0;
        in2 in2Var = new in2(colorDrawable, X0, 0, 0);
        in2Var.x = true;
        setBackground(in2Var);
    }

    @Override // hse, tue
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            wue wueVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(ave.u0(ave.U6, wueVar));
            }
            if (this.H != null) {
                int u0 = ave.u0(ave.V6, wueVar);
                if (u0 == this.I && this.J) {
                    return;
                }
                this.I = u0;
                this.J = true;
                this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
