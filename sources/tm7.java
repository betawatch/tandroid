// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tm7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ hw2 c;

    public tm7(hw2 hw2Var, ta3 ta3Var, Executor executor) {
        this.c = hw2Var;
        this.a = new WeakReference(ta3Var);
        this.b = executor;
    }
}
