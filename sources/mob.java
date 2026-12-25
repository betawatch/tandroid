// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class mob implements dxc {
    public final /* synthetic */ nob a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ mob(nob nobVar, boolean z, int i, List list) {
        this.a = nobVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // dxc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
