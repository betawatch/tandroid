// default package

import android.os.Handler;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jg3 implements ky3 {
    public final iy3 a;
    public fy3 b;
    public boolean c;
    public final /* synthetic */ lg3 d;

    public jg3(lg3 lg3Var, iy3 iy3Var) {
        this.d = lg3Var;
        this.a = iy3Var;
    }

    @Override // ky3
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        ayc.c0(handler, new mg2(this, (byte) 29));
    }
}
