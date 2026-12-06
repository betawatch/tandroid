// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fd1 {
    public final int a;
    public final Drawable b;
    public final z51 c;
    public final zm d;
    public final zm e;
    public final RectF f;
    public String g;
    public hsb h;
    public hsb i;
    public float j;
    public boolean k;
    public final /* synthetic */ gd1 l;

    public fd1(gd1 gd1Var, int i) {
        this.l = gd1Var;
        this.c = new z51(gd1Var);
        n63 n63Var = n63.h;
        this.d = new zm(gd1Var, 0L, 260L, n63Var);
        this.e = new zm(gd1Var, 0L, 260L, n63Var);
        this.f = new RectF();
        this.a = i;
        this.b = gd1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = ul.M(30.0f);
        int i = this.a;
        gd1 gd1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(ul.M(8.0f) + f, (gd1Var.h - ul.M(8.0f)) - f);
        }
        return (M / 2.0f) + gd1Var.n + ul.M(8.0f);
    }

    public final void b(String str) {
        hsb hsbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        gd1 gd1Var = this.l;
        if (str == null) {
            hsbVar = null;
        } else {
            hsb hsbVar2 = new hsb(str, 14.0f, ul.o());
            hsbVar2.p = f10.d(110.0f, gd1Var.getWidth(), ul.M(40.0f));
            hsbVar = hsbVar2;
        }
        this.h = hsbVar;
        gd1Var.invalidate();
    }
}
