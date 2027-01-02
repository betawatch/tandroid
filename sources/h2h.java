// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h2h {
    public final z5i a;
    public final Boolean b;
    public final mai c;

    public /* synthetic */ h2h(mlf mlfVar) {
        this.a = (z5i) mlfVar.b;
        this.b = (Boolean) mlfVar.c;
        this.c = (mai) mlfVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h2h)) {
            return false;
        }
        h2h h2hVar = (h2h) obj;
        return y5i.a(this.a, h2hVar.a) && y5i.a(this.b, h2hVar.b) && y5i.a(null, null) && y5i.a(this.c, h2hVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
