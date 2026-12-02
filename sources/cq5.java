// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class cq5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public cq5(float f, int i, String str, String str2) {
        int i2 = mne.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cq5)) {
            return false;
        }
        cq5 cq5Var = (cq5) obj;
        return q1f.a(this.a, cq5Var.a) && Float.compare(this.b, cq5Var.b) == 0 && this.c == cq5Var.c && q1f.a(this.d, cq5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        boolean z = false;
        nyd nydVar = new nyd(cq5.class.getSimpleName(), (byte) 0);
        byte b = 27;
        ys9 ys9Var = new ys9(b, z);
        ((ys9) nydVar.d).d = ys9Var;
        nydVar.d = ys9Var;
        ys9Var.c = this.a;
        ys9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        qmd qmdVar = new qmd(b, z);
        ((ys9) nydVar.d).d = qmdVar;
        nydVar.d = qmdVar;
        qmdVar.c = valueOf;
        qmdVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        qmd qmdVar2 = new qmd(b, z);
        ((ys9) nydVar.d).d = qmdVar2;
        qmdVar2.c = valueOf2;
        qmdVar2.b = "index";
        ys9 ys9Var2 = new ys9(b, z);
        qmdVar2.d = ys9Var2;
        nydVar.d = ys9Var2;
        ys9Var2.c = this.d;
        ys9Var2.b = "mid";
        return nydVar.toString();
    }
}
