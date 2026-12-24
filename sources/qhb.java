// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qhb implements dqc {
    public final /* synthetic */ rhb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ qhb(rhb rhbVar, boolean z, int i, List list) {
        this.a = rhbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // dqc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
