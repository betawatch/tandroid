// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n6f extends na {
    public final fyb c;

    public n6f(int i, fyb fybVar) {
        super(i, false);
        this.c = fybVar;
    }

    public final boolean equals(Object obj) {
        fyb fybVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || n6f.class != obj.getClass()) {
            return false;
        }
        n6f n6fVar = (n6f) obj;
        if (this.a != n6fVar.a) {
            return false;
        }
        fyb fybVar2 = this.c;
        return fybVar2 == null || (fybVar = n6fVar.c) == null || fybVar2.id == fybVar.id;
    }
}
