// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r30 {
    public final ip4 a;
    public final kp5 b;
    public final qub c;
    public final z07 d;

    public r30(hba hbaVar) {
        this.a = (ip4) hbaVar.a;
        this.b = (kp5) hbaVar.b;
        this.c = (qub) hbaVar.c;
        this.d = (z07) hbaVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r30)) {
            return false;
        }
        r30 r30Var = (r30) obj;
        return this.a.equals(r30Var.a) && Objects.equals(this.b, r30Var.b) && this.c.equals(r30Var.c) && Objects.equals(this.d, r30Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        kp5 kp5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (kp5Var == null ? 0 : kp5Var.hashCode())) * 31)) * 31;
        z07 z07Var = this.d;
        return hashCode2 + (z07Var != null ? z07Var.hashCode() : 0);
    }
}
