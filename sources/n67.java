// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class n67 implements ux9 {
    public final t09 a;
    public final t09 b;
    public final jl4 c = new jl4((byte) 3, false);
    public final ya3 d = new ya3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public n67(t09 t09Var, t09 t09Var2, jq4 jq4Var) {
        this.a = t09Var;
        this.b = t09Var2;
        int i = jq4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // ux9
    public final int a() {
        return this.a.a();
    }

    @Override // ux9
    public final void g() {
        this.a.g();
        if (this.r) {
            return;
        }
        this.b.g();
    }

    @Override // ux9
    public final boolean i() {
        return this.a.i();
    }

    @Override // ux9
    public final int m(long j) {
        return this.a.m(j);
    }

    @Override // ux9
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int p = this.a.p(jl4Var, ya3Var, i);
        if (p == -4 && !ya3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = ya3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        ya3 ya3Var2 = this.d;
                        ya3Var2.clear();
                        t09 t09Var = this.b;
                        jl4 jl4Var2 = this.c;
                        int p2 = t09Var.p(jl4Var2, ya3Var2, 0);
                        if (p2 == -3) {
                            break;
                        }
                        if (p2 != -5) {
                            if (ya3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = ya3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = ya3Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                ya3Var2.c();
                                jq4 jq4Var = (jq4) jl4Var2.c;
                                if (jq4Var != null) {
                                    List list = jq4Var.w;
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
                                if (jq4Var != null) {
                                    List list2 = jq4Var.w;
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
                long j4 = ya3Var.e;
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
                    ByteBuffer byteBuffer2 = ya3Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        ya3Var.f = ByteBuffer.allocate(length);
                    } else {
                        ya3Var.f.clear();
                    }
                    ya3Var.f.put(bArr5);
                    ya3Var.addFlag(TLObject.FLAG_28);
                    return p;
                }
            }
        }
        return p;
    }
}
