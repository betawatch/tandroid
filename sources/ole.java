// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ole {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public ole(qle qleVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = qleVar.b;
        this.b = qleVar.i;
        this.c = qleVar.j;
        arrayList.add(qleVar);
    }

    public final qle a() {
        ArrayList arrayList = this.d;
        qle qleVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qle qleVar2 = (qle) obj;
            if (qleVar2.b()) {
                return qleVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            qle qleVar3 = (qle) arrayList.get(i2);
            if (qleVar3.k < j && rle.D0(qleVar3.m)) {
                j = qleVar3.k;
                qleVar = qleVar3;
            }
        }
        return qleVar != null ? qleVar : (qle) arrayList.get(0);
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
        if (Math.abs(min - 240) < 55) {
            return 240;
        }
        return Math.abs(min + (-144)) < 55 ? e38.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = pxa.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + qo6.M0(2131746014, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + qo6.M0(2131746014, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(an.j0((long) ((qle) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((qle) arrayList.get(0)).m != null) {
            str2 = ", " + ((qle) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
