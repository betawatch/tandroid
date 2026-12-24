// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lpb implements lyc {
    public final /* synthetic */ mpb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ lpb(mpb mpbVar, boolean z, int i, List list) {
        this.a = mpbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // lyc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
