// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m40 {
    public static final m40 e = new m40(-1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public m40(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = t7f.P(i3) ? t7f.w(i3) * i2 : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m40)) {
            return false;
        }
        m40 m40Var = (m40) obj;
        return this.a == m40Var.a && this.b == m40Var.b && this.c == m40Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        return "AudioFormat[sampleRate=" + this.a + ", channelCount=" + this.b + ", encoding=" + this.c + ']';
    }

    public m40(dt4 dt4Var) {
        this(dt4Var.P, dt4Var.N, dt4Var.Q);
    }
}
