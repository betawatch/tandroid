// default package

import android.os.Looper;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oe6 {
    public final uk5 a;
    public volatile me6 b;

    public oe6(Looper looper, Object obj, String str) {
        this.a = new uk5(looper);
        z6f.i(obj, "Listener must not be null");
        z6f.f(str);
        this.b = new me6(obj, str);
    }

    public final void a(ne6 ne6Var) {
        this.a.execute(new tw4((Object) this, (Object) ne6Var, (byte) 15));
    }
}
