// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ha {
    public static final ha c = new ha(new fa[0]);
    public static final fa d;
    public static final String e;
    public final int a;
    public final fa[] b;

    static {
        fa faVar = new fa(-1, new int[0], new nz6[0], new long[0], new String[0], new ga[0]);
        int[] iArr = faVar.d;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = faVar.e;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        nz6[] nz6VarArr = (nz6[]) Arrays.copyOf(faVar.c, 0);
        String[] strArr = (String[]) Arrays.copyOf(faVar.f, 0);
        ga[] gaVarArr = faVar.g;
        d = new fa(0, copyOf, nz6VarArr, copyOf2, strArr, (ga[]) Arrays.copyOf(gaVarArr, Math.max(0, gaVarArr.length)));
        String str = smc.a;
        e = "1";
    }

    public ha(fa[] faVarArr) {
        this.a = faVarArr.length;
        this.b = faVarArr;
    }

    public final fa a(int i) {
        return i < 0 ? d : this.b[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ha.class != obj.getClass()) {
            return false;
        }
        ha haVar = (ha) obj;
        return this.a == haVar.a && Arrays.equals(this.b, haVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (((this.a * 29791) + 1) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i = 0;
        while (true) {
            fa[] faVarArr = this.b;
            if (i >= faVarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, contentResumeOffsetUs=0, ads=[");
            faVarArr[i].getClass();
            faVarArr[i].getClass();
            for (int i2 = 0; i2 < faVarArr[i].d.length; i2++) {
                sb.append("ad(state=");
                int i3 = faVarArr[i].d[i2];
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
                sb.append(faVarArr[i].e[i2]);
                sb.append(')');
                if (i2 < faVarArr[i].d.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < faVarArr.length - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
