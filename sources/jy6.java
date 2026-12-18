// default package

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jy6 implements sfa {
    public final fl2 a;
    public final SparseArray b;
    public final long c;
    public final int d;

    public jy6(SparseArray sparseArray, long j, int i, long j2, long j3) {
        fl2 fl2Var;
        int i2;
        this.b = sparseArray;
        this.c = j;
        this.d = i;
        List list = (List) sparseArray.get(i);
        if (list == null || list.isEmpty()) {
            fl2Var = null;
        } else {
            int size = list.size();
            int[] iArr = new int[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                iy6 iy6Var = (iy6) list.get(i4);
                jArr3[i4] = iy6Var.a;
                jArr[i4] = iy6Var.b;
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
                v0e.g("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i7 = i6 + 1;
                iArr = Arrays.copyOf(iArr, i7);
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                jArr3 = Arrays.copyOf(jArr3, i7);
            }
            fl2Var = new fl2(iArr, jArr, jArr2, jArr3);
        }
        this.a = fl2Var;
    }

    @Override // sfa
    public final boolean c() {
        List list = (List) this.b.get(this.d);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // sfa
    public final boolean e() {
        return false;
    }

    @Override // sfa
    public final rfa f(long j) {
        fl2 fl2Var = this.a;
        if (fl2Var != null) {
            return fl2Var.f(j);
        }
        ufa ufaVar = ufa.c;
        return new rfa(ufaVar, ufaVar);
    }

    @Override // sfa
    public final long h() {
        return this.c;
    }
}
