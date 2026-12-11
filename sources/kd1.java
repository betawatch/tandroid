// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class kd1 {
    public final int a;
    public final Drawable b;
    public final e61 c;
    public final fn d;
    public final fn e;
    public final RectF f;
    public String g;
    public ysb h;
    public ysb i;
    public float j;
    public boolean k;
    public final /* synthetic */ ld1 l;

    public kd1(ld1 ld1Var, int i) {
        this.l = ld1Var;
        this.c = new e61(ld1Var);
        r63 r63Var = r63.h;
        this.d = new fn(ld1Var, 0L, 260L, r63Var);
        this.e = new fn(ld1Var, 0L, 260L, r63Var);
        this.f = new RectF();
        this.a = i;
        this.b = ld1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = am.M(30.0f);
        int i = this.a;
        ld1 ld1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(am.M(8.0f) + f, (ld1Var.h - am.M(8.0f)) - f);
        }
        return (M / 2.0f) + ld1Var.n + am.M(8.0f);
    }

    public final void b(String str) {
        ysb ysbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ld1 ld1Var = this.l;
        if (str == null) {
            ysbVar = null;
        } else {
            ysb ysbVar2 = new ysb(str, 14.0f, am.o());
            ysbVar2.p = j10.d(110.0f, ld1Var.getWidth(), am.M(40.0f));
            ysbVar = ysbVar2;
        }
        this.h = ysbVar;
        ld1Var.invalidate();
    }
}
