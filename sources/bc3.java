// default package

import android.os.Handler;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
