// default package

import android.os.Handler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g60 {
    public final Handler a;
    public final f60 b;
    public final /* synthetic */ h60 c;

    public g60(h60 h60Var) {
        this.c = h60Var;
        Handler r = ojf.r(null);
        this.a = r;
        f60 f60Var = new f60(this);
        this.b = f60Var;
        h60Var.a.registerStreamEventCallback(new e60(r, (byte) 0), f60Var);
    }

    public final void a() {
        this.c.a.unregisterStreamEventCallback(this.b);
        this.a.removeCallbacksAndMessages(null);
    }
}
