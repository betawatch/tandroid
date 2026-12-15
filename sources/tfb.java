// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tfb implements ymc {
    public final /* synthetic */ ufb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ tfb(ufb ufbVar, boolean z, int i, List list) {
        this.a = ufbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // ymc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
