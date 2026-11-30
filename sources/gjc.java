// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gjc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public gjc(ijc ijcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = ijcVar.b;
        this.b = ijcVar.i;
        this.c = ijcVar.j;
        arrayList.add(ijcVar);
    }

    public final ijc a() {
        ArrayList arrayList = this.d;
        ijc ijcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ijc ijcVar2 = (ijc) obj;
            if (ijcVar2.b()) {
                return ijcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ijc ijcVar3 = (ijc) arrayList.get(i2);
            if (ijcVar3.k < j && jjc.C0(ijcVar3.m)) {
                j = ijcVar3.k;
                ijcVar = ijcVar3;
            }
        }
        return ijcVar != null ? ijcVar : (ijc) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? lq7.O3 : Math.abs(min + (-144)) < 55 ? lq7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = qia.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + xd6.M0(2131746169, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + xd6.M0(2131746169, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(hl.j0((long) ((ijc) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((ijc) arrayList.get(0)).m != null) {
            str2 = ", " + ((ijc) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
