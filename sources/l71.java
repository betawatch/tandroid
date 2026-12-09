// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l71 extends na {
    public final d71 c;

    public l71(int i, d71 d71Var) {
        super(i, false);
        this.c = d71Var;
    }

    public final boolean equals(Object obj) {
        d71 d71Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || l71.class != obj.getClass()) {
            return false;
        }
        l71 l71Var = (l71) obj;
        if (this.a != l71Var.a) {
            return false;
        }
        d71 d71Var2 = this.c;
        return d71Var2 == null || (d71Var = l71Var.c) == null || d71Var2.a == d71Var.a;
    }
}
