// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class r5f implements RequestTimeDelegate {
    public final /* synthetic */ t5f a;
    public final /* synthetic */ s5f b;

    public /* synthetic */ r5f(t5f t5fVar, s5f s5fVar) {
        this.a = t5fVar;
        this.b = s5fVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        an.h3(new nya(this.a, this.b, j, (byte) 20));
    }
}
