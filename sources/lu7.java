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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lu7 {
    public final rj4 a;
    public final zjd b;
    public final br4 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public mi9 m = mi9.a(0L, 0L);
    public long n = 0;

    public lu7(rj4 rj4Var, zjd zjdVar) {
        this.a = rj4Var;
        this.b = zjdVar;
        br4 br4Var = new br4((byte) 11, false);
        br4Var.b = ByteBuffer.allocateDirect(0);
        this.f = br4Var;
    }

    public final void a() {
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = y01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            nif.q(this.k - this.l >= j);
        }
        long j2 = this.l;
        rj4 rj4Var = this.a;
        rj4Var.a(j2);
        rj4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        nif.q(longValue < 2147483647L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = ovc.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        rj4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = mi9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        rj4Var.b.truncate(j3);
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
            g((ikc) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((ikc) arrayList.get(i2));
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
        oy6 oy6Var = new oy6("auxiliary.tracks.offset", bArr, 0, 78);
        zjd zjdVar = this.b;
        zjdVar.c(oy6Var);
        ByteBuffer g = y01.g();
        zjd zjdVar2 = new zjd((byte) 9);
        zjdVar2.c((ju7) zjdVar.e);
        zjdVar2.c(new oy6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
        int size = arrayList.size();
        byte[] bArr2 = new byte[size + 2];
        bArr2[0] = 1;
        bArr2[1] = (byte) size;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i4 >= size) {
                zjdVar2.c(new oy6("auxiliary.tracks.map", bArr2, 0, 0));
                ByteBuffer l = y01.l(arrayList, zjdVar2);
                long remaining = l.remaining() + g.remaining();
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putInt(1);
                String str = ovc.a;
                allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                allocate.putLong(remaining + 16);
                allocate.flip();
                ByteBuffer a = wfe.a(allocate, g, l);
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
                zjdVar.c(new oy6("auxiliary.tracks.length", bArr3, 0, 78));
                a();
                ((HashSet) zjdVar.d).remove(oy6Var);
                rj4 rj4Var = this.a;
                FileChannel fileChannel = rj4Var.b;
                long size2 = fileChannel.size();
                byte[] bArr4 = new byte[8];
                int i7 = 7;
                while (i7 >= 0) {
                    bArr4[i7] = (byte) (size2 & r18);
                    size2 >>= 8;
                    i7--;
                    j = j;
                }
                zjdVar.c(new oy6("auxiliary.tracks.offset", bArr4, 0, 78));
                long size3 = fileChannel.size();
                a();
                nif.q(size3 == fileChannel.size());
                rj4Var.a(fileChannel.size());
                rj4Var.write(a);
                return;
            }
            ikc ikcVar = (ikc) arrayList.get(i4);
            int i8 = ikcVar.b.h;
            if (i8 == 1) {
                i5 = 0;
            } else if (i8 == 2) {
                i5 = 1;
            } else if (i8 == 3) {
                continue;
            } else {
                if (i8 != 4) {
                    tr7.h(ikcVar.b.h, "Unsupported auxiliary track type ");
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
            e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.m.b.d()).longValue()), y01.l(this.c, this.b));
        }
    }

    public final void d() {
        ByteBuffer l = y01.l(this.c, this.b);
        int remaining = l.remaining();
        long remaining2 = l.remaining() + 8;
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        rj4 rj4Var = this.a;
        if (remaining2 <= j3) {
            rj4Var.a(j2);
            rj4Var.write(l);
            rj4Var.write(wfe.c("free", ByteBuffer.allocate((int) ((this.h - rj4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j4 = this.l;
            this.k = j4;
            rj4Var.a(j4);
            rj4Var.write(l);
            this.m = mi9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = wfe.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            rj4Var.a(this.g);
            rj4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        nif.q(j >= ((Long) this.m.b.d()).longValue());
        nif.q(j >= this.k);
        rj4 rj4Var = this.a;
        rj4Var.a(j);
        rj4Var.write(wfe.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = mi9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        long j2 = this.j + 8;
        rj4 rj4Var = this.a;
        rj4Var.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        rj4Var.write(allocate);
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
    public final void g(ikc ikcVar) {
        rj4 rj4Var = this.a;
        FileChannel fileChannel = rj4Var.b;
        ArrayDeque arrayDeque = ikcVar.g;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = ikcVar.f;
        nif.q(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long j = 0;
        if (!this.e.getAndSet(true)) {
            rj4Var.a(0L);
            rj4Var.write(y01.g());
            if (this.i) {
                this.g = fileChannel.position();
                rj4Var.write(wfe.c("free", ByteBuffer.allocate(400000)));
                this.h = fileChannel.position();
            }
            this.j = fileChannel.position();
            ByteBuffer allocate = ByteBuffer.allocate(16);
            allocate.putInt(1);
            String str = ovc.a;
            allocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            allocate.putLong(16L);
            allocate.flip();
            rj4Var.write(allocate);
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
        ikcVar.d.add(Long.valueOf(this.l));
        ikcVar.e.add(Integer.valueOf(arrayDeque2.size()));
        do {
            x21 x21Var = (x21) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            ew4 ew4Var = ikcVar.b;
            String str2 = ew4Var.t;
            str2.getClass();
            boolean equals = str2.equals("video/dolby-vision");
            br4 br4Var = this.f;
            if (equals) {
                Pair h = y01.h(ew4Var);
                h.getClass();
            } else {
                if (!str2.equals("video/avc")) {
                }
                en2 en2Var = en2.b;
                if (byteBuffer.hasRemaining()) {
                    hp9 a = jce.a(byteBuffer);
                    int i = 0;
                    for (int i2 = 0; i2 < a.d; i2++) {
                        i += ((ByteBuffer) a.get(i2)).remaining() + 4;
                    }
                    nif.f(i >= 0);
                    if (((ByteBuffer) br4Var.b).remaining() < i) {
                        br4Var.b = ByteBuffer.allocateDirect(Math.max(i, ((ByteBuffer) br4Var.b).capacity() << 1));
                    }
                    ByteBuffer slice = ((ByteBuffer) br4Var.b).slice();
                    ByteBuffer byteBuffer2 = (ByteBuffer) br4Var.b;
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
                x21Var = new x21(x21Var.a, byteBuffer.remaining(), x21Var.c);
            }
            c(byteBuffer.remaining());
            rj4Var.a(this.l);
            this.l += fileChannel.write(byteBuffer);
            ((ByteBuffer) br4Var.b).clear();
            ikcVar.c.add(x21Var);
        } while (!arrayDeque2.isEmpty());
        nif.q(this.l <= this.k);
    }

    public final void h(ikc ikcVar, ByteBuffer byteBuffer, x21 x21Var) {
        p58 p58Var;
        int i;
        ew4 ew4Var = ikcVar.b;
        String str = ew4Var.t;
        if (ew4Var.w.isEmpty() && ikcVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = hhf.b(duplicate);
                int size = b.size();
                int i2 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i2 < size) {
                    Object obj = b.get(i2);
                    i2++;
                    o58 o58Var = (o58) obj;
                    byte b2 = o58Var.a;
                    if (b2 == 5) {
                        arrayList.add(fee.a(o58Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = fee.a(o58Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            p58Var = new p58(o58Var);
                        } catch (n58 unused) {
                            p58Var = null;
                        }
                        nif.l(p58Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((p58Var.g << 5) | p58Var.h));
                        int i3 = 16;
                        byteBuffer3.put((byte) ((p58Var.i > 0 ? 128 : 0) | (p58Var.l ? 64 : 0) | (p58Var.m ? 32 : 0) | (p58Var.n ? 16 : 0) | (p58Var.o ? 8 : 0) | (p58Var.p ? 4 : 0) | p58Var.q));
                        if (p58Var.j) {
                            i = p58Var.k & 15;
                        } else {
                            i = 0;
                            i3 = 0;
                        }
                        byteBuffer3.put((byte) (i3 | i));
                        byteBuffer3.flip();
                    }
                }
                nif.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = wfe.a(byteBuffer2, wfe.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                nif.l(byteBuffer3, "csdHeader is null.");
                ikcVar.j = wfe.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                ikcVar.j = go2.b(byteBuffer.duplicate());
            }
        }
        nif.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", ikcVar.k == -9223372036854775807L);
        int i4 = x21Var.b;
        long j = x21Var.a;
        int i5 = x21Var.c;
        if (i4 != 0 && byteBuffer.remaining() != 0) {
            if ((i5 & 1) > 0) {
                ikcVar.i = true;
            }
            if (ikcVar.i || !ns7.m(str)) {
                ikcVar.f.addLast(new x21(j, byteBuffer.remaining(), i5));
                ikcVar.g.addLast(byteBuffer);
            }
        } else if ((i5 & 4) != 0) {
            ikcVar.k = j;
        }
        g(ikcVar);
        if (this.c.contains(ikcVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
