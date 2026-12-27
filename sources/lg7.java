// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lg7 implements uaa {
    public final od9 a;
    public final od9 b;
    public final ti4 c = new ti4((byte) 5, false);
    public final te3 d = new te3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public lg7(od9 od9Var, od9 od9Var2, cx4 cx4Var) {
        this.a = od9Var;
        this.b = od9Var2;
        int i = cx4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // uaa
    public final int a() {
        return this.a.a();
    }

    @Override // uaa
    public final void b() {
        this.a.b();
        if (this.r) {
            return;
        }
        this.b.b();
    }

    @Override // uaa
    public final boolean j() {
        return this.a.j();
    }

    @Override // uaa
    public final int n(long j) {
        return this.a.n(j);
    }

    @Override // uaa
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int u = this.a.u(ti4Var, te3Var, i);
        if (u == -4 && !te3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = te3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        te3 te3Var2 = this.d;
                        te3Var2.clear();
                        od9 od9Var = this.b;
                        ti4 ti4Var2 = this.c;
                        int u2 = od9Var.u(ti4Var2, te3Var2, 0);
                        if (u2 == -3) {
                            break;
                        }
                        if (u2 != -5) {
                            if (te3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = te3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = te3Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                te3Var2.c();
                                cx4 cx4Var = (cx4) ti4Var2.c;
                                if (cx4Var != null) {
                                    List list = cx4Var.w;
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
                                if (cx4Var != null) {
                                    List list2 = cx4Var.w;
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
                long j4 = te3Var.e;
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
                    ByteBuffer byteBuffer2 = te3Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        te3Var.f = ByteBuffer.allocate(length);
                    } else {
                        te3Var.f.clear();
                    }
                    te3Var.f.put(bArr5);
                    te3Var.addFlag(TLObject.FLAG_28);
                    return u;
                }
            }
        }
        return u;
    }
}
