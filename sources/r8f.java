// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
