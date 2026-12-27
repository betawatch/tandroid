// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o06 implements Serializable {
    public static final o06 c = new o06(new int[0], 0);
    public final int[] a;
    public final int b;

    public o06(int[] iArr, int i) {
        this.a = iArr;
        this.b = i;
    }

    public static o06 c(int... iArr) {
        v2h.e("the total number of elements must fit in an int", iArr.length <= 2147483646);
        int length = iArr.length + 1;
        int[] iArr2 = new int[length];
        iArr2[0] = 0;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new o06(iArr2, length);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            if (i2 >= this.b) {
                i2 = -1;
                break;
            }
            if (this.a[i2] == i) {
                break;
            }
            i2++;
        }
        return i2 >= 0;
    }

    public final int b(int i) {
        v2h.j(i, this.b);
        return this.a[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o06) {
            o06 o06Var = (o06) obj;
            int i = o06Var.b;
            int i2 = this.b;
            if (i2 == i) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (b(i3) == o06Var.b(i3)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.b; i2++) {
            i = (i * 31) + this.a[i2];
        }
        return i;
    }

    public final String toString() {
        int i = this.b;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        int[] iArr = this.a;
        sb.append(iArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(iArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }
}
