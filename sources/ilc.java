// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ilc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public ilc(klc klcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = klcVar.b;
        this.b = klcVar.i;
        this.c = klcVar.j;
        arrayList.add(klcVar);
    }

    public final klc a() {
        ArrayList arrayList = this.d;
        klc klcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            klc klcVar2 = (klc) obj;
            if (klcVar2.b()) {
                return klcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            klc klcVar3 = (klc) arrayList.get(i2);
            if (klcVar3.k < j && llc.C0(klcVar3.m)) {
                j = klcVar3.k;
                klcVar = klcVar3;
            }
        }
        return klcVar != null ? klcVar : (klc) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? ds7.O3 : Math.abs(min + (-144)) < 55 ? ds7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = lka.M0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + of6.M0(2131746164, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + of6.M0(2131746164, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(ol.j0((long) ((klc) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((klc) arrayList.get(0)).m != null) {
            str2 = ", " + ((klc) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
