// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class cc1 {
    public final int a;
    public final Drawable b;
    public final w41 c;
    public final mm d;
    public final mm e;
    public final RectF f;
    public String g;
    public mob h;
    public mob i;
    public float j;
    public boolean k;
    public final /* synthetic */ dc1 l;

    public cc1(dc1 dc1Var, int i) {
        this.l = dc1Var;
        this.c = new w41(dc1Var);
        v43 v43Var = v43.h;
        this.d = new mm(dc1Var, 0L, 260L, v43Var);
        this.e = new mm(dc1Var, 0L, 260L, v43Var);
        this.f = new RectF();
        this.a = i;
        this.b = dc1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = hl.M(30.0f);
        int i = this.a;
        dc1 dc1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(hl.M(8.0f) + f, (dc1Var.h - hl.M(8.0f)) - f);
        }
        return (M / 2.0f) + dc1Var.n + hl.M(8.0f);
    }

    public final void b(String str) {
        mob mobVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        dc1 dc1Var = this.l;
        if (str == null) {
            mobVar = null;
        } else {
            mob mobVar2 = new mob(str, 14.0f, hl.o());
            mobVar2.p = b00.d(110.0f, dc1Var.getWidth(), hl.M(40.0f));
            mobVar = mobVar2;
        }
        this.h = mobVar;
        dc1Var.invalidate();
    }
}
