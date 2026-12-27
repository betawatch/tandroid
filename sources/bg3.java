// default package

import android.os.Handler;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bg3 implements dy3 {
    public final by3 a;
    public yx3 b;
    public boolean c;
    public final /* synthetic */ cg3 d;

    public bg3(cg3 cg3Var, by3 by3Var) {
        this.d = cg3Var;
        this.a = by3Var;
    }

    @Override // dy3
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        ufe.c0(handler, new ag3((Object) this, (byte) 0));
    }
}
