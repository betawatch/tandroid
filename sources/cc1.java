// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class cc1 {
    public final int a;
    public final Drawable b;
    public final w41 c;
    public final lm d;
    public final lm e;
    public final RectF f;
    public String g;
    public enb h;
    public enb i;
    public float j;
    public boolean k;
    public final /* synthetic */ dc1 l;

    public cc1(dc1 dc1Var, int i) {
        this.l = dc1Var;
        this.c = new w41(dc1Var);
        t43 t43Var = t43.h;
        this.d = new lm(dc1Var, 0L, 260L, t43Var);
        this.e = new lm(dc1Var, 0L, 260L, t43Var);
        this.f = new RectF();
        this.a = i;
        this.b = dc1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = gl.M(30.0f);
        int i = this.a;
        dc1 dc1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(gl.M(8.0f) + f, (dc1Var.h - gl.M(8.0f)) - f);
        }
        return (M / 2.0f) + dc1Var.n + gl.M(8.0f);
    }

    public final void b(String str) {
        enb enbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        dc1 dc1Var = this.l;
        if (str == null) {
            enbVar = null;
        } else {
            enb enbVar2 = new enb(str, 14.0f, gl.o());
            enbVar2.p = b00.d(110.0f, dc1Var.getWidth(), gl.M(40.0f));
            enbVar = enbVar2;
        }
        this.h = enbVar;
        dc1Var.invalidate();
    }
}
