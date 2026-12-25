// default package

import android.util.Pair;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jv7 {
    public final tk4 a;
    public final fld b;
    public final sp4 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public gj9 m = gj9.a(0L, 0L);
    public long n = 0;

    public jv7(tk4 tk4Var, fld fldVar) {
        this.a = tk4Var;
        this.b = fldVar;
        sp4 sp4Var = new sp4((byte) 14, false);
        sp4Var.b = ByteBuffer.allocateDirect(0);
        this.f = sp4Var;
    }

    public final void a() {
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = w11.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            tjf.q(this.k - this.l >= j);
        }
        long j2 = this.l;
        tk4 tk4Var = this.a;
        tk4Var.a(j2);
        tk4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        tjf.q(longValue < 2147483647L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = swc.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        tk4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = gj9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        tk4Var.b.truncate(j3);
    }

    public final void b() {
        ArrayList arrayList;
        long j;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.c;
            if (i >= arrayList2.size()) {
                break;
            }
            g((clc) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((clc) arrayList.get(i2));
            i2++;
        }
        if (!this.e.get()) {
            return;
        }
        a();
        if (arrayList.isEmpty()) {
            return;
        }
        byte[] bArr = new byte[8];
        for (int i3 = 7; i3 >= 0; i3--) {
            bArr[i3] = 0;
        }
        kz6 kz6Var = new kz6("auxiliary.tracks.offset", bArr, 0, 78);
        fld fldVar = this.b;
        fldVar.b(kz6Var);
        ByteBuffer g = w11.g();
        fld fldVar2 = new fld((byte) 9);
        fldVar2.b((hv7) fldVar.e);
        fldVar2.b(new kz6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
        int size = arrayList.size();
        byte[] bArr2 = new byte[size + 2];
        bArr2[0] = 1;
        bArr2[1] = (byte) size;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i4 >= size) {
                fldVar2.b(new kz6("auxiliary.tracks.map", bArr2, 0, 0));
                ByteBuffer l = w11.l(arrayList, fldVar2);
                long remaining = l.remaining() + g.remaining();
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putInt(1);
                String str = swc.a;
                allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                allocate.putLong(remaining + 16);
                allocate.flip();
                ByteBuffer a = ihe.a(allocate, g, l);
                long remaining2 = a.remaining();
                char c = '\b';
                byte[] bArr3 = new byte[8];
                int i6 = 7;
                while (true) {
                    j = 255;
                    if (i6 < 0) {
                        break;
                    }
                    bArr3[i6] = (byte) (255 & remaining2);
                    remaining2 >>= c;
                    i6--;
                    c = '\b';
                }
                fldVar.b(new kz6("auxiliary.tracks.length", bArr3, 0, 78));
                a();
                ((HashSet) fldVar.d).remove(kz6Var);
                tk4 tk4Var = this.a;
                FileChannel fileChannel = tk4Var.b;
                long size2 = fileChannel.size();
                byte[] bArr4 = new byte[8];
                int i7 = 7;
                while (i7 >= 0) {
                    bArr4[i7] = (byte) (size2 & r18);
                    size2 >>= 8;
                    i7--;
                    j = j;
                }
                fldVar.b(new kz6("auxiliary.tracks.offset", bArr4, 0, 78));
                long size3 = fileChannel.size();
                a();
                tjf.q(size3 == fileChannel.size());
                tk4Var.a(fileChannel.size());
                tk4Var.write(a);
                return;
            }
            clc clcVar = (clc) arrayList.get(i4);
            int i8 = clcVar.b.h;
            if (i8 == 1) {
                i5 = 0;
            } else if (i8 == 2) {
                i5 = 1;
            } else if (i8 == 3) {
                continue;
            } else {
                if (i8 != 4) {
                    rs7.g(clcVar.b.h, "Unsupported auxiliary track type ");
                    return;
                }
                i5 = 3;
            }
            bArr2[i4 + 2] = (byte) i5;
            i4++;
        }
    }

    public final void c(long j) {
        if (this.i) {
            return;
        }
        long j2 = this.l;
        if (j2 + j >= this.k) {
            e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.m.b.d()).longValue()), w11.l(this.c, this.b));
        }
    }

    public final void d() {
        ByteBuffer l = w11.l(this.c, this.b);
        int remaining = l.remaining();
        long remaining2 = l.remaining() + 8;
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        tk4 tk4Var = this.a;
        if (remaining2 <= j3) {
            tk4Var.a(j2);
            tk4Var.write(l);
            tk4Var.write(ihe.c("free", ByteBuffer.allocate((int) ((this.h - tk4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j4 = this.l;
            this.k = j4;
            tk4Var.a(j4);
            tk4Var.write(l);
            this.m = gj9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = ihe.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            tk4Var.a(this.g);
            tk4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        tjf.q(j >= ((Long) this.m.b.d()).longValue());
        tjf.q(j >= this.k);
        tk4 tk4Var = this.a;
        tk4Var.a(j);
        tk4Var.write(ihe.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = gj9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        long j2 = this.j + 8;
        tk4 tk4Var = this.a;
        tk4Var.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        tk4Var.write(allocate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ec, code lost:
    
        if (((java.lang.Integer) r8.first).intValue() != 10) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fd, code lost:
    
        if (r9.equals("video/hevc") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(clc clcVar) {
        tk4 tk4Var = this.a;
        FileChannel fileChannel = tk4Var.b;
        ArrayDeque arrayDeque = clcVar.g;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = clcVar.f;
        tjf.q(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long j = 0;
        if (!this.e.getAndSet(true)) {
            tk4Var.a(0L);
            tk4Var.write(w11.g());
            if (this.i) {
                this.g = fileChannel.position();
                tk4Var.write(ihe.c("free", ByteBuffer.allocate(400000)));
                this.h = fileChannel.position();
            }
            this.j = fileChannel.position();
            ByteBuffer allocate = ByteBuffer.allocate(16);
            allocate.putInt(1);
            String str = swc.a;
            allocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            allocate.putLong(16L);
            allocate.flip();
            tk4Var.write(allocate);
            long j2 = this.j + 16;
            this.l = j2;
            if (this.i) {
                j2 = Long.MAX_VALUE;
            }
            this.k = j2;
        }
        while (arrayDeque.iterator().hasNext()) {
            j += ((ByteBuffer) r3.next()).limit();
        }
        c(j);
        clcVar.d.add(Long.valueOf(this.l));
        clcVar.e.add(Integer.valueOf(arrayDeque2.size()));
        do {
            v31 v31Var = (v31) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            gx4 gx4Var = clcVar.b;
            String str2 = gx4Var.t;
            str2.getClass();
            boolean equals = str2.equals("video/dolby-vision");
            sp4 sp4Var = this.f;
            if (equals) {
                Pair h = w11.h(gx4Var);
                h.getClass();
            } else {
                if (!str2.equals("video/avc")) {
                }
                fo2 fo2Var = fo2.b;
                if (byteBuffer.hasRemaining()) {
                    zp9 a = vde.a(byteBuffer);
                    int i = 0;
                    for (int i2 = 0; i2 < a.d; i2++) {
                        i += ((ByteBuffer) a.get(i2)).remaining() + 4;
                    }
                    tjf.f(i >= 0);
                    if (((ByteBuffer) sp4Var.b).remaining() < i) {
                        sp4Var.b = ByteBuffer.allocateDirect(Math.max(i, ((ByteBuffer) sp4Var.b).capacity() << 1));
                    }
                    ByteBuffer slice = ((ByteBuffer) sp4Var.b).slice();
                    ByteBuffer byteBuffer2 = (ByteBuffer) sp4Var.b;
                    byteBuffer2.position(byteBuffer2.position() + i);
                    slice.limit(i);
                    for (int i3 = 0; i3 < a.d; i3++) {
                        ByteBuffer byteBuffer3 = (ByteBuffer) a.get(i3);
                        slice.putInt(byteBuffer3.remaining());
                        slice.put(byteBuffer3);
                    }
                    slice.rewind();
                    byteBuffer.position(byteBuffer.limit());
                    byteBuffer = slice;
                }
                v31Var = new v31(v31Var.a, byteBuffer.remaining(), v31Var.c);
            }
            c(byteBuffer.remaining());
            tk4Var.a(this.l);
            this.l += fileChannel.write(byteBuffer);
            ((ByteBuffer) sp4Var.b).clear();
            clcVar.c.add(v31Var);
        } while (!arrayDeque2.isEmpty());
        tjf.q(this.l <= this.k);
    }

    public final void h(clc clcVar, ByteBuffer byteBuffer, v31 v31Var) {
        q68 q68Var;
        int i;
        gx4 gx4Var = clcVar.b;
        String str = gx4Var.t;
        if (gx4Var.w.isEmpty() && clcVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = mif.b(duplicate);
                int size = b.size();
                int i2 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i2 < size) {
                    Object obj = b.get(i2);
                    i2++;
                    p68 p68Var = (p68) obj;
                    byte b2 = p68Var.a;
                    if (b2 == 5) {
                        arrayList.add(nfe.a(p68Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = nfe.a(p68Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            q68Var = new q68(p68Var);
                        } catch (o68 unused) {
                            q68Var = null;
                        }
                        tjf.l(q68Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((q68Var.g << 5) | q68Var.h));
                        int i3 = 16;
                        byteBuffer3.put((byte) ((q68Var.i > 0 ? 128 : 0) | (q68Var.l ? 64 : 0) | (q68Var.m ? 32 : 0) | (q68Var.n ? 16 : 0) | (q68Var.o ? 8 : 0) | (q68Var.p ? 4 : 0) | q68Var.q));
                        if (q68Var.j) {
                            i = q68Var.k & 15;
                        } else {
                            i = 0;
                            i3 = 0;
                        }
                        byteBuffer3.put((byte) (i3 | i));
                        byteBuffer3.flip();
                    }
                }
                tjf.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = ihe.a(byteBuffer2, ihe.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                tjf.l(byteBuffer3, "csdHeader is null.");
                clcVar.j = ihe.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                clcVar.j = gp2.b(byteBuffer.duplicate());
            }
        }
        tjf.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", clcVar.k == -9223372036854775807L);
        int i4 = v31Var.b;
        long j = v31Var.a;
        int i5 = v31Var.c;
        if (i4 != 0 && byteBuffer.remaining() != 0) {
            if ((i5 & 1) > 0) {
                clcVar.i = true;
            }
            if (clcVar.i || !lt7.m(str)) {
                clcVar.f.addLast(new v31(j, byteBuffer.remaining(), i5));
                clcVar.g.addLast(byteBuffer);
            }
        } else if ((i5 & 4) != 0) {
            clcVar.k = j;
        }
        g(clcVar);
        if (this.c.contains(clcVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
