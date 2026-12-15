// default package

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ms6 implements y7a {
    public final ck2 a;
    public final SparseArray b;
    public final long c;
    public final int d;

    public ms6(SparseArray sparseArray, long j, int i, long j2, long j3) {
        ck2 ck2Var;
        int i2;
        this.b = sparseArray;
        this.c = j;
        this.d = i;
        List list = (List) sparseArray.get(i);
        if (list == null || list.isEmpty()) {
            ck2Var = null;
        } else {
            int size = list.size();
            int[] iArr = new int[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                ls6 ls6Var = (ls6) list.get(i4);
                jArr3[i4] = ls6Var.a;
                jArr[i4] = ls6Var.b;
            }
            while (true) {
                i2 = size - 1;
                if (i3 >= i2) {
                    break;
                }
                int i5 = i3 + 1;
                iArr[i3] = (int) (jArr[i5] - jArr[i3]);
                jArr2[i3] = jArr3[i5] - jArr3[i3];
                i3 = i5;
            }
            int i6 = i2;
            while (i6 > 0 && jArr3[i6] >= j) {
                i6--;
            }
            iArr[i6] = (int) ((j2 + j3) - jArr[i6]);
            jArr2[i6] = j - jArr3[i6];
            if (i6 < i2) {
                lqd.f("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i7 = i6 + 1;
                iArr = Arrays.copyOf(iArr, i7);
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                jArr3 = Arrays.copyOf(jArr3, i7);
            }
            ck2Var = new ck2(iArr, jArr, jArr2, jArr3);
        }
        this.a = ck2Var;
    }

    @Override // y7a
    public final boolean d() {
        List list = (List) this.b.get(this.d);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // y7a
    public final boolean e() {
        return false;
    }

    @Override // y7a
    public final x7a f(long j) {
        ck2 ck2Var = this.a;
        if (ck2Var != null) {
            return ck2Var.f(j);
        }
        a8a a8aVar = a8a.c;
        return new x7a(a8aVar, a8aVar);
    }

    @Override // y7a
    public final long h() {
        return this.c;
    }
}
