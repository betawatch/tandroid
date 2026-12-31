// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class p7g implements RequestTimeDelegate {
    public final /* synthetic */ r7g a;
    public final /* synthetic */ q7g b;

    public /* synthetic */ p7g(r7g r7gVar, q7g q7gVar) {
        this.a = r7gVar;
        this.b = q7gVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        pm.h3(new nx9((Object) this.a, (Object) this.b, j, (byte) 21));
    }
}
