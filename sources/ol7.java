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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ol7 {
    public final se4 a;
    public final r7g b;
    public final b93 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public l79 m = l79.a(0L, 0L);
    public long n = 0;

    public ol7(se4 se4Var, r7g r7gVar) {
        this.a = se4Var;
        this.b = r7gVar;
        b93 b93Var = new b93();
        b93Var.a = ByteBuffer.allocateDirect(0);
        this.f = b93Var;
    }

    public final void a() {
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = g01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            a7i.q(this.k - this.l >= j);
        }
        long j2 = this.l;
        se4 se4Var = this.a;
        se4Var.a(j2);
        se4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        a7i.q(longValue < 2147483647L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = pjf.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        se4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = l79.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        se4Var.b.truncate(j3);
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
            g((d8f) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((d8f) arrayList.get(i2));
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
        eq6 eq6Var = new eq6("auxiliary.tracks.offset", bArr, 0, 78);
        r7g r7gVar = this.b;
        r7gVar.e(eq6Var);
        ByteBuffer g = g01.g();
        r7g r7gVar2 = new r7g((byte) 10);
        r7gVar2.e((nl7) r7gVar.d);
        r7gVar2.e(new eq6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
        int size = arrayList.size();
        byte[] bArr2 = new byte[size + 2];
        bArr2[0] = 1;
        bArr2[1] = (byte) size;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i4 >= size) {
                r7gVar2.e(new eq6("auxiliary.tracks.map", bArr2, 0, 0));
                ByteBuffer l = g01.l(arrayList, r7gVar2);
                long remaining = l.remaining() + g.remaining();
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putInt(1);
                String str = pjf.a;
                allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                allocate.putLong(remaining + 16);
                allocate.flip();
                ByteBuffer a = f4h.a(allocate, g, l);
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
                r7gVar.e(new eq6("auxiliary.tracks.length", bArr3, 0, 78));
                a();
                ((HashSet) r7gVar.c).remove(eq6Var);
                se4 se4Var = this.a;
                FileChannel fileChannel = se4Var.b;
                long size2 = fileChannel.size();
                byte[] bArr4 = new byte[8];
                int i7 = 7;
                while (i7 >= 0) {
                    bArr4[i7] = (byte) (size2 & r18);
                    size2 >>= 8;
                    i7--;
                    j = j;
                }
                r7gVar.e(new eq6("auxiliary.tracks.offset", bArr4, 0, 78));
                long size3 = fileChannel.size();
                a();
                a7i.q(size3 == fileChannel.size());
                se4Var.a(fileChannel.size());
                se4Var.write(a);
                return;
            }
            d8f d8fVar = (d8f) arrayList.get(i4);
            int i8 = d8fVar.b.h;
            if (i8 == 1) {
                i5 = 0;
            } else if (i8 == 2) {
                i5 = 1;
            } else if (i8 == 3) {
                continue;
            } else {
                if (i8 != 4) {
                    xi7.i(d8fVar.b.h, "Unsupported auxiliary track type ");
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
            e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.m.b.d()).longValue()), g01.l(this.c, this.b));
        }
    }

    public final void d() {
        ByteBuffer l = g01.l(this.c, this.b);
        int remaining = l.remaining();
        long remaining2 = l.remaining() + 8;
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        se4 se4Var = this.a;
        if (remaining2 <= j3) {
            se4Var.a(j2);
            se4Var.write(l);
            se4Var.write(f4h.c("free", ByteBuffer.allocate((int) ((this.h - se4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j4 = this.l;
            this.k = j4;
            se4Var.a(j4);
            se4Var.write(l);
            this.m = l79.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = f4h.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            se4Var.a(this.g);
            se4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        a7i.q(j >= ((Long) this.m.b.d()).longValue());
        a7i.q(j >= this.k);
        se4 se4Var = this.a;
        se4Var.a(j);
        se4Var.write(f4h.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = l79.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        long j2 = this.j + 8;
        se4 se4Var = this.a;
        se4Var.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        se4Var.write(allocate);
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
    public final void g(d8f d8fVar) {
        se4 se4Var = this.a;
        FileChannel fileChannel = se4Var.b;
        ArrayDeque arrayDeque = d8fVar.g;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = d8fVar.f;
        a7i.q(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long j = 0;
        if (!this.e.getAndSet(true)) {
            se4Var.a(0L);
            se4Var.write(g01.g());
            if (this.i) {
                this.g = fileChannel.position();
                se4Var.write(f4h.c("free", ByteBuffer.allocate(400000)));
                this.h = fileChannel.position();
            }
            this.j = fileChannel.position();
            ByteBuffer allocate = ByteBuffer.allocate(16);
            allocate.putInt(1);
            String str = pjf.a;
            allocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            allocate.putLong(16L);
            allocate.flip();
            se4Var.write(allocate);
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
        d8fVar.d.add(Long.valueOf(this.l));
        d8fVar.e.add(Integer.valueOf(arrayDeque2.size()));
        do {
            e21 e21Var = (e21) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            qq4 qq4Var = d8fVar.b;
            String str2 = qq4Var.t;
            str2.getClass();
            boolean equals = str2.equals("video/dolby-vision");
            b93 b93Var = this.f;
            if (equals) {
                Pair h = g01.h(qq4Var);
                h.getClass();
            } else {
                if (!str2.equals("video/avc")) {
                }
                yj2 yj2Var = yj2.b;
                if (byteBuffer.hasRemaining()) {
                    wd9 a = f0h.a(byteBuffer);
                    int i = 0;
                    for (int i2 = 0; i2 < a.d; i2++) {
                        i += ((ByteBuffer) a.get(i2)).remaining() + 4;
                    }
                    a7i.f(i >= 0);
                    if (((ByteBuffer) b93Var.a).remaining() < i) {
                        b93Var.a = ByteBuffer.allocateDirect(Math.max(i, ((ByteBuffer) b93Var.a).capacity() << 1));
                    }
                    ByteBuffer slice = ((ByteBuffer) b93Var.a).slice();
                    ByteBuffer byteBuffer2 = (ByteBuffer) b93Var.a;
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
                e21Var = new e21(e21Var.a, byteBuffer.remaining(), e21Var.c);
            }
            c(byteBuffer.remaining());
            se4Var.a(this.l);
            this.l += fileChannel.write(byteBuffer);
            ((ByteBuffer) b93Var.a).clear();
            d8fVar.c.add(e21Var);
        } while (!arrayDeque2.isEmpty());
        a7i.q(this.l <= this.k);
    }

    public final void h(d8f d8fVar, ByteBuffer byteBuffer, e21 e21Var) {
        rw7 rw7Var;
        int i;
        qq4 qq4Var = d8fVar.b;
        String str = qq4Var.t;
        if (qq4Var.w.isEmpty() && d8fVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = u5i.b(duplicate);
                int size = b.size();
                int i2 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i2 < size) {
                    Object obj = b.get(i2);
                    i2++;
                    qw7 qw7Var = (qw7) obj;
                    byte b2 = qw7Var.a;
                    if (b2 == 5) {
                        arrayList.add(e2h.a(qw7Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = e2h.a(qw7Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            rw7Var = new rw7(qw7Var);
                        } catch (pw7 unused) {
                            rw7Var = null;
                        }
                        a7i.l(rw7Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((rw7Var.g << 5) | rw7Var.h));
                        int i3 = 16;
                        byteBuffer3.put((byte) ((rw7Var.i > 0 ? 128 : 0) | (rw7Var.l ? 64 : 0) | (rw7Var.m ? 32 : 0) | (rw7Var.n ? 16 : 0) | (rw7Var.o ? 8 : 0) | (rw7Var.p ? 4 : 0) | rw7Var.q));
                        if (rw7Var.j) {
                            i = rw7Var.k & 15;
                        } else {
                            i = 0;
                            i3 = 0;
                        }
                        byteBuffer3.put((byte) (i3 | i));
                        byteBuffer3.flip();
                    }
                }
                a7i.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = f4h.a(byteBuffer2, f4h.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                a7i.l(byteBuffer3, "csdHeader is null.");
                d8fVar.j = f4h.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                d8fVar.j = zk2.b(byteBuffer.duplicate());
            }
        }
        a7i.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", d8fVar.k == -9223372036854775807L);
        int i4 = e21Var.b;
        long j = e21Var.a;
        int i5 = e21Var.c;
        if (i4 != 0 && byteBuffer.remaining() != 0) {
            if ((i5 & 1) > 0) {
                d8fVar.i = true;
            }
            if (d8fVar.i || !rj7.m(str)) {
                d8fVar.f.addLast(new e21(j, byteBuffer.remaining(), i5));
                d8fVar.g.addLast(byteBuffer);
            }
        } else if ((i5 & 4) != 0) {
            d8fVar.k = j;
        }
        g(d8fVar);
        if (this.c.contains(d8fVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
