// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mmd implements RequestTimeDelegate {
    public final /* synthetic */ omd a;
    public final /* synthetic */ nmd b;

    public /* synthetic */ mmd(omd omdVar, nmd nmdVar) {
        this.a = omdVar;
        this.b = nmdVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        cn.g3(new wya((Object) this.a, (Object) this.b, j, (byte) 20));
    }
}
