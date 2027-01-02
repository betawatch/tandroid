// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jx2 {
    public final ix2 a;
    public long b;
    public boolean c;
    public final w82 d = new w82(this, (byte) 21);

    public jx2(ix2 ix2Var) {
        this.a = ix2Var;
    }

    public final void a(long j) {
        if (this.c && this.b == j) {
            return;
        }
        this.b = j;
        if (j <= 0) {
            b();
            return;
        }
        this.c = true;
        w82 w82Var = this.d;
        pm.r(w82Var);
        pm.i3(w82Var, 1000L);
    }

    public final void b() {
        this.c = false;
        pm.r(this.d);
    }
}
