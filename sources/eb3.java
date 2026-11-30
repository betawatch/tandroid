// default package

import android.os.Handler;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class eb3 implements yr3 {
    public final wr3 a;
    public tr3 b;
    public boolean c;
    public final /* synthetic */ fb3 d;

    public eb3(fb3 fb3Var, wr3 wr3Var) {
        this.d = fb3Var;
        this.a = wr3Var;
    }

    @Override // yr3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        xec.X(handler, new ee2(this, (byte) 26));
    }
}
