// default package

import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d9c implements c9c {
    public final Set a;
    public final ta0 b;
    public final f9c c;

    public d9c(Set set, ta0 ta0Var, f9c f9cVar) {
        this.a = set;
        this.b = ta0Var;
        this.c = f9cVar;
    }

    public final e9c a(String str, z34 z34Var, w6c w6cVar) {
        Set set = this.a;
        if (set.contains(z34Var)) {
            return new e9c(this.b, str, z34Var, w6cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", z34Var, set));
    }
}
