// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class c4f implements RequestTimeDelegate {
    public final /* synthetic */ e4f a;
    public final /* synthetic */ d4f b;

    public /* synthetic */ c4f(e4f e4fVar, d4f d4fVar) {
        this.a = e4fVar;
        this.b = d4fVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        an.h3(new oxa(this.a, this.b, j, (byte) 20));
    }
}
