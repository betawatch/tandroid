// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class okc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public okc(qkc qkcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = qkcVar.b;
        this.b = qkcVar.i;
        this.c = qkcVar.j;
        arrayList.add(qkcVar);
    }

    public final qkc a() {
        ArrayList arrayList = this.d;
        qkc qkcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qkc qkcVar2 = (qkc) obj;
            if (qkcVar2.b()) {
                return qkcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            qkc qkcVar3 = (qkc) arrayList.get(i2);
            if (qkcVar3.k < j && rkc.C0(qkcVar3.m)) {
                j = qkcVar3.k;
                qkcVar = qkcVar3;
            }
        }
        return qkcVar != null ? qkcVar : (qkc) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? or7.O3 : Math.abs(min + (-144)) < 55 ? or7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = wja.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + ue6.M0(2131746164, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + ue6.M0(2131746164, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(gl.j0((long) ((qkc) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((qkc) arrayList.get(0)).m != null) {
            str2 = ", " + ((qkc) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
