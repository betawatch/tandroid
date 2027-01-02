// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j47 implements ss9 {
    public final tx8 a;
    public final tx8 b;
    public final nf3 c = new nf3((byte) 12, false);
    public final d93 d = new d93(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public j47(tx8 tx8Var, tx8 tx8Var2, wo4 wo4Var) {
        this.a = tx8Var;
        this.b = tx8Var2;
        int i = wo4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // ss9
    public final int a() {
        return this.a.a();
    }

    @Override // ss9
    public final void e() {
        this.a.e();
        if (this.r) {
            return;
        }
        this.b.e();
    }

    @Override // ss9
    public final boolean j() {
        return this.a.j();
    }

    @Override // ss9
    public final int n(long j) {
        return this.a.n(j);
    }

    @Override // ss9
    public final int o(nf3 nf3Var, d93 d93Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int o = this.a.o(nf3Var, d93Var, i);
        if (o == -4 && !d93Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = d93Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        d93 d93Var2 = this.d;
                        d93Var2.clear();
                        tx8 tx8Var = this.b;
                        nf3 nf3Var2 = this.c;
                        int o2 = tx8Var.o(nf3Var2, d93Var2, 0);
                        if (o2 == -3) {
                            break;
                        }
                        if (o2 != -5) {
                            if (d93Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = d93Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = d93Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                d93Var2.d();
                                wo4 wo4Var = (wo4) nf3Var2.c;
                                if (wo4Var != null) {
                                    List list = wo4Var.w;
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
                                if (wo4Var != null) {
                                    List list2 = wo4Var.w;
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
                long j4 = d93Var.e;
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
                    ByteBuffer byteBuffer2 = d93Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        d93Var.f = ByteBuffer.allocate(length);
                    } else {
                        d93Var.f.clear();
                    }
                    d93Var.f.put(bArr5);
                    d93Var.addFlag(TLObject.FLAG_28);
                    return o;
                }
            }
        }
        return o;
    }
}
