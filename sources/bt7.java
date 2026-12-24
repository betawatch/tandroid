// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
