// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class r8f implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ apa b;

    public /* synthetic */ r8f(apa apaVar, byte b) {
        this.a = b;
        this.b = apaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
