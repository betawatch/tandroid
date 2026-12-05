// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ad1 {
    public final int a;
    public final Drawable b;
    public final u51 c;
    public final um d;
    public final um e;
    public final RectF f;
    public String g;
    public asb h;
    public asb i;
    public float j;
    public boolean k;
    public final /* synthetic */ bd1 l;

    public ad1(bd1 bd1Var, int i) {
        this.l = bd1Var;
        this.c = new u51(bd1Var);
        j63 j63Var = j63.h;
        this.d = new um(bd1Var, 0L, 260L, j63Var);
        this.e = new um(bd1Var, 0L, 260L, j63Var);
        this.f = new RectF();
        this.a = i;
        this.b = bd1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = pl.M(30.0f);
        int i = this.a;
        bd1 bd1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(pl.M(8.0f) + f, (bd1Var.h - pl.M(8.0f)) - f);
        }
        return (M / 2.0f) + bd1Var.n + pl.M(8.0f);
    }

    public final void b(String str) {
        asb asbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        bd1 bd1Var = this.l;
        if (str == null) {
            asbVar = null;
        } else {
            asb asbVar2 = new asb(str, 14.0f, pl.o());
            asbVar2.p = a10.d(110.0f, bd1Var.getWidth(), pl.M(40.0f));
            asbVar = asbVar2;
        }
        this.h = asbVar;
        bd1Var.invalidate();
    }
}
