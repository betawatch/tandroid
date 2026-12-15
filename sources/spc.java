// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class spc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public spc(upc upcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = upcVar.b;
        this.b = upcVar.i;
        this.c = upcVar.j;
        arrayList.add(upcVar);
    }

    public final upc a() {
        ArrayList arrayList = this.d;
        upc upcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            upc upcVar2 = (upc) obj;
            if (upcVar2.b()) {
                return upcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            upc upcVar3 = (upc) arrayList.get(i2);
            if (upcVar3.k < j && vpc.C0(upcVar3.m)) {
                j = upcVar3.k;
                upcVar = upcVar3;
            }
        }
        return upcVar != null ? upcVar : (upc) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? sv7.O3 : Math.abs(min + (-144)) < 55 ? sv7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = hoa.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + ii6.M0(2131746092, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + ii6.M0(2131746092, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(bm.j0((long) ((upc) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((upc) arrayList.get(0)).m != null) {
            str2 = ", " + ((upc) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
