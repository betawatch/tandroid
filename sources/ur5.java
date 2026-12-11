// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ur5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ur5(float f, int i, String str, String str2) {
        int i2 = rpe.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ur5)) {
            return false;
        }
        ur5 ur5Var = (ur5) obj;
        return d4f.a(this.a, ur5Var.a) && Float.compare(this.b, ur5Var.b) == 0 && this.c == ur5Var.c && d4f.a(this.d, ur5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        r0e r0eVar = new r0e(ur5.class.getSimpleName(), (byte) 1);
        byte b = 28;
        boolean z = false;
        op9 op9Var = new op9(b, z);
        ((op9) r0eVar.d).d = op9Var;
        r0eVar.d = op9Var;
        op9Var.c = this.a;
        op9Var.b = "text";
        String valueOf = String.valueOf(this.b);
        wod wodVar = new wod(b, z);
        ((op9) r0eVar.d).d = wodVar;
        r0eVar.d = wodVar;
        wodVar.c = valueOf;
        wodVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        wod wodVar2 = new wod(b, z);
        ((op9) r0eVar.d).d = wodVar2;
        wodVar2.c = valueOf2;
        wodVar2.b = "index";
        op9 op9Var2 = new op9(b, z);
        wodVar2.d = op9Var2;
        r0eVar.d = op9Var2;
        op9Var2.c = this.d;
        op9Var2.b = "mid";
        return r0eVar.toString();
    }
}
