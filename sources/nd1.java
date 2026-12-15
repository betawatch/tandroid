// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class nd1 {
    public final int a;
    public final Drawable b;
    public final e61 c;
    public final gn d;
    public final gn e;
    public final RectF f;
    public String g;
    public mub h;
    public mub i;
    public float j;
    public boolean k;
    public final /* synthetic */ od1 l;

    public nd1(od1 od1Var, int i) {
        this.l = od1Var;
        this.c = new e61(od1Var);
        f73 f73Var = f73.h;
        this.d = new gn(od1Var, 0L, 260L, f73Var);
        this.e = new gn(od1Var, 0L, 260L, f73Var);
        this.f = new RectF();
        this.a = i;
        this.b = od1Var.getContext().getResources().getDrawable(i < 0 ? R.drawable.caption_arrow_up : R.drawable.caption_arrow_down).mutate();
    }

    public final float a() {
        float M = bm.M(30.0f);
        int i = this.a;
        od1 od1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(bm.M(8.0f) + f, (od1Var.h - bm.M(8.0f)) - f);
        }
        return (M / 2.0f) + od1Var.n + bm.M(8.0f);
    }

    public final void b(String str) {
        mub mubVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        od1 od1Var = this.l;
        if (str == null) {
            mubVar = null;
        } else {
            mub mubVar2 = new mub(str, 14.0f, bm.o());
            mubVar2.p = o40.d(110.0f, od1Var.getWidth(), bm.M(40.0f));
            mubVar = mubVar2;
        }
        this.h = mubVar;
        od1Var.invalidate();
    }
}
