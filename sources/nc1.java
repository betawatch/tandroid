// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class nc1 {
    public final int a;
    public final Drawable b;
    public final h51 c;
    public final lm d;
    public final lm e;
    public final RectF f;
    public String g;
    public upb h;
    public upb i;
    public float j;
    public boolean k;
    public final /* synthetic */ oc1 l;

    public nc1(oc1 oc1Var, int i) {
        this.l = oc1Var;
        this.c = new h51(oc1Var);
        q53 q53Var = q53.h;
        this.d = new lm(oc1Var, 0L, 260L, q53Var);
        this.e = new lm(oc1Var, 0L, 260L, q53Var);
        this.f = new RectF();
        this.a = i;
        this.b = oc1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = gl.M(30.0f);
        int i = this.a;
        oc1 oc1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(gl.M(8.0f) + f, (oc1Var.h - gl.M(8.0f)) - f);
        }
        return (M / 2.0f) + oc1Var.n + gl.M(8.0f);
    }

    public final void b(String str) {
        upb upbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        oc1 oc1Var = this.l;
        if (str == null) {
            upbVar = null;
        } else {
            upb upbVar2 = new upb(str, 14.0f, gl.o());
            upbVar2.p = m00.d(110.0f, oc1Var.getWidth(), gl.M(40.0f));
            upbVar = upbVar2;
        }
        this.h = upbVar;
        oc1Var.invalidate();
    }
}
