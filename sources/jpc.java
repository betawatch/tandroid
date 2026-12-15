// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jpc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public jpc(lpc lpcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = lpcVar.b;
        this.b = lpcVar.i;
        this.c = lpcVar.j;
        arrayList.add(lpcVar);
    }

    public final lpc a() {
        ArrayList arrayList = this.d;
        lpc lpcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lpc lpcVar2 = (lpc) obj;
            if (lpcVar2.b()) {
                return lpcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            lpc lpcVar3 = (lpc) arrayList.get(i2);
            if (lpcVar3.k < j && mpc.C0(lpcVar3.m)) {
                j = lpcVar3.k;
                lpcVar = lpcVar3;
            }
        }
        return lpcVar != null ? lpcVar : (lpc) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? ov7.O3 : Math.abs(min + (-144)) < 55 ? ov7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = doa.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + fi6.M0(2131746092, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + fi6.M0(2131746092, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(bm.j0((long) ((lpc) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((lpc) arrayList.get(0)).m != null) {
            str2 = ", " + ((lpc) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
