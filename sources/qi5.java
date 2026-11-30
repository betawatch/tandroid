// default package

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qi5 implements jv9 {
    public final int a;
    public final ui5 b;
    public int c = -1;

    public qi5(ui5 ui5Var, int i) {
        this.b = ui5Var;
        this.a = i;
    }

    @Override // jv9
    public final int a() {
        return 0;
    }

    public final void b() {
        yye.f(this.c == -1);
        ui5 ui5Var = this.b;
        ui5Var.g();
        ui5Var.b0.getClass();
        int[] iArr = ui5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (ui5Var.a0.contains(ui5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = ui5Var.e0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean c() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // jv9
    public final void g() {
        int i = this.c;
        ui5 ui5Var = this.b;
        if (i == -2) {
            ui5Var.g();
            throw new fl2(me4.y("Unable to bind a sample queue to TrackGroup with MIME type ", ui5Var.Z.a(this.a).d[0].t, "."));
        }
        if (i == -1) {
            ui5Var.B();
        } else if (i != -3) {
            ui5Var.B();
            ui5Var.M[i].C();
        }
    }

    @Override // jv9
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        ip4 ip4Var;
        if (this.c == -3) {
            ba3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            ui5 ui5Var = this.b;
            ArrayList arrayList = ui5Var.E;
            if (!ui5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((uh5) arrayList.get(i4)).w;
                        int length = ui5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (ui5Var.e0[i6] && ui5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    xec.Y(0, i4, arrayList);
                    uh5 uh5Var = (uh5) arrayList.get(0);
                    ip4 ip4Var2 = uh5Var.d;
                    if (!ip4Var2.equals(ui5Var.X)) {
                        ui5Var.w.i(ui5Var.b, ip4Var2, uh5Var.e, uh5Var.f, uh5Var.h);
                    }
                    ui5Var.X = ip4Var2;
                }
                if (arrayList.isEmpty() || ((uh5) arrayList.get(0)).h()) {
                    int F = ui5Var.M[i2].F(vn4Var, ba3Var, i, ui5Var.k0);
                    if (F == -5) {
                        ip4 ip4Var3 = (ip4) vn4Var.c;
                        ip4Var3.getClass();
                        if (i2 == ui5Var.S) {
                            int b = vse.b(ui5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((uh5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                ip4Var = ((uh5) arrayList.get(i3)).d;
                            } else {
                                ip4Var = ui5Var.W;
                                ip4Var.getClass();
                            }
                            ip4Var3 = ip4Var3.d(ip4Var);
                        }
                        vn4Var.c = ip4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }

    @Override // jv9
    public final boolean k() {
        if (this.c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i = this.c;
        ui5 ui5Var = this.b;
        return !ui5Var.z() && ui5Var.M[i].A(ui5Var.k0);
    }

    @Override // jv9
    public final int o(long j) {
        Object next;
        Object obj;
        if (!c()) {
            return 0;
        }
        int i = this.c;
        ui5 ui5Var = this.b;
        if (ui5Var.z()) {
            return 0;
        }
        ti5 ti5Var = ui5Var.M[i];
        int x = ti5Var.x(j, ui5Var.k0);
        ArrayList arrayList = ui5Var.E;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = b00.g(1, arrayList);
            }
            obj = null;
        } else {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            }
            obj = null;
        }
        uh5 uh5Var = (uh5) obj;
        if (uh5Var != null && !uh5Var.h()) {
            x = Math.min(x, uh5Var.g(i) - ti5Var.v());
        }
        ti5Var.L(x);
        return x;
    }
}
