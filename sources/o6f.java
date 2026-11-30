// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o6f implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ena b;

    public /* synthetic */ o6f(ena enaVar, byte b) {
        this.a = b;
        this.b = enaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
