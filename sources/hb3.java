// default package

import android.os.Handler;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hb3 implements bs3 {
    public final zr3 a;
    public wr3 b;
    public boolean c;
    public final /* synthetic */ ib3 d;

    public hb3(ib3 ib3Var, zr3 zr3Var) {
        this.d = ib3Var;
        this.a = zr3Var;
    }

    @Override // bs3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        egc.X(handler, new fe2(this, (byte) 26));
    }
}
