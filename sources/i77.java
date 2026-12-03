// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class i77 implements ky9 {
    public final k19 a;
    public final k19 b;
    public final em4 c = new em4((byte) 3, false);
    public final sb3 d = new sb3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public i77(k19 k19Var, k19 k19Var2, er4 er4Var) {
        this.a = k19Var;
        this.b = k19Var2;
        int i = er4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // ky9
    public final int a() {
        return this.a.a();
    }

    @Override // ky9
    public final void g() {
        this.a.g();
        if (this.r) {
            return;
        }
        this.b.g();
    }

    @Override // ky9
    public final boolean i() {
        return this.a.i();
    }

    @Override // ky9
    public final int m(long j) {
        return this.a.m(j);
    }

    @Override // ky9
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int p = this.a.p(em4Var, sb3Var, i);
        if (p == -4 && !sb3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = sb3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        sb3 sb3Var2 = this.d;
                        sb3Var2.clear();
                        k19 k19Var = this.b;
                        em4 em4Var2 = this.c;
                        int p2 = k19Var.p(em4Var2, sb3Var2, 0);
                        if (p2 == -3) {
                            break;
                        }
                        if (p2 != -5) {
                            if (sb3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = sb3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = sb3Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                sb3Var2.e();
                                er4 er4Var = (er4) em4Var2.c;
                                if (er4Var != null) {
                                    List list = er4Var.w;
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
                                if (er4Var != null) {
                                    List list2 = er4Var.w;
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
                long j4 = sb3Var.e;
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
                    ByteBuffer byteBuffer2 = sb3Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        sb3Var.f = ByteBuffer.allocate(length);
                    } else {
                        sb3Var.f.clear();
                    }
                    sb3Var.f.put(bArr5);
                    sb3Var.addFlag(TLObject.FLAG_28);
                    return p;
                }
            }
        }
        return p;
    }
}
