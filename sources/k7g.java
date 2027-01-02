// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class k7g implements RequestTimeDelegate {
    public final /* synthetic */ m7g a;
    public final /* synthetic */ l7g b;

    public /* synthetic */ k7g(m7g m7gVar, l7g l7gVar) {
        this.a = m7gVar;
        this.b = l7gVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        pm.h3(new ft9((Object) this.a, (Object) this.b, j, (byte) 21));
    }
}
