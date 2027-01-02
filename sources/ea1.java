// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ea1 extends FrameLayout implements xue {
    public final ww8 a;
    public final nx8 b;
    public jlb c;

    public ea1(Context context) {
        super(context);
        String M0 = md6.M0(2131742788, null);
        nx8 nx8Var = new nx8(context);
        this.b = nx8Var;
        int ceil = (int) Math.ceil(nx8Var.getPaint().measureText(M0));
        ww8 ww8Var = new ww8(context, null);
        this.a = ww8Var;
        ww8Var.Q0 = true;
        ww8Var.I0 = true;
        ww8Var.setPadding(md6.a0 ? pm.M(44.0f) + ceil : 0, 0, md6.a0 ? 0 : pm.M(44.0f) + ceil, 0);
        int i = -pm.M(4.0f);
        ww8Var.e0 = 0;
        ww8Var.f0 = i;
        addView(ww8Var, f2i.c(-1.0f, -1));
        nx8Var.setText(M0);
        nx8Var.setTextSize(1, 14.0f);
        fwe.X(nx8Var, eve.Bi, null);
        nx8Var.setProgressColor(eve.v0(null, eve.wi, false));
        int i2 = eve.Ql;
        int v0 = eve.v0(null, i2, false);
        eve.v0(null, eve.zi, false);
        nx8Var.setBackground(wue.e(v0, 16.0f));
        Drawable background = nx8Var.getBackground();
        bwe M = fwe.M(i2);
        nx8Var.setBackground(background);
        fwe.j(nx8Var, background, M, null, null);
        nx8Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        addView(nx8Var, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.b.setProgressColor(eve.v0(null, eve.wi, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
