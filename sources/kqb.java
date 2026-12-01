// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kqb extends lqb {
    public Drawable E;
    public int F;
    public boolean G;
    public final ysb x;
    public ColorDrawable y;

    public kqb(Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.x = ysbVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = ctb.b7;
        ysb ysbVar = this.x;
        Drawable V0 = ctb.V0(context, i, ctb.v0(i2, ysbVar));
        ColorDrawable colorDrawable = new ColorDrawable(ctb.v0(ctb.a7, ysbVar));
        this.y = colorDrawable;
        this.E = V0;
        co2 co2Var = new co2(colorDrawable, V0, 0, 0);
        co2Var.x = true;
        setBackground(co2Var);
    }

    @Override // lqb, vsb
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            ysb ysbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(ctb.v0(ctb.a7, ysbVar));
            }
            if (this.E != null) {
                int v0 = ctb.v0(ctb.b7, ysbVar);
                if (v0 == this.F && this.G) {
                    return;
                }
                this.F = v0;
                this.G = true;
                this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
