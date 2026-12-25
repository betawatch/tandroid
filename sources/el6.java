// default package

import android.os.Looper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class el6 {
    public final uq5 a;
    public volatile cl6 b;

    public el6(Looper looper, Object obj, String str) {
        this.a = new uq5(looper);
        rjf.i(obj, "Listener must not be null");
        rjf.f(str);
        this.b = new cl6(obj, str);
    }

    public final void a(dl6 dl6Var) {
        this.a.execute(new dde((Object) this, (Object) dl6Var, (byte) 13));
    }
}
