// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kai implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dha b;

    public /* synthetic */ kai(dha dhaVar, byte b) {
        this.a = b;
        this.b = dhaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
