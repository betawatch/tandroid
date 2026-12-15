// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class upc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public upc(wpc wpcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = wpcVar.b;
        this.b = wpcVar.i;
        this.c = wpcVar.j;
        arrayList.add(wpcVar);
    }

    public final wpc a() {
        ArrayList arrayList = this.d;
        wpc wpcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wpc wpcVar2 = (wpc) obj;
            if (wpcVar2.b()) {
                return wpcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wpc wpcVar3 = (wpc) arrayList.get(i2);
            if (wpcVar3.k < j && xpc.C0(wpcVar3.m)) {
                j = wpcVar3.k;
                wpcVar = wpcVar3;
            }
        }
        return wpcVar != null ? wpcVar : (wpc) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? uv7.O3 : Math.abs(min + (-144)) < 55 ? uv7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = joa.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + ki6.M0(2131746092, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + ki6.M0(2131746092, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(bm.j0((long) ((wpc) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((wpc) arrayList.get(0)).m != null) {
            str2 = ", " + ((wpc) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
