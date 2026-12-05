// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class edb implements gkc {
    public final /* synthetic */ fdb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ edb(fdb fdbVar, boolean z, int i, List list) {
        this.a = fdbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // gkc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
