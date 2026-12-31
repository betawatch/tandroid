// default package

import android.os.Handler;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h60 {
    public final Handler a;
    public final g60 b;
    public final /* synthetic */ i60 c;

    public h60(i60 i60Var) {
        this.c = i60Var;
        Handler r = pjf.r(null);
        this.a = r;
        g60 g60Var = new g60(this);
        this.b = g60Var;
        i60Var.a.registerStreamEventCallback(new f60(r, (byte) 0), g60Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
