// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kr7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ fy2 c;

    public kr7(fy2 fy2Var, tc3 tc3Var, Executor executor) {
        this.c = fy2Var;
        this.a = new WeakReference(tc3Var);
        this.b = executor;
    }
}
