// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lp7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ vx2 c;

    public lp7(vx2 vx2Var, jc3 jc3Var, Executor executor) {
        this.c = vx2Var;
        this.a = new WeakReference(jc3Var);
        this.b = executor;
    }
}
