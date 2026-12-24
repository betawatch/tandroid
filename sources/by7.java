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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class by7 {
    public static final long t = ayc.X(500);
    public final String a;
    public final ei3 b;
    public final n4a c;
    public final SparseArray d;
    public final ix4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public xx7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    /* JADX WARN: Multi-variable type inference failed */
    public by7(String str, ei3 ei3Var, n4a n4aVar, int i, ix4 ix4Var) {
        this.a = str;
        this.b = ei3Var;
        this.c = n4aVar;
        boolean z = false;
        alf.f(i == 0 || i == 1);
        this.m = i;
        if ((i == 0 && ix4Var == null) || (i == 1 && ix4Var != null)) {
            z = true;
        }
        alf.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z);
        this.e = ix4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static ay7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        ay7 ay7Var = (ay7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            ay7 ay7Var2 = (ay7) sparseArray.valueAt(i);
            if (ay7Var2.f < ay7Var.f) {
                ay7Var = ay7Var2;
            }
        }
        return ay7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ix4 ix4Var) {
        int i;
        String str = ix4Var.t;
        int h = zt7.h(str);
        int i2 = 0;
        alf.h(h == 1 || h == 2, "Unsupported track format: %s", str);
        if (h == 2) {
            hx4 a = ix4Var.a();
            a.F = (ix4Var.G + this.r) % 360;
            ix4Var = new ix4(a);
            if (this.m == 1) {
                ix4 ix4Var2 = this.e;
                ix4Var2.getClass();
                boolean c = ix4Var.c(ix4Var2);
                List list = ix4Var.w;
                List list2 = ix4Var2.w;
                if (!c) {
                    if (Objects.equals(ix4Var2.t, "video/avc") && Objects.equals(ix4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bArr.length) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = v3e.c;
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
                    throw new zx7("Switching to MUXER_MODE_APPEND will fail.");
                }
                hx4 a2 = ix4Var.a();
                a2.v = list;
                ix4Var = new ix4(a2);
            }
        }
        if (this.m != 2) {
            int i5 = this.s;
            alf.p("The track count should be set before the formats are added.", i5 > 0);
            alf.p("All track formats have already been added.", this.d.size() < i5);
            alf.o(h, "There is already a track of type %s", !(this.d.indexOfKey(h) >= 0));
            xx7 xx7Var = this.l;
            if (xx7Var == null) {
                ei3 ei3Var = this.b;
                String str2 = this.a;
                Object obj = ei3Var.a;
                try {
                    fi3 fi3Var = new fi3(new t16(new tv7(new vk4(new FileOutputStream(str2)))));
                    this.l = fi3Var;
                    xx7Var = fi3Var;
                } catch (FileNotFoundException e) {
                    throw new yx7("Error creating file output stream", e);
                }
            }
            ay7 ay7Var = new ay7(xx7Var.k(ix4Var), ix4Var);
            if (h == 1 && (i = ix4Var.R) > 0) {
                this.q = ayc.g0(i, 1000000L, ix4Var.P, RoundingMode.FLOOR);
            }
            this.d.put(h, ay7Var);
            ayc.M(h);
            LinkedHashMap linkedHashMap = re3.a;
            synchronized (re3.class) {
            }
            if (ix4Var.m != null) {
                while (true) {
                    ot7[] ot7VarArr = ix4Var.m.a;
                    if (i2 >= ot7VarArr.length) {
                        break;
                    }
                    this.l.g(ot7VarArr[i2]);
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
                alf.q(this.d.indexOfKey(1) >= 0);
                ix4 ix4Var3 = ((ay7) this.d.get(1)).a;
                if (!Objects.equals(ix4Var3.t, ix4Var.t)) {
                    throw new zx7("Audio format mismatch - sampleMimeType: " + ix4Var3.t + " != " + ix4Var.t);
                }
                if (ix4Var3.N != ix4Var.N) {
                    throw new zx7("Audio format mismatch - channelCount: " + ix4Var3.N + " != " + ix4Var.N);
                }
                if (ix4Var3.P == ix4Var.P) {
                    if (!ix4Var3.c(ix4Var)) {
                        throw new zx7("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new zx7("Audio format mismatch - sampleRate: " + ix4Var3.P + " != " + ix4Var.P);
            }
            return;
        }
        alf.q(this.d.indexOfKey(2) >= 0);
        ix4 ix4Var4 = ((ay7) this.d.get(2)).a;
        if (!Objects.equals(ix4Var4.t, ix4Var.t)) {
            throw new zx7("Video format mismatch - sampleMimeType: " + ix4Var4.t + " != " + ix4Var.t);
        }
        if (ix4Var4.A != ix4Var.A) {
            throw new zx7("Video format mismatch - width: " + ix4Var4.A + " != " + ix4Var.A);
        }
        if (ix4Var4.B != ix4Var.B) {
            throw new zx7("Video format mismatch - height: " + ix4Var4.B + " != " + ix4Var.B);
        }
        if (ix4Var4.G == ix4Var.G) {
            ix4 ix4Var5 = this.e;
            ix4Var5.getClass();
            if (!ix4Var.c(ix4Var5)) {
                throw new zx7("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new zx7("Video format mismatch - rotationDegrees: " + ix4Var4.G + " != " + ix4Var.G);
    }

    public final void b(int i) {
        boolean z = true;
        if (i == 0 && this.m == 1) {
            return;
        }
        this.f = false;
        xx7 xx7Var = this.l;
        if (xx7Var != null) {
            try {
                xx7Var.close();
            } catch (yx7 e) {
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
            ye4 ye4Var = ((wg3) this.c.b).o;
            if (length <= 0 && length != -1) {
                z = false;
            }
            alf.d(length, "Invalid file size = %s", z);
            ye4Var.c = length;
        }
    }

    public final boolean d(String str) {
        return ((s16) this.b.a).a(zt7.h(str)).contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (zt7.h(r4.a.t) != r11) goto L14;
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
        alf.f(this.d.indexOfKey(i) >= 0);
        ay7 ay7Var = (ay7) this.d.get(i);
        SparseArray sparseArray = this.d;
        if (this.f) {
            if (sparseArray.size() != 1) {
                long j2 = j - ((ay7) sparseArray.get(i)).f;
                long j3 = t;
                if (j2 > j3) {
                    ay7 c = c(sparseArray);
                    c.getClass();
                }
                if (i != this.h) {
                    ay7 c2 = c(sparseArray);
                    c2.getClass();
                    this.i = c2.f;
                }
            }
            objArr = true;
            ayc.M(i);
            LinkedHashMap linkedHashMap = re3.a;
            synchronized (re3.class) {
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
            if (ay7Var.e == 0) {
                if (i == 2 && this.d.indexOfKey(1) >= 0 && j > 0) {
                    alf.q(this.p != -9223372036854775807L);
                    j3e.g("MuxerWrapper", "Shifting first video timestamp from " + j + " to zero.");
                    j = 0L;
                }
                ay7Var.c = j;
            }
            ay7Var.e++;
            ay7Var.d += byteBuffer.remaining();
            ay7Var.f = Math.max(ay7Var.f, j);
            ync yncVar = (ync) ((wg3) this.c.b).h.b;
            kf9 kf9Var = yncVar.t;
            if (kf9Var != null) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) kf9Var.d;
                scheduledFuture.getClass();
                scheduledFuture.cancel(false);
                kf9Var.d = ((ScheduledExecutorService) kf9Var.b).schedule(new g8d((jzb) kf9Var.c, (byte) 22), kf9Var.a, TimeUnit.MILLISECONDS);
            } else {
                alf.q(((long) yncVar.e) == -9223372036854775807L);
            }
            this.l.getClass();
            this.l.h(ay7Var.b, byteBuffer, new x31(j, byteBuffer.remaining(), z ? 1 : 0));
            ayc.M(i);
            re3.b();
            this.h = i;
            return true;
        }
        objArr = false;
        ayc.M(i);
        LinkedHashMap linkedHashMap2 = re3.a;
        synchronized (re3.class) {
        }
    }
}
