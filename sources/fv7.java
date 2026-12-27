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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fv7 {
    public final nk4 a;
    public final jqa b;
    public final nh6 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public bj9 m = bj9.a(0L, 0L);
    public long n = 0;

    public fv7(nk4 nk4Var, jqa jqaVar) {
        this.a = nk4Var;
        this.b = jqaVar;
        nh6 nh6Var = new nh6();
        nh6Var.a = ByteBuffer.allocateDirect(0);
        this.f = nh6Var;
    }

    public final void a() {
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = r11.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            v2h.q(this.k - this.l >= j);
        }
        long j2 = this.l;
        nk4 nk4Var = this.a;
        nk4Var.a(j2);
        nk4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        v2h.q(longValue < 2147483647L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = ufe.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        nk4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = bj9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        nk4Var.b.truncate(j3);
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
            g((d4e) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((d4e) arrayList.get(i2));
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
        dz6 dz6Var = new dz6("auxiliary.tracks.offset", bArr, 0, 78);
        jqa jqaVar = this.b;
        jqaVar.c(dz6Var);
        ByteBuffer g = r11.g();
        jqa jqaVar2 = new jqa((byte) 10);
        jqaVar2.c((dv7) jqaVar.e);
        jqaVar2.c(new dz6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
        int size = arrayList.size();
        byte[] bArr2 = new byte[size + 2];
        bArr2[0] = 1;
        bArr2[1] = (byte) size;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i4 >= size) {
                jqaVar2.c(new dz6("auxiliary.tracks.map", bArr2, 0, 0));
                ByteBuffer l = r11.l(arrayList, jqaVar2);
                long remaining = l.remaining() + g.remaining();
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putInt(1);
                String str = ufe.a;
                allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                allocate.putLong(remaining + 16);
                allocate.flip();
                ByteBuffer a = j0g.a(allocate, g, l);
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
                jqaVar.c(new dz6("auxiliary.tracks.length", bArr3, 0, 78));
                a();
                ((HashSet) jqaVar.d).remove(dz6Var);
                nk4 nk4Var = this.a;
                FileChannel fileChannel = nk4Var.b;
                long size2 = fileChannel.size();
                byte[] bArr4 = new byte[8];
                int i7 = 7;
                while (i7 >= 0) {
                    bArr4[i7] = (byte) (size2 & r18);
                    size2 >>= 8;
                    i7--;
                    j = j;
                }
                jqaVar.c(new dz6("auxiliary.tracks.offset", bArr4, 0, 78));
                long size3 = fileChannel.size();
                a();
                v2h.q(size3 == fileChannel.size());
                nk4Var.a(fileChannel.size());
                nk4Var.write(a);
                return;
            }
            d4e d4eVar = (d4e) arrayList.get(i4);
            int i8 = d4eVar.b.h;
            if (i8 == 1) {
                i5 = 0;
            } else if (i8 == 2) {
                i5 = 1;
            } else if (i8 == 3) {
                continue;
            } else {
                if (i8 != 4) {
                    ns7.i(d4eVar.b.h, "Unsupported auxiliary track type ");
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
            e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.m.b.d()).longValue()), r11.l(this.c, this.b));
        }
    }

    public final void d() {
        ByteBuffer l = r11.l(this.c, this.b);
        int remaining = l.remaining();
        long remaining2 = l.remaining() + 8;
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        nk4 nk4Var = this.a;
        if (remaining2 <= j3) {
            nk4Var.a(j2);
            nk4Var.write(l);
            nk4Var.write(j0g.c("free", ByteBuffer.allocate((int) ((this.h - nk4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j4 = this.l;
            this.k = j4;
            nk4Var.a(j4);
            nk4Var.write(l);
            this.m = bj9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = j0g.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            nk4Var.a(this.g);
            nk4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        v2h.q(j >= ((Long) this.m.b.d()).longValue());
        v2h.q(j >= this.k);
        nk4 nk4Var = this.a;
        nk4Var.a(j);
        nk4Var.write(j0g.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = bj9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        long j2 = this.j + 8;
        nk4 nk4Var = this.a;
        nk4Var.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        nk4Var.write(allocate);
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
    public final void g(d4e d4eVar) {
        nk4 nk4Var = this.a;
        FileChannel fileChannel = nk4Var.b;
        ArrayDeque arrayDeque = d4eVar.g;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = d4eVar.f;
        v2h.q(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long j = 0;
        if (!this.e.getAndSet(true)) {
            nk4Var.a(0L);
            nk4Var.write(r11.g());
            if (this.i) {
                this.g = fileChannel.position();
                nk4Var.write(j0g.c("free", ByteBuffer.allocate(400000)));
                this.h = fileChannel.position();
            }
            this.j = fileChannel.position();
            ByteBuffer allocate = ByteBuffer.allocate(16);
            allocate.putInt(1);
            String str = ufe.a;
            allocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            allocate.putLong(16L);
            allocate.flip();
            nk4Var.write(allocate);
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
        d4eVar.d.add(Long.valueOf(this.l));
        d4eVar.e.add(Integer.valueOf(arrayDeque2.size()));
        do {
            q31 q31Var = (q31) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            bx4 bx4Var = d4eVar.b;
            String str2 = bx4Var.t;
            str2.getClass();
            boolean equals = str2.equals("video/dolby-vision");
            nh6 nh6Var = this.f;
            if (equals) {
                Pair h = r11.h(bx4Var);
                h.getClass();
            } else {
                if (!str2.equals("video/avc")) {
                }
                yn2 yn2Var = yn2.b;
                if (byteBuffer.hasRemaining()) {
                    up9 a = wwf.a(byteBuffer);
                    int i = 0;
                    for (int i2 = 0; i2 < a.d; i2++) {
                        i += ((ByteBuffer) a.get(i2)).remaining() + 4;
                    }
                    v2h.f(i >= 0);
                    if (nh6Var.a.remaining() < i) {
                        nh6Var.a = ByteBuffer.allocateDirect(Math.max(i, nh6Var.a.capacity() << 1));
                    }
                    ByteBuffer slice = nh6Var.a.slice();
                    ByteBuffer byteBuffer2 = nh6Var.a;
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
                q31Var = new q31(q31Var.a, byteBuffer.remaining(), q31Var.c);
            }
            c(byteBuffer.remaining());
            nk4Var.a(this.l);
            this.l += fileChannel.write(byteBuffer);
            nh6Var.a.clear();
            d4eVar.c.add(q31Var);
        } while (!arrayDeque2.isEmpty());
        v2h.q(this.l <= this.k);
    }

    public final void h(d4e d4eVar, ByteBuffer byteBuffer, q31 q31Var) {
        l68 l68Var;
        int i;
        bx4 bx4Var = d4eVar.b;
        String str = bx4Var.t;
        if (bx4Var.w.isEmpty() && d4eVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = p1h.b(duplicate);
                int size = b.size();
                int i2 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i2 < size) {
                    Object obj = b.get(i2);
                    i2++;
                    k68 k68Var = (k68) obj;
                    byte b2 = k68Var.a;
                    if (b2 == 5) {
                        arrayList.add(uyf.a(k68Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = uyf.a(k68Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            l68Var = new l68(k68Var);
                        } catch (j68 unused) {
                            l68Var = null;
                        }
                        v2h.l(l68Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((l68Var.g << 5) | l68Var.h));
                        int i3 = 16;
                        byteBuffer3.put((byte) ((l68Var.i > 0 ? 128 : 0) | (l68Var.l ? 64 : 0) | (l68Var.m ? 32 : 0) | (l68Var.n ? 16 : 0) | (l68Var.o ? 8 : 0) | (l68Var.p ? 4 : 0) | l68Var.q));
                        if (l68Var.j) {
                            i = l68Var.k & 15;
                        } else {
                            i = 0;
                            i3 = 0;
                        }
                        byteBuffer3.put((byte) (i3 | i));
                        byteBuffer3.flip();
                    }
                }
                v2h.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = j0g.a(byteBuffer2, j0g.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                v2h.l(byteBuffer3, "csdHeader is null.");
                d4eVar.j = j0g.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                d4eVar.j = zo2.b(byteBuffer.duplicate());
            }
        }
        v2h.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", d4eVar.k == -9223372036854775807L);
        int i4 = q31Var.b;
        long j = q31Var.a;
        int i5 = q31Var.c;
        if (i4 != 0 && byteBuffer.remaining() != 0) {
            if ((i5 & 1) > 0) {
                d4eVar.i = true;
            }
            if (d4eVar.i || !ht7.m(str)) {
                d4eVar.f.addLast(new q31(j, byteBuffer.remaining(), i5));
                d4eVar.g.addLast(byteBuffer);
            }
        } else if ((i5 & 4) != 0) {
            d4eVar.k = j;
        }
        g(d4eVar);
        if (this.c.contains(d4eVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
