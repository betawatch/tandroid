// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class bd1 {
    public final int a;
    public final Drawable b;
    public final a61 c;
    public final un d;
    public final un e;
    public final RectF f;
    public String g;
    public ore h;
    public ore i;
    public float j;
    public boolean k;
    public final /* synthetic */ cd1 l;

    public bd1(cd1 cd1Var, int i) {
        this.l = cd1Var;
        this.c = new a61(cd1Var);
        t43 t43Var = t43.h;
        this.d = new un(cd1Var, 0L, 260L, t43Var);
        this.e = new un(cd1Var, 0L, 260L, t43Var);
        this.f = new RectF();
        this.a = i;
        this.b = cd1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = pm.M(30.0f);
        int i = this.a;
        cd1 cd1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(pm.M(8.0f) + f, (cd1Var.h - pm.M(8.0f)) - f);
        }
        return (M / 2.0f) + cd1Var.n + pm.M(8.0f);
    }

    public final void b(String str) {
        ore oreVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        cd1 cd1Var = this.l;
        if (str == null) {
            oreVar = null;
        } else {
            ore oreVar2 = new ore(str, 14.0f, pm.o());
            oreVar2.p = c50.d(110.0f, cd1Var.getWidth(), pm.M(40.0f));
            oreVar = oreVar2;
        }
        this.h = oreVar;
        cd1Var.invalidate();
    }
}
