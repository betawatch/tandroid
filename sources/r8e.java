// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class r8e extends x43 {
    public final wm7 b;

    public r8e(wm7 wm7Var) {
        super((byte) 4);
        this.b = wm7Var;
    }

    @Override // x43
    public final Object a(Object obj) {
        ss5 ss5Var = (ss5) obj;
        Context b = this.b.b();
        c65.b.getClass();
        return new qre(ss5Var, v65.a(b) >= 204700000 ? new uyc(b, ss5Var) : new z41(b, ss5Var), rkf.c());
    }
}
