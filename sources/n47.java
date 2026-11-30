// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class n47 implements jv9 {
    public final gy8 a;
    public final gy8 b;
    public final vn4 c = new vn4((byte) 1, false);
    public final ba3 d = new ba3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public n47(gy8 gy8Var, gy8 gy8Var2, ip4 ip4Var) {
        this.a = gy8Var;
        this.b = gy8Var2;
        int i = ip4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // jv9
    public final int a() {
        return this.a.a();
    }

    @Override // jv9
    public final void g() {
        this.a.g();
        if (this.r) {
            return;
        }
        this.b.g();
    }

    @Override // jv9
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int i4 = this.a.i(vn4Var, ba3Var, i);
        if (i4 == -4 && !ba3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = ba3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        ba3 ba3Var2 = this.d;
                        ba3Var2.clear();
                        gy8 gy8Var = this.b;
                        vn4 vn4Var2 = this.c;
                        int i5 = gy8Var.i(vn4Var2, ba3Var2, 0);
                        if (i5 == -3) {
                            break;
                        }
                        if (i5 != -5) {
                            if (ba3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = ba3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = ba3Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                ba3Var2.d();
                                ip4 ip4Var = (ip4) vn4Var2.c;
                                if (ip4Var != null) {
                                    List list = ip4Var.w;
                                    z = z2;
                                    i2 = 0;
                                    for (int i6 = 0; i6 < list.size(); i6++) {
                                        i2 += ((byte[]) list.get(i6)).length;
                                    }
                                } else {
                                    z = z2;
                                    i2 = 0;
                                }
                                byte[] bArr3 = new byte[byteBuffer.remaining() + i2];
                                if (ip4Var != null) {
                                    List list2 = ip4Var.w;
                                    i3 = 0;
                                    for (int i7 = 0; i7 < list2.size(); i7++) {
                                        byte[] bArr4 = (byte[]) list2.get(i7);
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
                long j4 = ba3Var.e;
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
                    ByteBuffer byteBuffer2 = ba3Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        ba3Var.f = ByteBuffer.allocate(length);
                    } else {
                        ba3Var.f.clear();
                    }
                    ba3Var.f.put(bArr5);
                    ba3Var.addFlag(TLObject.FLAG_28);
                    return i4;
                }
            }
        }
        return i4;
    }

    @Override // jv9
    public final boolean k() {
        return this.a.k();
    }

    @Override // jv9
    public final int o(long j) {
        return this.a.o(j);
    }
}
