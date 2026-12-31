// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g6f extends na {
    public final fyb c;

    public g6f(int i, fyb fybVar) {
        super(i, true);
        this.c = fybVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g6f.class == obj.getClass()) {
            g6f g6fVar = (g6f) obj;
            int i = this.a;
            if (i == g6fVar.a && i == 0 && this.c.id == g6fVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
