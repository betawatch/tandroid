// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mpi {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ mpi(ll2 ll2Var) {
        this.a = (Boolean) ll2Var.b;
        this.b = (Boolean) ll2Var.c;
        this.c = (Boolean) ll2Var.d;
        this.d = (Boolean) ll2Var.e;
        this.e = (Boolean) ll2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mpi)) {
            return false;
        }
        mpi mpiVar = (mpi) obj;
        return y5i.a(this.a, mpiVar.a) && y5i.a(this.b, mpiVar.b) && y5i.a(this.c, mpiVar.c) && y5i.a(this.d, mpiVar.d) && y5i.a(this.e, mpiVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
