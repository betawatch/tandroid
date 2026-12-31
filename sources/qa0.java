// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qa0 extends f03 {
    public final long a;
    public final String b;
    public final sa0 c;
    public final cb0 d;
    public final db0 e;
    public final hb0 f;

    public qa0(long j, String str, sa0 sa0Var, cb0 cb0Var, db0 db0Var, hb0 hb0Var) {
        this.a = j;
        this.b = str;
        this.c = sa0Var;
        this.d = cb0Var;
        this.e = db0Var;
        this.f = hb0Var;
    }

    public final pa0 a() {
        pa0 pa0Var = new pa0();
        pa0Var.b = this.a;
        pa0Var.c = this.b;
        pa0Var.d = this.c;
        pa0Var.e = this.d;
        pa0Var.f = this.e;
        pa0Var.g = this.f;
        pa0Var.a = (byte) 1;
        return pa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f03)) {
            return false;
        }
        qa0 qa0Var = (qa0) ((f03) obj);
        if (this.a != qa0Var.a || !this.b.equals(qa0Var.b) || !this.c.equals(qa0Var.c) || !this.d.equals(qa0Var.d)) {
            return false;
        }
        db0 db0Var = qa0Var.e;
        db0 db0Var2 = this.e;
        if (db0Var2 == null) {
            if (db0Var != null) {
                return false;
            }
        } else if (!db0Var2.equals(db0Var)) {
            return false;
        }
        hb0 hb0Var = qa0Var.f;
        hb0 hb0Var2 = this.f;
        return hb0Var2 == null ? hb0Var == null : hb0Var2.equals(hb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        db0 db0Var = this.e;
        int hashCode2 = (hashCode ^ (db0Var == null ? 0 : db0Var.hashCode())) * 1000003;
        hb0 hb0Var = this.f;
        return hashCode2 ^ (hb0Var != null ? hb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
