// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mhd implements wo {
    public static final mhd c;
    public final boolean a;
    public final String b;

    static {
        qec qecVar = new qec((byte) 10, false);
        qecVar.b = Boolean.FALSE;
        c = new mhd(qecVar);
    }

    public mhd(qec qecVar) {
        this.a = ((Boolean) qecVar.b).booleanValue();
        this.b = (String) qecVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mhd)) {
            return false;
        }
        mhd mhdVar = (mhd) obj;
        return d4f.a(null, null) && this.a == mhdVar.a && d4f.a(this.b, mhdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
