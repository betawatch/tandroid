// default package

import android.os.Handler;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class bc3 implements vs3 {
    public final ts3 a;
    public qs3 b;
    public boolean c;
    public final /* synthetic */ cc3 d;

    public bc3(cc3 cc3Var, ts3 ts3Var) {
        this.d = cc3Var;
        this.a = ts3Var;
    }

    @Override // vs3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        mhc.X(handler, new od2(this, (byte) 28));
    }
}
