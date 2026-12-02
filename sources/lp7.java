// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
