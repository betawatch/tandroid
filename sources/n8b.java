// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n8b extends nn1 {
    public long[] l;
    public long[][] m;
    public int n;

    public n8b(nn1 nn1Var, long j) {
        this.d = new ArrayList();
        this.e = 0L;
        this.f = Long.MAX_VALUE;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0;
        this.j = 0;
        int binarySearch = Arrays.binarySearch(nn1Var.a, j);
        int i = binarySearch - 4;
        int i2 = binarySearch + 4;
        if (i < 0) {
            i2 += -i;
            i = 0;
        }
        long[] jArr = nn1Var.a;
        if (i2 > jArr.length - 1) {
            i -= i2 - jArr.length;
            i2 = jArr.length - 1;
        }
        i = i < 0 ? 0 : i;
        int i3 = (i2 - i) + 1;
        this.a = new long[i3];
        this.b = new float[i3];
        this.d = new ArrayList();
        for (int i4 = 0; i4 < nn1Var.d.size(); i4++) {
            mn1 mn1Var = new mn1();
            mn1Var.a = new long[i3];
            mn1Var.c = ((mn1) nn1Var.d.get(i4)).c;
            mn1Var.d = ((mn1) nn1Var.d.get(i4)).d;
            mn1Var.g = ((mn1) nn1Var.d.get(i4)).g;
            mn1Var.h = ((mn1) nn1Var.d.get(i4)).h;
            mn1Var.i = ((mn1) nn1Var.d.get(i4)).i;
            this.d.add(mn1Var);
        }
        int i5 = 0;
        while (i <= i2) {
            this.a[i5] = nn1Var.a[i];
            for (int i6 = 0; i6 < this.d.size(); i6++) {
                ((mn1) this.d.get(i6)).a[i5] = ((mn1) nn1Var.d.get(i6)).a[i];
            }
            i5++;
            i++;
        }
        this.k = 86400000L;
        e();
    }

    @Override // nn1
    public final void e() {
        super.e();
        this.n = 0;
        int length = this.b.length;
        int size = this.d.size();
        int e = dd9.e(length, 140.0f, 1);
        int i = length / e;
        this.m = (long[][]) Array.newInstance((Class<?>) Long.TYPE, size, i);
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < length; i2++) {
            for (int i3 = 0; i3 < size; i3++) {
                long j = ((mn1) this.d.get(i3)).a[i2];
                if (j > jArr[i3]) {
                    jArr[i3] = j;
                }
            }
            if (i2 % e == 0) {
                for (int i4 = 0; i4 < size; i4++) {
                    this.m[i4][this.n] = jArr[i4];
                    jArr[i4] = 0;
                }
                int i5 = this.n + 1;
                this.n = i5;
                if (i5 >= i) {
                    return;
                }
            }
        }
    }
}
