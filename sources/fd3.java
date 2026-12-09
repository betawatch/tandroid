// default package

import android.os.Handler;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fd3 implements zt3 {
    public final xt3 a;
    public ut3 b;
    public boolean c;
    public final /* synthetic */ gd3 d;

    public fd3(gd3 gd3Var, xt3 xt3Var) {
        this.d = gd3Var;
        this.a = xt3Var;
    }

    @Override // zt3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        wkc.X(handler, new ed3(this, (byte) 0));
    }
}
