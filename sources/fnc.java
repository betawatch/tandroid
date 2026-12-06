// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fnc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public fnc(hnc hncVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = hncVar.b;
        this.b = hncVar.i;
        this.c = hncVar.j;
        arrayList.add(hncVar);
    }

    public final hnc a() {
        ArrayList arrayList = this.d;
        hnc hncVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hnc hncVar2 = (hnc) obj;
            if (hncVar2.b()) {
                return hncVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            hnc hncVar3 = (hnc) arrayList.get(i2);
            if (hncVar3.k < j && inc.C0(hncVar3.m)) {
                j = hncVar3.k;
                hncVar = hncVar3;
            }
        }
        return hncVar != null ? hncVar : (hnc) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? yt7.O3 : Math.abs(min + (-144)) < 55 ? yt7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = fma.M0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + fg6.M0(2131746125, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + fg6.M0(2131746125, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(ul.j0((long) ((hnc) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((hnc) arrayList.get(0)).m != null) {
            str2 = ", " + ((hnc) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
