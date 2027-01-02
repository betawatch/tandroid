// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class gxh {
    public static tg7 a(ab3 ab3Var, boolean z, boolean z2) {
        tg7 T = new ya3((byte) 15).T(ab3Var, !z ? gn5.b : z2 ? gn5.c : null, 0);
        if (T == null || T.a.length == 0) {
            return null;
        }
        return T;
    }

    public static cu3 b(r18 r18Var) {
        r18Var.O(1);
        int D = r18Var.D();
        long j = r18Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = r18Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = r18Var.u();
            r18Var.O(2);
            i2++;
        }
        r18Var.O((int) (j - r18Var.b));
        return new cu3(jArr, jArr2, false, (byte) 8);
    }
}
