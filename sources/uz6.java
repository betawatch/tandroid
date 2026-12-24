// default package

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uz6 implements iha {
    public final im2 a;
    public final SparseArray b;
    public final long c;
    public final int d;

    public uz6(SparseArray sparseArray, long j, int i, long j2, long j3) {
        im2 im2Var;
        int i2;
        this.b = sparseArray;
        this.c = j;
        this.d = i;
        List list = (List) sparseArray.get(i);
        if (list == null || list.isEmpty()) {
            im2Var = null;
        } else {
            int size = list.size();
            int[] iArr = new int[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                tz6 tz6Var = (tz6) list.get(i4);
                jArr3[i4] = tz6Var.a;
                jArr[i4] = tz6Var.b;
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
                j3e.g("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i7 = i6 + 1;
                iArr = Arrays.copyOf(iArr, i7);
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                jArr3 = Arrays.copyOf(jArr3, i7);
            }
            im2Var = new im2(iArr, jArr, jArr2, jArr3);
        }
        this.a = im2Var;
    }

    @Override // iha
    public final boolean c() {
        List list = (List) this.b.get(this.d);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // iha
    public final boolean e() {
        return false;
    }

    @Override // iha
    public final hha f(long j) {
        im2 im2Var = this.a;
        if (im2Var != null) {
            return im2Var.f(j);
        }
        kha khaVar = kha.c;
        return new hha(khaVar, khaVar);
    }

    @Override // iha
    public final long h() {
        return this.c;
    }
}
