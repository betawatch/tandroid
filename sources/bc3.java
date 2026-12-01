// default package

import android.os.Handler;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bc3 implements ws3 {
    public final us3 a;
    public rs3 b;
    public boolean c;
    public final /* synthetic */ cc3 d;

    public bc3(cc3 cc3Var, us3 us3Var) {
        this.d = cc3Var;
        this.a = us3Var;
    }

    @Override // ws3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        jhc.X(handler, new od2(this, (byte) 28));
    }
}
