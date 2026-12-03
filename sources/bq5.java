// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public bq5(float f, int i, String str, String str2) {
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
        if (!(obj instanceof bq5)) {
            return false;
        }
        bq5 bq5Var = (bq5) obj;
        return p1f.a(this.a, bq5Var.a) && Float.compare(this.b, bq5Var.b) == 0 && this.c == bq5Var.c && p1f.a(this.d, bq5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        myd mydVar = new myd(bq5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        xs9 xs9Var = new xs9(b, z);
        ((xs9) mydVar.d).d = xs9Var;
        mydVar.d = xs9Var;
        xs9Var.c = this.a;
        xs9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        pmd pmdVar = new pmd(b, z);
        ((xs9) mydVar.d).d = pmdVar;
        mydVar.d = pmdVar;
        pmdVar.c = valueOf;
        pmdVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        pmd pmdVar2 = new pmd(b, z);
        ((xs9) mydVar.d).d = pmdVar2;
        pmdVar2.c = valueOf2;
        pmdVar2.b = "index";
        xs9 xs9Var2 = new xs9(b, z);
        pmdVar2.d = xs9Var2;
        mydVar.d = xs9Var2;
        xs9Var2.c = this.d;
        xs9Var2.b = "mid";
        return mydVar.toString();
    }
}
