// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f3b implements yjf {
    public final /* synthetic */ g3b a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ f3b(g3b g3bVar, boolean z, int i, List list) {
        this.a = g3bVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // yjf
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
