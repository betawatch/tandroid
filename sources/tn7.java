// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tn7 {
    public static final long t = pjf.X(500);
    public final String a;
    public final dig b;
    public final dig c;
    public final SparseArray d;
    public final qq4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public pn7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    /* JADX WARN: Multi-variable type inference failed */
    public tn7(String str, dig digVar, dig digVar2, int i, qq4 qq4Var) {
        this.a = str;
        this.b = digVar;
        this.c = digVar2;
        boolean z = false;
        a7i.f(i == 0 || i == 1);
        this.m = i;
        if ((i == 0 && qq4Var == null) || (i == 1 && qq4Var != null)) {
            z = true;
        }
        a7i.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z);
        this.e = qq4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static sn7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        sn7 sn7Var = (sn7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            sn7 sn7Var2 = (sn7) sparseArray.valueAt(i);
            if (sn7Var2.f < sn7Var.f) {
                sn7Var = sn7Var2;
            }
        }
        return sn7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(qq4 qq4Var) {
        int i;
        String str = qq4Var.t;
        int h = rj7.h(str);
        int i2 = 0;
        a7i.h(h == 1 || h == 2, "Unsupported track format: %s", str);
        if (h == 2) {
            pq4 a = qq4Var.a();
            a.F = (qq4Var.G + this.r) % 360;
            qq4Var = new qq4(a);
            if (this.m == 1) {
                qq4 qq4Var2 = this.e;
                qq4Var2.getClass();
                boolean c = qq4Var.c(qq4Var2);
                List list = qq4Var.w;
                List list2 = qq4Var2.w;
                if (!c) {
                    if (Objects.equals(qq4Var2.t, "video/avc") && Objects.equals(qq4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bArr.length) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = jpg.a;
                                        if (i4 < 4) {
                                            if (bArr[i4] != bArr3[i4]) {
                                                break;
                                            } else {
                                                i4++;
                                            }
                                        } else if ((bArr[4] & 31) == 7 && bArr[5] != 0) {
                                            if (bArr2[7] < bArr[7]) {
                                                list = list2;
                                            }
                                        }
                                    }
                                } else if (i3 != 7 && bArr[i3] != bArr2[i3]) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    list = null;
                }
                if (list == null) {
                    throw new rn7("Switching to MUXER_MODE_APPEND will fail.");
                }
                pq4 a2 = qq4Var.a();
                a2.v = list;
                qq4Var = new qq4(a2);
            }
        }
        if (this.m != 2) {
            int i5 = this.s;
            a7i.p("The track count should be set before the formats are added.", i5 > 0);
            a7i.p("All track formats have already been added.", this.d.size() < i5);
            a7i.o(h, "There is already a track of type %s", !(this.d.indexOfKey(h) >= 0));
            pn7 pn7Var = this.l;
            if (pn7Var == null) {
                dig digVar = this.b;
                String str2 = this.a;
                Object obj = digVar.a;
                try {
                    ld3 ld3Var = new ld3(new ns5(new ll7(new se4(new FileOutputStream(str2)))));
                    this.l = ld3Var;
                    pn7Var = ld3Var;
                } catch (FileNotFoundException e) {
                    throw new qn7("Error creating file output stream", e);
                }
            }
            sn7 sn7Var = new sn7(pn7Var.k(qq4Var), qq4Var);
            if (h == 1 && (i = qq4Var.R) > 0) {
                this.q = pjf.g0(i, 1000000L, qq4Var.P, RoundingMode.FLOOR);
            }
            this.d.put(h, sn7Var);
            pjf.M(h);
            LinkedHashMap linkedHashMap = y93.a;
            synchronized (y93.class) {
            }
            if (qq4Var.m != null) {
                while (true) {
                    gj7[] gj7VarArr = qq4Var.m.a;
                    if (i2 >= gj7VarArr.length) {
                        break;
                    }
                    this.l.g(gj7VarArr[i2]);
                    i2++;
                }
            }
            if (this.d.size() == i5) {
                this.f = true;
                return;
            }
            return;
        }
        if (h != 2) {
            if (h == 1) {
                a7i.q(this.d.indexOfKey(1) >= 0);
                qq4 qq4Var3 = ((sn7) this.d.get(1)).a;
                if (!Objects.equals(qq4Var3.t, qq4Var.t)) {
                    throw new rn7("Audio format mismatch - sampleMimeType: " + qq4Var3.t + " != " + qq4Var.t);
                }
                if (qq4Var3.N != qq4Var.N) {
                    throw new rn7("Audio format mismatch - channelCount: " + qq4Var3.N + " != " + qq4Var.N);
                }
                if (qq4Var3.P == qq4Var.P) {
                    if (!qq4Var3.c(qq4Var)) {
                        throw new rn7("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new rn7("Audio format mismatch - sampleRate: " + qq4Var3.P + " != " + qq4Var.P);
            }
            return;
        }
        a7i.q(this.d.indexOfKey(2) >= 0);
        qq4 qq4Var4 = ((sn7) this.d.get(2)).a;
        if (!Objects.equals(qq4Var4.t, qq4Var.t)) {
            throw new rn7("Video format mismatch - sampleMimeType: " + qq4Var4.t + " != " + qq4Var.t);
        }
        if (qq4Var4.A != qq4Var.A) {
            throw new rn7("Video format mismatch - width: " + qq4Var4.A + " != " + qq4Var.A);
        }
        if (qq4Var4.B != qq4Var.B) {
            throw new rn7("Video format mismatch - height: " + qq4Var4.B + " != " + qq4Var.B);
        }
        if (qq4Var4.G == qq4Var.G) {
            qq4 qq4Var5 = this.e;
            qq4Var5.getClass();
            if (!qq4Var.c(qq4Var5)) {
                throw new rn7("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new rn7("Video format mismatch - rotationDegrees: " + qq4Var4.G + " != " + qq4Var.G);
    }

    public final void b(int i) {
        boolean z = true;
        if (i == 0 && this.m == 1) {
            return;
        }
        this.f = false;
        pn7 pn7Var = this.l;
        if (pn7Var != null) {
            try {
                pn7Var.close();
            } catch (qn7 e) {
                if (i == 1) {
                    String message = e.getMessage();
                    message.getClass();
                    if (message.equals("Failed to stop the MediaMuxer")) {
                        return;
                    }
                }
                throw e;
            }
        }
        if (i == 0) {
            long length = new File(this.a).length();
            if (length <= 0) {
                length = -1;
            }
            c94 c94Var = ((dc3) this.c.a).o;
            if (length <= 0 && length != -1) {
                z = false;
            }
            a7i.d(length, "Invalid file size = %s", z);
            c94Var.c = length;
        }
    }

    public final boolean d(String str) {
        return ((ms5) this.b.a).a(rj7.h(str)).contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (rj7.h(r4.a.t) != r11) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        if ((r14 - r10.i) <= r6) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(int i, ByteBuffer byteBuffer, boolean z, long j) {
        Object[] objArr;
        a7i.f(this.d.indexOfKey(i) >= 0);
        sn7 sn7Var = (sn7) this.d.get(i);
        SparseArray sparseArray = this.d;
        if (this.f) {
            if (sparseArray.size() != 1) {
                long j2 = j - ((sn7) sparseArray.get(i)).f;
                long j3 = t;
                if (j2 > j3) {
                    sn7 c = c(sparseArray);
                    c.getClass();
                }
                if (i != this.h) {
                    sn7 c2 = c(sparseArray);
                    c2.getClass();
                    this.i = c2.f;
                }
            }
            objArr = true;
            pjf.M(i);
            LinkedHashMap linkedHashMap = y93.a;
            synchronized (y93.class) {
            }
            if (i == 2) {
                if (this.p == -9223372036854775807L) {
                    this.p = j;
                }
            } else if (i == 1) {
                j -= this.q;
            }
            if (objArr != true) {
                return false;
            }
            if (sn7Var.e == 0) {
                if (i == 2 && this.d.indexOfKey(1) >= 0 && j > 0) {
                    a7i.q(this.p != -9223372036854775807L);
                    log.g("MuxerWrapper", "Shifting first video timestamp from " + j + " to zero.");
                    j = 0L;
                }
                sn7Var.c = j;
            }
            sn7Var.e++;
            sn7Var.d += byteBuffer.remaining();
            sn7Var.f = Math.max(sn7Var.f, j);
            r9f r9fVar = (r9f) ((dc3) this.c.a).h.b;
            r29 r29Var = r9fVar.t;
            if (r29Var != null) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) r29Var.d;
                scheduledFuture.getClass();
                scheduledFuture.cancel(false);
                r29Var.d = ((ScheduledExecutorService) r29Var.b).schedule(new b5g((i9b) r29Var.c, (byte) 1), r29Var.a, TimeUnit.MILLISECONDS);
            } else {
                a7i.q(((long) r9fVar.e) == -9223372036854775807L);
            }
            this.l.getClass();
            this.l.h(sn7Var.b, byteBuffer, new e21(j, byteBuffer.remaining(), z ? 1 : 0));
            pjf.M(i);
            y93.b();
            this.h = i;
            return true;
        }
        objArr = false;
        pjf.M(i);
        LinkedHashMap linkedHashMap2 = y93.a;
        synchronized (y93.class) {
        }
    }
}
