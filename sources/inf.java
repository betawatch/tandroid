// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class inf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r0b b;

    public /* synthetic */ inf(r0b r0bVar, byte b) {
        this.a = b;
        this.b = r0bVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
