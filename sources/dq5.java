// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class dq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public dq5(float f, int i, String str, String str2) {
        int i2 = lne.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dq5)) {
            return false;
        }
        dq5 dq5Var = (dq5) obj;
        return p1f.a(this.a, dq5Var.a) && Float.compare(this.b, dq5Var.b) == 0 && this.c == dq5Var.c && p1f.a(this.d, dq5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        myd mydVar = new myd(dq5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        ys9 ys9Var = new ys9(b, z);
        ((ys9) mydVar.d).d = ys9Var;
        mydVar.d = ys9Var;
        ys9Var.c = this.a;
        ys9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        pmd pmdVar = new pmd(b, z);
        ((ys9) mydVar.d).d = pmdVar;
        mydVar.d = pmdVar;
        pmdVar.c = valueOf;
        pmdVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        pmd pmdVar2 = new pmd(b, z);
        ((ys9) mydVar.d).d = pmdVar2;
        pmdVar2.c = valueOf2;
        pmdVar2.b = "index";
        ys9 ys9Var2 = new ys9(b, z);
        pmdVar2.d = ys9Var2;
        mydVar.d = ys9Var2;
        ys9Var2.c = this.d;
        ys9Var2.b = "mid";
        return mydVar.toString();
    }
}
