// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p6f extends na {
    public final xvb c;

    public p6f(int i, xvb xvbVar) {
        super(i, false);
        this.c = xvbVar;
    }

    public final boolean equals(Object obj) {
        xvb xvbVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || p6f.class != obj.getClass()) {
            return false;
        }
        p6f p6fVar = (p6f) obj;
        if (this.a != p6fVar.a) {
            return false;
        }
        xvb xvbVar2 = this.c;
        return xvbVar2 == null || (xvbVar = p6fVar.c) == null || xvbVar2.id == xvbVar.id;
    }
}
