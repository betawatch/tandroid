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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class up7 {
    public final wg4 a;
    public final zzf b;
    public final pb6 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public tc9 m = tc9.a(0L, 0L);
    public long n = 0;

    public up7(wg4 wg4Var, zzf zzfVar) {
        this.a = wg4Var;
        this.b = zzfVar;
        pb6 pb6Var = new pb6();
        pb6Var.a = ByteBuffer.allocateDirect(0);
        this.f = pb6Var;
    }

    public final void a() {
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = r01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            wyh.q(this.k - this.l >= j);
        }
        long j2 = this.l;
        wg4 wg4Var = this.a;
        wg4Var.a(j2);
        wg4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        wyh.q(longValue < 2147483647L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = lbf.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        wg4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = tc9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        wg4Var.b.truncate(j3);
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
            g((vze) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((vze) arrayList.get(i2));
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
        au6 au6Var = new au6("auxiliary.tracks.offset", bArr, 0, 78);
        zzf zzfVar = this.b;
        zzfVar.d(au6Var);
        ByteBuffer g = r01.g();
        zzf zzfVar2 = new zzf((byte) 10);
        zzfVar2.d((tp7) zzfVar.e);
        zzfVar2.d(new au6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
        int size = arrayList.size();
        byte[] bArr2 = new byte[size + 2];
        bArr2[0] = 1;
        bArr2[1] = (byte) size;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i4 >= size) {
                zzfVar2.d(new au6("auxiliary.tracks.map", bArr2, 0, 0));
                ByteBuffer l = r01.l(arrayList, zzfVar2);
                long remaining = l.remaining() + g.remaining();
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putInt(1);
                String str = lbf.a;
                allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                allocate.putLong(remaining + 16);
                allocate.flip();
                ByteBuffer a = gwg.a(allocate, g, l);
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
                zzfVar.d(new au6("auxiliary.tracks.length", bArr3, 0, 78));
                a();
                ((HashSet) zzfVar.d).remove(au6Var);
                wg4 wg4Var = this.a;
                FileChannel fileChannel = wg4Var.b;
                long size2 = fileChannel.size();
                byte[] bArr4 = new byte[8];
                int i7 = 7;
                while (i7 >= 0) {
                    bArr4[i7] = (byte) (size2 & r18);
                    size2 >>= 8;
                    i7--;
                    j = j;
                }
                zzfVar.d(new au6("auxiliary.tracks.offset", bArr4, 0, 78));
                long size3 = fileChannel.size();
                a();
                wyh.q(size3 == fileChannel.size());
                wg4Var.a(fileChannel.size());
                wg4Var.write(a);
                return;
            }
            vze vzeVar = (vze) arrayList.get(i4);
            int i8 = vzeVar.b.h;
            if (i8 == 1) {
                i5 = 0;
            } else if (i8 == 2) {
                i5 = 1;
            } else if (i8 == 3) {
                continue;
            } else {
                if (i8 != 4) {
                    dn7.i(vzeVar.b.h, "Unsupported auxiliary track type ");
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
            e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.m.b.d()).longValue()), r01.l(this.c, this.b));
        }
    }

    public final void d() {
        ByteBuffer l = r01.l(this.c, this.b);
        int remaining = l.remaining();
        long remaining2 = l.remaining() + 8;
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        wg4 wg4Var = this.a;
        if (remaining2 <= j3) {
            wg4Var.a(j2);
            wg4Var.write(l);
            wg4Var.write(gwg.c("free", ByteBuffer.allocate((int) ((this.h - wg4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j4 = this.l;
            this.k = j4;
            wg4Var.a(j4);
            wg4Var.write(l);
            this.m = tc9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = gwg.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            wg4Var.a(this.g);
            wg4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        wyh.q(j >= ((Long) this.m.b.d()).longValue());
        wyh.q(j >= this.k);
        wg4 wg4Var = this.a;
        wg4Var.a(j);
        wg4Var.write(gwg.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = tc9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        long j2 = this.j + 8;
        wg4 wg4Var = this.a;
        wg4Var.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        wg4Var.write(allocate);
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
    public final void g(vze vzeVar) {
        wg4 wg4Var = this.a;
        FileChannel fileChannel = wg4Var.b;
        ArrayDeque arrayDeque = vzeVar.g;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = vzeVar.f;
        wyh.q(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long j = 0;
        if (!this.e.getAndSet(true)) {
            wg4Var.a(0L);
            wg4Var.write(r01.g());
            if (this.i) {
                this.g = fileChannel.position();
                wg4Var.write(gwg.c("free", ByteBuffer.allocate(400000)));
                this.h = fileChannel.position();
            }
            this.j = fileChannel.position();
            ByteBuffer allocate = ByteBuffer.allocate(16);
            allocate.putInt(1);
            String str = lbf.a;
            allocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            allocate.putLong(16L);
            allocate.flip();
            wg4Var.write(allocate);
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
        vzeVar.d.add(Long.valueOf(this.l));
        vzeVar.e.add(Integer.valueOf(arrayDeque2.size()));
        do {
            q21 q21Var = (q21) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            et4 et4Var = vzeVar.b;
            String str2 = et4Var.t;
            str2.getClass();
            boolean equals = str2.equals("video/dolby-vision");
            pb6 pb6Var = this.f;
            if (equals) {
                Pair h = r01.h(et4Var);
                h.getClass();
            } else {
                if (!str2.equals("video/avc")) {
                }
                ll2 ll2Var = ll2.b;
                if (byteBuffer.hasRemaining()) {
                    gj9 a = msg.a(byteBuffer);
                    int i = 0;
                    for (int i2 = 0; i2 < a.d; i2++) {
                        i += ((ByteBuffer) a.get(i2)).remaining() + 4;
                    }
                    wyh.f(i >= 0);
                    if (pb6Var.a.remaining() < i) {
                        pb6Var.a = ByteBuffer.allocateDirect(Math.max(i, pb6Var.a.capacity() << 1));
                    }
                    ByteBuffer slice = pb6Var.a.slice();
                    ByteBuffer byteBuffer2 = pb6Var.a;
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
                q21Var = new q21(q21Var.a, byteBuffer.remaining(), q21Var.c);
            }
            c(byteBuffer.remaining());
            wg4Var.a(this.l);
            this.l += fileChannel.write(byteBuffer);
            pb6Var.a.clear();
            vzeVar.c.add(q21Var);
        } while (!arrayDeque2.isEmpty());
        wyh.q(this.l <= this.k);
    }

    public final void h(vze vzeVar, ByteBuffer byteBuffer, q21 q21Var) {
        y08 y08Var;
        int i;
        et4 et4Var = vzeVar.b;
        String str = et4Var.t;
        if (et4Var.w.isEmpty() && vzeVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = nxh.b(duplicate);
                int size = b.size();
                int i2 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i2 < size) {
                    Object obj = b.get(i2);
                    i2++;
                    x08 x08Var = (x08) obj;
                    byte b2 = x08Var.a;
                    if (b2 == 5) {
                        arrayList.add(mug.a(x08Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = mug.a(x08Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            y08Var = new y08(x08Var);
                        } catch (w08 unused) {
                            y08Var = null;
                        }
                        wyh.l(y08Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((y08Var.g << 5) | y08Var.h));
                        int i3 = 16;
                        byteBuffer3.put((byte) ((y08Var.i > 0 ? 128 : 0) | (y08Var.l ? 64 : 0) | (y08Var.m ? 32 : 0) | (y08Var.n ? 16 : 0) | (y08Var.o ? 8 : 0) | (y08Var.p ? 4 : 0) | y08Var.q));
                        if (y08Var.j) {
                            i = y08Var.k & 15;
                        } else {
                            i = 0;
                            i3 = 0;
                        }
                        byteBuffer3.put((byte) (i3 | i));
                        byteBuffer3.flip();
                    }
                }
                wyh.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = gwg.a(byteBuffer2, gwg.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                wyh.l(byteBuffer3, "csdHeader is null.");
                vzeVar.j = gwg.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                vzeVar.j = mm2.b(byteBuffer.duplicate());
            }
        }
        wyh.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", vzeVar.k == -9223372036854775807L);
        int i4 = q21Var.b;
        long j = q21Var.a;
        int i5 = q21Var.c;
        if (i4 != 0 && byteBuffer.remaining() != 0) {
            if ((i5 & 1) > 0) {
                vzeVar.i = true;
            }
            if (vzeVar.i || !xn7.m(str)) {
                vzeVar.f.addLast(new q21(j, byteBuffer.remaining(), i5));
                vzeVar.g.addLast(byteBuffer);
            }
        } else if ((i5 & 4) != 0) {
            vzeVar.k = j;
        }
        g(vzeVar);
        if (this.c.contains(vzeVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
