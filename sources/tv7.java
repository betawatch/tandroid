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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tv7 {
    public final ok4 a;
    public final ira b;
    public final ph6 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public bk9 m = bk9.a(0L, 0L);
    public long n = 0;

    public tv7(ok4 ok4Var, ira iraVar) {
        this.a = ok4Var;
        this.b = iraVar;
        ph6 ph6Var = new ph6();
        ph6Var.a = ByteBuffer.allocateDirect(0);
        this.f = ph6Var;
    }

    public final void a() {
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = s11.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            i4h.q(this.k - this.l >= j);
        }
        long j2 = this.l;
        ok4 ok4Var = this.a;
        ok4Var.a(j2);
        ok4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        i4h.q(longValue < 2147483647L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = ghe.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        ok4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = bk9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        ok4Var.b.truncate(j3);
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
            g((q5e) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((q5e) arrayList.get(i2));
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
        rz6 rz6Var = new rz6("auxiliary.tracks.offset", bArr, 0, 78);
        ira iraVar = this.b;
        iraVar.c(rz6Var);
        ByteBuffer g = s11.g();
        ira iraVar2 = new ira((byte) 10);
        iraVar2.c((rv7) iraVar.e);
        iraVar2.c(new rz6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
        int size = arrayList.size();
        byte[] bArr2 = new byte[size + 2];
        bArr2[0] = 1;
        bArr2[1] = (byte) size;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i4 >= size) {
                iraVar2.c(new rz6("auxiliary.tracks.map", bArr2, 0, 0));
                ByteBuffer l = s11.l(arrayList, iraVar2);
                long remaining = l.remaining() + g.remaining();
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putInt(1);
                String str = ghe.a;
                allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                allocate.putLong(remaining + 16);
                allocate.flip();
                ByteBuffer a = x1g.a(allocate, g, l);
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
                iraVar.c(new rz6("auxiliary.tracks.length", bArr3, 0, 78));
                a();
                ((HashSet) iraVar.d).remove(rz6Var);
                ok4 ok4Var = this.a;
                FileChannel fileChannel = ok4Var.b;
                long size2 = fileChannel.size();
                byte[] bArr4 = new byte[8];
                int i7 = 7;
                while (i7 >= 0) {
                    bArr4[i7] = (byte) (size2 & r18);
                    size2 >>= 8;
                    i7--;
                    j = j;
                }
                iraVar.c(new rz6("auxiliary.tracks.offset", bArr4, 0, 78));
                long size3 = fileChannel.size();
                a();
                i4h.q(size3 == fileChannel.size());
                ok4Var.a(fileChannel.size());
                ok4Var.write(a);
                return;
            }
            q5e q5eVar = (q5e) arrayList.get(i4);
            int i8 = q5eVar.b.h;
            if (i8 == 1) {
                i5 = 0;
            } else if (i8 == 2) {
                i5 = 1;
            } else if (i8 == 3) {
                continue;
            } else {
                if (i8 != 4) {
                    bt7.i(q5eVar.b.h, "Unsupported auxiliary track type ");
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
            e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.m.b.d()).longValue()), s11.l(this.c, this.b));
        }
    }

    public final void d() {
        ByteBuffer l = s11.l(this.c, this.b);
        int remaining = l.remaining();
        long remaining2 = l.remaining() + 8;
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        ok4 ok4Var = this.a;
        if (remaining2 <= j3) {
            ok4Var.a(j2);
            ok4Var.write(l);
            ok4Var.write(x1g.c("free", ByteBuffer.allocate((int) ((this.h - ok4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j4 = this.l;
            this.k = j4;
            ok4Var.a(j4);
            ok4Var.write(l);
            this.m = bk9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = x1g.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            ok4Var.a(this.g);
            ok4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        i4h.q(j >= ((Long) this.m.b.d()).longValue());
        i4h.q(j >= this.k);
        ok4 ok4Var = this.a;
        ok4Var.a(j);
        ok4Var.write(x1g.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = bk9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        long j2 = this.j + 8;
        ok4 ok4Var = this.a;
        ok4Var.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        ok4Var.write(allocate);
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
    public final void g(q5e q5eVar) {
        ok4 ok4Var = this.a;
        FileChannel fileChannel = ok4Var.b;
        ArrayDeque arrayDeque = q5eVar.g;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = q5eVar.f;
        i4h.q(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long j = 0;
        if (!this.e.getAndSet(true)) {
            ok4Var.a(0L);
            ok4Var.write(s11.g());
            if (this.i) {
                this.g = fileChannel.position();
                ok4Var.write(x1g.c("free", ByteBuffer.allocate(400000)));
                this.h = fileChannel.position();
            }
            this.j = fileChannel.position();
            ByteBuffer allocate = ByteBuffer.allocate(16);
            allocate.putInt(1);
            String str = ghe.a;
            allocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            allocate.putLong(16L);
            allocate.flip();
            ok4Var.write(allocate);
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
        q5eVar.d.add(Long.valueOf(this.l));
        q5eVar.e.add(Integer.valueOf(arrayDeque2.size()));
        do {
            r31 r31Var = (r31) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            cx4 cx4Var = q5eVar.b;
            String str2 = cx4Var.t;
            str2.getClass();
            boolean equals = str2.equals("video/dolby-vision");
            ph6 ph6Var = this.f;
            if (equals) {
                Pair h = s11.h(cx4Var);
                h.getClass();
            } else {
                if (!str2.equals("video/avc")) {
                }
                zn2 zn2Var = zn2.b;
                if (byteBuffer.hasRemaining()) {
                    tq9 a = kyf.a(byteBuffer);
                    int i = 0;
                    for (int i2 = 0; i2 < a.d; i2++) {
                        i += ((ByteBuffer) a.get(i2)).remaining() + 4;
                    }
                    i4h.f(i >= 0);
                    if (ph6Var.a.remaining() < i) {
                        ph6Var.a = ByteBuffer.allocateDirect(Math.max(i, ph6Var.a.capacity() << 1));
                    }
                    ByteBuffer slice = ph6Var.a.slice();
                    ByteBuffer byteBuffer2 = ph6Var.a;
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
                r31Var = new r31(r31Var.a, byteBuffer.remaining(), r31Var.c);
            }
            c(byteBuffer.remaining());
            ok4Var.a(this.l);
            this.l += fileChannel.write(byteBuffer);
            ph6Var.a.clear();
            q5eVar.c.add(r31Var);
        } while (!arrayDeque2.isEmpty());
        i4h.q(this.l <= this.k);
    }

    public final void h(q5e q5eVar, ByteBuffer byteBuffer, r31 r31Var) {
        z68 z68Var;
        int i;
        cx4 cx4Var = q5eVar.b;
        String str = cx4Var.t;
        if (cx4Var.w.isEmpty() && q5eVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = b3h.b(duplicate);
                int size = b.size();
                int i2 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i2 < size) {
                    Object obj = b.get(i2);
                    i2++;
                    y68 y68Var = (y68) obj;
                    byte b2 = y68Var.a;
                    if (b2 == 5) {
                        arrayList.add(c0g.a(y68Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = c0g.a(y68Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            z68Var = new z68(y68Var);
                        } catch (x68 unused) {
                            z68Var = null;
                        }
                        i4h.l(z68Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((z68Var.g << 5) | z68Var.h));
                        int i3 = 16;
                        byteBuffer3.put((byte) ((z68Var.i > 0 ? 128 : 0) | (z68Var.l ? 64 : 0) | (z68Var.m ? 32 : 0) | (z68Var.n ? 16 : 0) | (z68Var.o ? 8 : 0) | (z68Var.p ? 4 : 0) | z68Var.q));
                        if (z68Var.j) {
                            i = z68Var.k & 15;
                        } else {
                            i = 0;
                            i3 = 0;
                        }
                        byteBuffer3.put((byte) (i3 | i));
                        byteBuffer3.flip();
                    }
                }
                i4h.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = x1g.a(byteBuffer2, x1g.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                i4h.l(byteBuffer3, "csdHeader is null.");
                q5eVar.j = x1g.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                q5eVar.j = ap2.b(byteBuffer.duplicate());
            }
        }
        i4h.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", q5eVar.k == -9223372036854775807L);
        int i4 = r31Var.b;
        long j = r31Var.a;
        int i5 = r31Var.c;
        if (i4 != 0 && byteBuffer.remaining() != 0) {
            if ((i5 & 1) > 0) {
                q5eVar.i = true;
            }
            if (q5eVar.i || !vt7.m(str)) {
                q5eVar.f.addLast(new r31(j, byteBuffer.remaining(), i5));
                q5eVar.g.addLast(byteBuffer);
            }
        } else if ((i5 & 4) != 0) {
            q5eVar.k = j;
        }
        g(q5eVar);
        if (this.c.contains(q5eVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
