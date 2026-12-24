// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class kd1 {
    public final int a;
    public final Drawable b;
    public final b61 c;
    public final gn d;
    public final gn e;
    public final RectF f;
    public String g;
    public dxb h;
    public dxb i;
    public float j;
    public boolean k;
    public final /* synthetic */ ld1 l;

    public kd1(ld1 ld1Var, int i) {
        this.l = ld1Var;
        this.c = new b61(ld1Var);
        a73 a73Var = a73.h;
        this.d = new gn(ld1Var, 0L, 260L, a73Var);
        this.e = new gn(ld1Var, 0L, 260L, a73Var);
        this.f = new RectF();
        this.a = i;
        this.b = ld1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = bm.M(30.0f);
        int i = this.a;
        ld1 ld1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(bm.M(8.0f) + f, (ld1Var.h - bm.M(8.0f)) - f);
        }
        return (M / 2.0f) + ld1Var.n + bm.M(8.0f);
    }

    public final void b(String str) {
        dxb dxbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ld1 ld1Var = this.l;
        if (str == null) {
            dxbVar = null;
        } else {
            dxb dxbVar2 = new dxb(str, 14.0f, bm.o());
            dxbVar2.p = o40.d(110.0f, ld1Var.getWidth(), bm.M(40.0f));
            dxbVar = dxbVar2;
        }
        this.h = dxbVar;
        ld1Var.invalidate();
    }
}
