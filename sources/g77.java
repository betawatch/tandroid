// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g77 implements jy9 {
    public final j19 a;
    public final j19 b;
    public final dm4 c = new dm4((byte) 3, false);
    public final rb3 d = new rb3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public g77(j19 j19Var, j19 j19Var2, cr4 cr4Var) {
        this.a = j19Var;
        this.b = j19Var2;
        int i = cr4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // jy9
    public final int a() {
        return this.a.a();
    }

    @Override // jy9
    public final void g() {
        this.a.g();
        if (this.r) {
            return;
        }
        this.b.g();
    }

    @Override // jy9
    public final boolean i() {
        return this.a.i();
    }

    @Override // jy9
    public final int m(long j) {
        return this.a.m(j);
    }

    @Override // jy9
    public final int p(dm4 dm4Var, rb3 rb3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int p = this.a.p(dm4Var, rb3Var, i);
        if (p == -4 && !rb3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = rb3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        rb3 rb3Var2 = this.d;
                        rb3Var2.clear();
                        j19 j19Var = this.b;
                        dm4 dm4Var2 = this.c;
                        int p2 = j19Var.p(dm4Var2, rb3Var2, 0);
                        if (p2 == -3) {
                            break;
                        }
                        if (p2 != -5) {
                            if (rb3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = rb3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = rb3Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                rb3Var2.e();
                                cr4 cr4Var = (cr4) dm4Var2.c;
                                if (cr4Var != null) {
                                    List list = cr4Var.w;
                                    z = z2;
                                    i2 = 0;
                                    for (int i4 = 0; i4 < list.size(); i4++) {
                                        i2 += ((byte[]) list.get(i4)).length;
                                    }
                                } else {
                                    z = z2;
                                    i2 = 0;
                                }
                                byte[] bArr3 = new byte[byteBuffer.remaining() + i2];
                                if (cr4Var != null) {
                                    List list2 = cr4Var.w;
                                    i3 = 0;
                                    for (int i5 = 0; i5 < list2.size(); i5++) {
                                        byte[] bArr4 = (byte[]) list2.get(i5);
                                        System.arraycopy(bArr4, 0, bArr3, i3, bArr4.length);
                                        i3 += bArr4.length;
                                    }
                                } else {
                                    i3 = 0;
                                }
                                byteBuffer.get(bArr3, i3, byteBuffer.remaining());
                                longSparseArray.put(j2, bArr3);
                                while (longSparseArray.size() > this.f) {
                                    longSparseArray.removeAt(0);
                                }
                            }
                            if (j2 > j) {
                                break;
                            }
                            z2 = z;
                            bArr2 = null;
                        }
                    }
                }
                long j4 = rb3Var.e;
                int size = longSparseArray.size() - 1;
                while (true) {
                    if (size < 0) {
                        bArr = null;
                        break;
                    }
                    if (longSparseArray.keyAt(size) <= j4) {
                        bArr = (byte[]) longSparseArray.valueAt(size);
                        break;
                    }
                    size--;
                }
                if (bArr != null) {
                    this.h = bArr;
                }
                byte[] bArr5 = this.h;
                if (bArr5 != null) {
                    int length = bArr5.length;
                    ByteBuffer byteBuffer2 = rb3Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        rb3Var.f = ByteBuffer.allocate(length);
                    } else {
                        rb3Var.f.clear();
                    }
                    rb3Var.f.put(bArr5);
                    rb3Var.addFlag(TLObject.FLAG_28);
                    return p;
                }
            }
        }
        return p;
    }
}
