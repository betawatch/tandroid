// default package

import android.os.Handler;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cd3 implements xt3 {
    public final vt3 a;
    public st3 b;
    public boolean c;
    public final /* synthetic */ ed3 d;

    public cd3(ed3 ed3Var, vt3 vt3Var) {
        this.d = ed3Var;
        this.a = vt3Var;
    }

    @Override // xt3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        nkc.X(handler, new je2(this, (byte) 28));
    }
}
