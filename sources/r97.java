// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class r97 implements a2a {
    public final i59 a;
    public final i59 b;
    public final rq4 c = new rq4((byte) 2);
    public final nc3 d = new nc3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public r97(i59 i59Var, i59 i59Var2, is4 is4Var) {
        this.a = i59Var;
        this.b = i59Var2;
        int i = is4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // a2a
    public final int a() {
        return this.a.a();
    }

    @Override // a2a
    public final void b() {
        this.a.b();
        if (this.r) {
            return;
        }
        this.b.b();
    }

    @Override // a2a
    public final boolean j() {
        return this.a.j();
    }

    @Override // a2a
    public final int o(long j) {
        return this.a.o(j);
    }

    @Override // a2a
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int t = this.a.t(rq4Var, nc3Var, i);
        if (t == -4 && !nc3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = nc3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        nc3 nc3Var2 = this.d;
                        nc3Var2.clear();
                        i59 i59Var = this.b;
                        rq4 rq4Var2 = this.c;
                        int t2 = i59Var.t(rq4Var2, nc3Var2, 0);
                        if (t2 == -3) {
                            break;
                        }
                        if (t2 != -5) {
                            if (nc3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = nc3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = nc3Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                nc3Var2.e();
                                is4 is4Var = (is4) rq4Var2.c;
                                if (is4Var != null) {
                                    List list = is4Var.w;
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
                                if (is4Var != null) {
                                    List list2 = is4Var.w;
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
                long j4 = nc3Var.e;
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
                    ByteBuffer byteBuffer2 = nc3Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        nc3Var.f = ByteBuffer.allocate(length);
                    } else {
                        nc3Var.f.clear();
                    }
                    nc3Var.f.put(bArr5);
                    nc3Var.addFlag(TLObject.FLAG_28);
                    return t;
                }
            }
        }
        return t;
    }
}
