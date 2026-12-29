// default package

import android.os.Handler;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gd3 implements ev3 {
    public final cv3 a;
    public zu3 b;
    public boolean c;
    public final /* synthetic */ hd3 d;

    public gd3(hd3 hd3Var, cv3 cv3Var) {
        this.d = hd3Var;
        this.a = cv3Var;
    }

    @Override // ev3
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        lbf.c0(handler, new fd3((Object) this, (byte) 0));
    }
}
