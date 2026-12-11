// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class i90 extends as2 {
    public final db0 a;

    public i90(db0 db0Var) {
        zr2 zr2Var = zr2.a;
        this.a = db0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof as2)) {
            return false;
        }
        if (!this.a.equals(((i90) ((as2) obj)).a)) {
            return false;
        }
        Object obj2 = zr2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ zr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + zr2.a + "}";
    }
}
