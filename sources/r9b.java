// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r9b implements ogc {
    public final /* synthetic */ s9b a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ r9b(s9b s9bVar, boolean z, int i, List list) {
        this.a = s9bVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // ogc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
