// default package

import android.os.Handler;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fd3 implements dv3 {
    public final bv3 a;
    public yu3 b;
    public boolean c;
    public final /* synthetic */ gd3 d;

    public fd3(gd3 gd3Var, bv3 bv3Var) {
        this.d = gd3Var;
        this.a = bv3Var;
    }

    @Override // dv3
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        t7f.c0(handler, new ed3((Object) this, (byte) 0));
    }
}
