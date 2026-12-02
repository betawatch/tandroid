// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class frb extends grb {
    public Drawable E;
    public int F;
    public boolean G;
    public final stb x;
    public ColorDrawable y;

    public frb(Context context, stb stbVar) {
        super(context, stbVar);
        this.x = stbVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = xtb.b7;
        stb stbVar = this.x;
        Drawable V0 = xtb.V0(context, i, xtb.v0(i2, stbVar));
        ColorDrawable colorDrawable = new ColorDrawable(xtb.v0(xtb.a7, stbVar));
        this.y = colorDrawable;
        this.E = V0;
        po2 po2Var = new po2(colorDrawable, V0, 0, 0);
        po2Var.x = true;
        setBackground(po2Var);
    }

    @Override // grb, ptb
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            stb stbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(xtb.v0(xtb.a7, stbVar));
            }
            if (this.E != null) {
                int v0 = xtb.v0(xtb.b7, stbVar);
                if (v0 == this.F && this.G) {
                    return;
                }
                this.F = v0;
                this.G = true;
                this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
