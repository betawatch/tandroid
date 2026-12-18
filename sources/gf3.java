// default package

import android.os.Handler;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gf3 implements cx3 {
    public final ax3 a;
    public xw3 b;
    public boolean c;
    public final /* synthetic */ hf3 d;

    public gf3(hf3 hf3Var, ax3 ax3Var) {
        this.d = hf3Var;
        this.a = ax3Var;
    }

    @Override // cx3
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        ovc.c0(handler, new og2(this, (byte) 27));
    }
}
