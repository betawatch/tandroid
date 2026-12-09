// default package

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qr6 implements w6a {
    public final qj2 a;
    public final SparseArray b;
    public final long c;
    public final int d;

    public qr6(SparseArray sparseArray, long j, int i, long j2, long j3) {
        qj2 qj2Var;
        int i2;
        this.b = sparseArray;
        this.c = j;
        this.d = i;
        List list = (List) sparseArray.get(i);
        if (list == null || list.isEmpty()) {
            qj2Var = null;
        } else {
            int size = list.size();
            int[] iArr = new int[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                pr6 pr6Var = (pr6) list.get(i4);
                jArr3[i4] = pr6Var.a;
                jArr[i4] = pr6Var.b;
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
                ood.f("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i7 = i6 + 1;
                iArr = Arrays.copyOf(iArr, i7);
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                jArr3 = Arrays.copyOf(jArr3, i7);
            }
            qj2Var = new qj2(iArr, jArr, jArr2, jArr3);
        }
        this.a = qj2Var;
    }

    @Override // w6a
    public final boolean c() {
        List list = (List) this.b.get(this.d);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // w6a
    public final boolean d() {
        return false;
    }

    @Override // w6a
    public final v6a f(long j) {
        qj2 qj2Var = this.a;
        if (qj2Var != null) {
            return qj2Var.f(j);
        }
        y6a y6aVar = y6a.c;
        return new v6a(y6aVar, y6aVar);
    }

    @Override // w6a
    public final long h() {
        return this.c;
    }
}
