// default package

import android.os.Looper;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class d96 {
    public final lf5 a;
    public volatile b96 b;

    public d96(Looper looper, Object obj, String str) {
        this.a = new lf5(looper);
        vye.i(obj, "Listener must not be null");
        vye.f(str);
        this.b = new b96(obj, str);
    }

    public final void a(c96 c96Var) {
        this.a.execute(new ut4((Object) this, (Object) c96Var, (byte) 15));
    }
}
