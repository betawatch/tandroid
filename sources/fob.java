// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fob implements fge {
    public final /* synthetic */ gob a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ fob(gob gobVar, boolean z, int i, List list) {
        this.a = gobVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // fge
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
