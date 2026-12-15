// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qpc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public qpc(spc spcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = spcVar.b;
        this.b = spcVar.i;
        this.c = spcVar.j;
        arrayList.add(spcVar);
    }

    public final spc a() {
        ArrayList arrayList = this.d;
        spc spcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            spc spcVar2 = (spc) obj;
            if (spcVar2.b()) {
                return spcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            spc spcVar3 = (spc) arrayList.get(i2);
            if (spcVar3.k < j && tpc.C0(spcVar3.m)) {
                j = spcVar3.k;
                spcVar = spcVar3;
            }
        }
        return spcVar != null ? spcVar : (spc) arrayList.get(0);
    }

    public final int b() {
        int min = Math.min(this.b, this.c);
        if (Math.abs(min - 2160) < 55) {
            return 2160;
        }
        if (Math.abs(min - 1440) < 55) {
            return 1440;
        }
        if (Math.abs(min - 1080) < 55) {
            return 1080;
        }
        if (Math.abs(min - 720) < 55) {
            return 720;
        }
        if (Math.abs(min - 480) < 55) {
            return 480;
        }
        if (Math.abs(min - 360) < 55) {
            return 360;
        }
        return Math.abs(min + (-240)) < 55 ? rv7.O3 : Math.abs(min + (-144)) < 55 ? rv7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = goa.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + hi6.M0(2131746092, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + hi6.M0(2131746092, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(bm.j0((long) ((spc) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((spc) arrayList.get(0)).m != null) {
            str2 = ", " + ((spc) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
