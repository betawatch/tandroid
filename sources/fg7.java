// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fg7 implements caa {
    public final sc9 a;
    public final sc9 b;
    public final yi4 c = new yi4((byte) 5, false);
    public final ze3 d = new ze3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public fg7(sc9 sc9Var, sc9 sc9Var2, gx4 gx4Var) {
        this.a = sc9Var;
        this.b = sc9Var2;
        int i = gx4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // caa
    public final int a() {
        return this.a.a();
    }

    @Override // caa
    public final void g() {
        this.a.g();
        if (this.r) {
            return;
        }
        this.b.g();
    }

    @Override // caa
    public final boolean j() {
        return this.a.j();
    }

    @Override // caa
    public final int o(long j) {
        return this.a.o(j);
    }

    @Override // caa
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int r = this.a.r(yi4Var, ze3Var, i);
        if (r == -4 && !ze3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = ze3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        ze3 ze3Var2 = this.d;
                        ze3Var2.clear();
                        sc9 sc9Var = this.b;
                        yi4 yi4Var2 = this.c;
                        int r2 = sc9Var.r(yi4Var2, ze3Var2, 0);
                        if (r2 == -3) {
                            break;
                        }
                        if (r2 != -5) {
                            if (ze3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = ze3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = ze3Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                ze3Var2.c();
                                gx4 gx4Var = (gx4) yi4Var2.c;
                                if (gx4Var != null) {
                                    List list = gx4Var.w;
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
                                if (gx4Var != null) {
                                    List list2 = gx4Var.w;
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
                long j4 = ze3Var.e;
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
                    ByteBuffer byteBuffer2 = ze3Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        ze3Var.f = ByteBuffer.allocate(length);
                    } else {
                        ze3Var.f.clear();
                    }
                    ze3Var.f.put(bArr5);
                    ze3Var.addFlag(TLObject.FLAG_28);
                    return r;
                }
            }
        }
        return r;
    }
}
