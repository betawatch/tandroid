// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ef1 {
    public final int a;
    public final Drawable b;
    public final v71 c;
    public final io d;
    public final io e;
    public final RectF f;
    public String g;
    public z4c h;
    public z4c i;
    public float j;
    public boolean k;
    public final /* synthetic */ ff1 l;

    public ef1(ff1 ff1Var, int i) {
        this.l = ff1Var;
        this.c = new v71(ff1Var);
        m93 m93Var = m93.h;
        this.d = new io(ff1Var, 0L, 260L, m93Var);
        this.e = new io(ff1Var, 0L, 260L, m93Var);
        this.f = new RectF();
        this.a = i;
        this.b = ff1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = cn.M(30.0f);
        int i = this.a;
        ff1 ff1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(cn.M(8.0f) + f, (ff1Var.h - cn.M(8.0f)) - f);
        }
        return (M / 2.0f) + ff1Var.n + cn.M(8.0f);
    }

    public final void b(String str) {
        z4c z4cVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ff1 ff1Var = this.l;
        if (str == null) {
            z4cVar = null;
        } else {
            z4c z4cVar2 = new z4c(str, 14.0f, cn.o());
            z4cVar2.p = y50.d(110.0f, ff1Var.getWidth(), cn.M(40.0f));
            z4cVar = z4cVar2;
        }
        this.h = z4cVar;
        ff1Var.invalidate();
    }
}
