// default package

import android.os.Handler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ma3 implements es3 {
    public final cs3 a;
    public zr3 b;
    public boolean c;
    public final /* synthetic */ na3 d;

    public ma3(na3 na3Var, cs3 cs3Var) {
        this.d = na3Var;
        this.a = cs3Var;
    }

    @Override // es3
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        ojf.c0(handler, new la3(this, (byte) 0));
    }
}
