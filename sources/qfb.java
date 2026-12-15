// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class qfb implements rmc {
    public final /* synthetic */ rfb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ qfb(rfb rfbVar, boolean z, int i, List list) {
        this.a = rfbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // rmc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
