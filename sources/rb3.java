// default package

import android.os.Handler;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rb3 implements ot3 {
    public final mt3 a;
    public jt3 b;
    public boolean c;
    public final /* synthetic */ sb3 d;

    public rb3(sb3 sb3Var, mt3 mt3Var) {
        this.d = sb3Var;
        this.a = mt3Var;
    }

    @Override // ot3
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        pjf.c0(handler, new qb3((Object) this, (byte) 0));
    }
}
