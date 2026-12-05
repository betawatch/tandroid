// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class q9c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final f9c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = wjc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public q9c(f9c f9cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = f9cVar.a;
        this.a = i2;
        boolean z2 = false;
        q4f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = f9cVar;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q9c.class != obj.getClass()) {
            return false;
        }
        q9c q9cVar = (q9c) obj;
        return this.c == q9cVar.c && this.b.equals(q9cVar.b) && Arrays.equals(this.d, q9cVar.d) && Arrays.equals(this.e, q9cVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
