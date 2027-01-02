// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o5h {
    public final oii a;
    public final Boolean b;
    public final mpi c;

    public /* synthetic */ o5h(mlf mlfVar) {
        this.a = (oii) mlfVar.b;
        this.b = (Boolean) mlfVar.c;
        this.c = (mpi) mlfVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o5h)) {
            return false;
        }
        o5h o5hVar = (o5h) obj;
        return y5i.a(this.a, o5hVar.a) && y5i.a(this.b, o5hVar.b) && y5i.a(null, null) && y5i.a(this.c, o5hVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
