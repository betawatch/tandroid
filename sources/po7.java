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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class po7 {
    public final vg4 a;
    public final ewf b;
    public final lb6 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public ab9 m = ab9.a(0L, 0L);
    public long n = 0;

    public po7(vg4 vg4Var, ewf ewfVar) {
        this.a = vg4Var;
        this.b = ewfVar;
        lb6 lb6Var = new lb6();
        lb6Var.a = ByteBuffer.allocateDirect(0);
        this.f = lb6Var;
    }

    public final void a() {
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = q01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            evh.q(this.k - this.l >= j);
        }
        long j2 = this.l;
        vg4 vg4Var = this.a;
        vg4Var.a(j2);
        vg4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        evh.q(longValue < 2147483647L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = t7f.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        vg4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = ab9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        vg4Var.b.truncate(j3);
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
            g((rwe) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((rwe) arrayList.get(i2));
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
        ts6 ts6Var = new ts6("auxiliary.tracks.offset", bArr, 0, 78);
        ewf ewfVar = this.b;
        ewfVar.d(ts6Var);
        ByteBuffer g = q01.g();
        ewf ewfVar2 = new ewf((byte) 10);
        ewfVar2.d((oo7) ewfVar.e);
        ewfVar2.d(new ts6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
        int size = arrayList.size();
        byte[] bArr2 = new byte[size + 2];
        bArr2[0] = 1;
        bArr2[1] = (byte) size;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i4 >= size) {
                ewfVar2.d(new ts6("auxiliary.tracks.map", bArr2, 0, 0));
                ByteBuffer l = q01.l(arrayList, ewfVar2);
                long remaining = l.remaining() + g.remaining();
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putInt(1);
                String str = t7f.a;
                allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                allocate.putLong(remaining + 16);
                allocate.flip();
                ByteBuffer a = osg.a(allocate, g, l);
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
                ewfVar.d(new ts6("auxiliary.tracks.length", bArr3, 0, 78));
                a();
                ((HashSet) ewfVar.d).remove(ts6Var);
                vg4 vg4Var = this.a;
                FileChannel fileChannel = vg4Var.b;
                long size2 = fileChannel.size();
                byte[] bArr4 = new byte[8];
                int i7 = 7;
                while (i7 >= 0) {
                    bArr4[i7] = (byte) (size2 & r18);
                    size2 >>= 8;
                    i7--;
                    j = j;
                }
                ewfVar.d(new ts6("auxiliary.tracks.offset", bArr4, 0, 78));
                long size3 = fileChannel.size();
                a();
                evh.q(size3 == fileChannel.size());
                vg4Var.a(fileChannel.size());
                vg4Var.write(a);
                return;
            }
            rwe rweVar = (rwe) arrayList.get(i4);
            int i8 = rweVar.b.h;
            if (i8 == 1) {
                i5 = 0;
            } else if (i8 == 2) {
                i5 = 1;
            } else if (i8 == 3) {
                continue;
            } else {
                if (i8 != 4) {
                    yl7.i(rweVar.b.h, "Unsupported auxiliary track type ");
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
            e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.m.b.d()).longValue()), q01.l(this.c, this.b));
        }
    }

    public final void d() {
        ByteBuffer l = q01.l(this.c, this.b);
        int remaining = l.remaining();
        long remaining2 = l.remaining() + 8;
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        vg4 vg4Var = this.a;
        if (remaining2 <= j3) {
            vg4Var.a(j2);
            vg4Var.write(l);
            vg4Var.write(osg.c("free", ByteBuffer.allocate((int) ((this.h - vg4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j4 = this.l;
            this.k = j4;
            vg4Var.a(j4);
            vg4Var.write(l);
            this.m = ab9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = osg.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            vg4Var.a(this.g);
            vg4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        evh.q(j >= ((Long) this.m.b.d()).longValue());
        evh.q(j >= this.k);
        vg4 vg4Var = this.a;
        vg4Var.a(j);
        vg4Var.write(osg.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = ab9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        long j2 = this.j + 8;
        vg4 vg4Var = this.a;
        vg4Var.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        vg4Var.write(allocate);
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
    public final void g(rwe rweVar) {
        vg4 vg4Var = this.a;
        FileChannel fileChannel = vg4Var.b;
        ArrayDeque arrayDeque = rweVar.g;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = rweVar.f;
        evh.q(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long j = 0;
        if (!this.e.getAndSet(true)) {
            vg4Var.a(0L);
            vg4Var.write(q01.g());
            if (this.i) {
                this.g = fileChannel.position();
                vg4Var.write(osg.c("free", ByteBuffer.allocate(400000)));
                this.h = fileChannel.position();
            }
            this.j = fileChannel.position();
            ByteBuffer allocate = ByteBuffer.allocate(16);
            allocate.putInt(1);
            String str = t7f.a;
            allocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            allocate.putLong(16L);
            allocate.flip();
            vg4Var.write(allocate);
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
        rweVar.d.add(Long.valueOf(this.l));
        rweVar.e.add(Integer.valueOf(arrayDeque2.size()));
        do {
            p21 p21Var = (p21) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            dt4 dt4Var = rweVar.b;
            String str2 = dt4Var.t;
            str2.getClass();
            boolean equals = str2.equals("video/dolby-vision");
            lb6 lb6Var = this.f;
            if (equals) {
                Pair h = q01.h(dt4Var);
                h.getClass();
            } else {
                if (!str2.equals("video/avc")) {
                }
                kl2 kl2Var = kl2.b;
                if (byteBuffer.hasRemaining()) {
                    oh9 a = xog.a(byteBuffer);
                    int i = 0;
                    for (int i2 = 0; i2 < a.d; i2++) {
                        i += ((ByteBuffer) a.get(i2)).remaining() + 4;
                    }
                    evh.f(i >= 0);
                    if (lb6Var.a.remaining() < i) {
                        lb6Var.a = ByteBuffer.allocateDirect(Math.max(i, lb6Var.a.capacity() << 1));
                    }
                    ByteBuffer slice = lb6Var.a.slice();
                    ByteBuffer byteBuffer2 = lb6Var.a;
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
                p21Var = new p21(p21Var.a, byteBuffer.remaining(), p21Var.c);
            }
            c(byteBuffer.remaining());
            vg4Var.a(this.l);
            this.l += fileChannel.write(byteBuffer);
            lb6Var.a.clear();
            rweVar.c.add(p21Var);
        } while (!arrayDeque2.isEmpty());
        evh.q(this.l <= this.k);
    }

    public final void h(rwe rweVar, ByteBuffer byteBuffer, p21 p21Var) {
        sz7 sz7Var;
        int i;
        dt4 dt4Var = rweVar.b;
        String str = dt4Var.t;
        if (dt4Var.w.isEmpty() && rweVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = uth.b(duplicate);
                int size = b.size();
                int i2 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i2 < size) {
                    Object obj = b.get(i2);
                    i2++;
                    rz7 rz7Var = (rz7) obj;
                    byte b2 = rz7Var.a;
                    if (b2 == 5) {
                        arrayList.add(vqg.a(rz7Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = vqg.a(rz7Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            sz7Var = new sz7(rz7Var);
                        } catch (qz7 unused) {
                            sz7Var = null;
                        }
                        evh.l(sz7Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((sz7Var.g << 5) | sz7Var.h));
                        int i3 = 16;
                        byteBuffer3.put((byte) ((sz7Var.i > 0 ? 128 : 0) | (sz7Var.l ? 64 : 0) | (sz7Var.m ? 32 : 0) | (sz7Var.n ? 16 : 0) | (sz7Var.o ? 8 : 0) | (sz7Var.p ? 4 : 0) | sz7Var.q));
                        if (sz7Var.j) {
                            i = sz7Var.k & 15;
                        } else {
                            i = 0;
                            i3 = 0;
                        }
                        byteBuffer3.put((byte) (i3 | i));
                        byteBuffer3.flip();
                    }
                }
                evh.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = osg.a(byteBuffer2, osg.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                evh.l(byteBuffer3, "csdHeader is null.");
                rweVar.j = osg.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                rweVar.j = lm2.b(byteBuffer.duplicate());
            }
        }
        evh.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", rweVar.k == -9223372036854775807L);
        int i4 = p21Var.b;
        long j = p21Var.a;
        int i5 = p21Var.c;
        if (i4 != 0 && byteBuffer.remaining() != 0) {
            if ((i5 & 1) > 0) {
                rweVar.i = true;
            }
            if (rweVar.i || !sm7.m(str)) {
                rweVar.f.addLast(new p21(j, byteBuffer.remaining(), i5));
                rweVar.g.addLast(byteBuffer);
            }
        } else if ((i5 & 4) != 0) {
            rweVar.k = j;
        }
        g(rweVar);
        if (this.c.contains(rweVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
