// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lse extends mse {
    public Drawable H;
    public int I;
    public boolean J;
    public final ave x;
    public ColorDrawable y;

    public lse(Context context, ave aveVar) {
        super(context, aveVar);
        this.x = aveVar;
    }

    public void setBackground(boolean z) {
        Context context = getContext();
        int i = z ? R.drawable.greydivider_bottom : R.drawable.greydivider;
        int i2 = eve.V6;
        ave aveVar = this.x;
        Drawable X0 = eve.X0(context, i, eve.u0(i2, aveVar));
        ColorDrawable colorDrawable = new ColorDrawable(eve.u0(eve.U6, aveVar));
        this.y = colorDrawable;
        this.H = X0;
        mm2 mm2Var = new mm2(colorDrawable, X0, 0, 0);
        mm2Var.x = true;
        setBackground(mm2Var);
    }

    @Override // mse, xue
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            ave aveVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(eve.u0(eve.U6, aveVar));
            }
            if (this.H != null) {
                int u0 = eve.u0(eve.V6, aveVar);
                if (u0 == this.I && this.J) {
                    return;
                }
                this.I = u0;
                this.J = true;
                this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
