// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ug7 implements cba {
    public final sd9 a;
    public final sd9 b;
    public final aj4 c = new aj4((byte) 5, false);
    public final bf3 d = new bf3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public ug7(sd9 sd9Var, sd9 sd9Var2, ix4 ix4Var) {
        this.a = sd9Var;
        this.b = sd9Var2;
        int i = ix4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // cba
    public final int a() {
        return this.a.a();
    }

    @Override // cba
    public final void g() {
        this.a.g();
        if (this.r) {
            return;
        }
        this.b.g();
    }

    @Override // cba
    public final boolean j() {
        return this.a.j();
    }

    @Override // cba
    public final int o(long j) {
        return this.a.o(j);
    }

    @Override // cba
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int r = this.a.r(aj4Var, bf3Var, i);
        if (r == -4 && !bf3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = bf3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        bf3 bf3Var2 = this.d;
                        bf3Var2.clear();
                        sd9 sd9Var = this.b;
                        aj4 aj4Var2 = this.c;
                        int r2 = sd9Var.r(aj4Var2, bf3Var2, 0);
                        if (r2 == -3) {
                            break;
                        }
                        if (r2 != -5) {
                            if (bf3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = bf3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = bf3Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                bf3Var2.c();
                                ix4 ix4Var = (ix4) aj4Var2.c;
                                if (ix4Var != null) {
                                    List list = ix4Var.w;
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
                                if (ix4Var != null) {
                                    List list2 = ix4Var.w;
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
                long j4 = bf3Var.e;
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
                    ByteBuffer byteBuffer2 = bf3Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        bf3Var.f = ByteBuffer.allocate(length);
                    } else {
                        bf3Var.f.clear();
                    }
                    bf3Var.f.put(bArr5);
                    bf3Var.addFlag(TLObject.FLAG_28);
                    return r;
                }
            }
        }
        return r;
    }
}
