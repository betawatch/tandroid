// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i6f extends na {
    public final xvb c;

    public i6f(int i, xvb xvbVar) {
        super(i, true);
        this.c = xvbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i6f.class == obj.getClass()) {
            i6f i6fVar = (i6f) obj;
            int i = this.a;
            if (i == i6fVar.a && i == 0 && this.c.id == i6fVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
