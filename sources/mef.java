// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mef implements wp {
    public static final mef c;
    public final boolean a;
    public final String b;

    static {
        m7b m7bVar = new m7b((byte) 14, false);
        m7bVar.b = Boolean.FALSE;
        c = new mef(m7bVar);
    }

    public mef(m7b m7bVar) {
        this.a = ((Boolean) m7bVar.b).booleanValue();
        this.b = (String) m7bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mef)) {
            return false;
        }
        mef mefVar = (mef) obj;
        return m1h.a(null, null) && this.a == mefVar.a && m1h.a(this.b, mefVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
