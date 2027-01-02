// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kc2 {
    public pwb a;
    public boolean b;
    public float c;

    public kc2(pwb pwbVar, boolean z) {
        this.a = pwbVar;
        this.b = z;
    }

    public final void a(int i, int i2, jc2 jc2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (vb5.t5 || jc2Var.f.size() % 2 != 1) {
                return;
            }
            jc2Var.D();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kc2.class == obj.getClass()) {
            kc2 kc2Var = (kc2) obj;
            if (this.b == kc2Var.b && n57.G1(this.a.peer) == n57.G1(kc2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
