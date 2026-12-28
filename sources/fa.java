// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fa {
    public static final fa c = new fa(new da[0]);
    public static final da d;
    public static final String e;
    public final int a;
    public final da[] b;

    static {
        da daVar = new da(-1, new int[0], new nz6[0], new long[0], new String[0], new ea[0]);
        int[] iArr = daVar.d;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = daVar.e;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        nz6[] nz6VarArr = (nz6[]) Arrays.copyOf(daVar.c, 0);
        String[] strArr = (String[]) Arrays.copyOf(daVar.f, 0);
        ea[] eaVarArr = daVar.g;
        d = new da(0, copyOf, nz6VarArr, copyOf2, strArr, (ea[]) Arrays.copyOf(eaVarArr, Math.max(0, eaVarArr.length)));
        String str = t7f.a;
        e = "1";
    }

    public fa(da[] daVarArr) {
        this.a = daVarArr.length;
        this.b = daVarArr;
    }

    public final da a(int i) {
        return i < 0 ? d : this.b[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fa.class != obj.getClass()) {
            return false;
        }
        fa faVar = (fa) obj;
        return this.a == faVar.a && Arrays.equals(this.b, faVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (((this.a * 29791) + 1) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i = 0;
        while (true) {
            da[] daVarArr = this.b;
            if (i >= daVarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, contentResumeOffsetUs=0, ads=[");
            daVarArr[i].getClass();
            daVarArr[i].getClass();
            for (int i2 = 0; i2 < daVarArr[i].d.length; i2++) {
                sb.append("ad(state=");
                int i3 = daVarArr[i].d[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(daVarArr[i].e[i2]);
                sb.append(')');
                if (i2 < daVarArr[i].d.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < daVarArr.length - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
