// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mz4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final ti2 e;

    public mz4(String str, String str2, String str3, String str4, ti2 ti2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = ti2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mz4)) {
            return false;
        }
        mz4 mz4Var = (mz4) obj;
        return this.a.equals(mz4Var.a) && this.b.equals(mz4Var.b) && this.c.equals(mz4Var.c) && this.d.equals(mz4Var.d) && this.e == mz4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
