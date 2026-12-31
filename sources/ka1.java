// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ka1 extends FrameLayout implements tue {
    public final f09 a;
    public final w09 b;
    public iqb c;

    public ka1(Context context) {
        super(context);
        String M0 = rf6.M0(2131742850, null);
        w09 w09Var = new w09(context);
        this.b = w09Var;
        int ceil = (int) Math.ceil(w09Var.getPaint().measureText(M0));
        f09 f09Var = new f09(context, null);
        this.a = f09Var;
        f09Var.Q0 = true;
        f09Var.I0 = true;
        f09Var.setPadding(rf6.a0 ? pm.M(44.0f) + ceil : 0, 0, rf6.a0 ? 0 : pm.M(44.0f) + ceil, 0);
        int i = -pm.M(4.0f);
        f09Var.e0 = 0;
        f09Var.f0 = i;
        addView(f09Var, g2i.c(-1.0f, -1));
        w09Var.setText(M0);
        w09Var.setTextSize(1, 14.0f);
        bwe.X(w09Var, ave.Bi, null);
        w09Var.setProgressColor(ave.v0(null, ave.wi, false));
        int i2 = ave.Ql;
        int v0 = ave.v0(null, i2, false);
        ave.v0(null, ave.zi, false);
        w09Var.setBackground(sue.e(v0, 16.0f));
        Drawable background = w09Var.getBackground();
        xve M = bwe.M(i2);
        w09Var.setBackground(background);
        bwe.j(w09Var, background, M, null, null);
        w09Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        addView(w09Var, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.b.setProgressColor(ave.v0(null, ave.wi, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
