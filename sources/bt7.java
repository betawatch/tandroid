// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class bt7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ ly2 c;

    public bt7(ly2 ly2Var, ad3 ad3Var, Executor executor) {
        this.c = ly2Var;
        this.a = new WeakReference(ad3Var);
        this.b = executor;
    }
}
