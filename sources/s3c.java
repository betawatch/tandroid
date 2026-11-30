// default package

import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s3c implements fd {
    public final /* synthetic */ u3c a;

    public /* synthetic */ s3c(u3c u3cVar) {
        this.a = u3cVar;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        x3c x3cVar = this.a.a;
        Iterator it = x3cVar.e.iterator();
        while (it.hasNext()) {
            x3cVar.Y(((Integer) it.next()).intValue());
        }
        x3cVar.e.clear();
        x3cVar.Z();
    }
}
