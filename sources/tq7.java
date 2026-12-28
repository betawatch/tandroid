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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tq7 {
    public static final long t = t7f.X(500);
    public final String a;
    public final bf3 b;
    public final yu9 c;
    public final SparseArray d;
    public final dt4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public pq7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    /* JADX WARN: Multi-variable type inference failed */
    public tq7(String str, bf3 bf3Var, yu9 yu9Var, int i, dt4 dt4Var) {
        this.a = str;
        this.b = bf3Var;
        this.c = yu9Var;
        boolean z = false;
        evh.f(i == 0 || i == 1);
        this.m = i;
        if ((i == 0 && dt4Var == null) || (i == 1 && dt4Var != null)) {
            z = true;
        }
        evh.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z);
        this.e = dt4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static sq7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        sq7 sq7Var = (sq7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            sq7 sq7Var2 = (sq7) sparseArray.valueAt(i);
            if (sq7Var2.f < sq7Var.f) {
                sq7Var = sq7Var2;
            }
        }
        return sq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(dt4 dt4Var) {
        int i;
        String str = dt4Var.t;
        int h = sm7.h(str);
        int i2 = 0;
        evh.h(h == 1 || h == 2, "Unsupported track format: %s", str);
        if (h == 2) {
            ct4 a = dt4Var.a();
            a.F = (dt4Var.G + this.r) % 360;
            dt4Var = new dt4(a);
            if (this.m == 1) {
                dt4 dt4Var2 = this.e;
                dt4Var2.getClass();
                boolean c = dt4Var.c(dt4Var2);
                List list = dt4Var.w;
                List list2 = dt4Var2.w;
                if (!c) {
                    if (Objects.equals(dt4Var2.t, "video/avc") && Objects.equals(dt4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bArr.length) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = aeg.a;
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
                    throw new rq7("Switching to MUXER_MODE_APPEND will fail.");
                }
                ct4 a2 = dt4Var.a();
                a2.v = list;
                dt4Var = new dt4(a2);
            }
        }
        if (this.m != 2) {
            int i5 = this.s;
            evh.p("The track count should be set before the formats are added.", i5 > 0);
            evh.p("All track formats have already been added.", this.d.size() < i5);
            evh.o(h, "There is already a track of type %s", !(this.d.indexOfKey(h) >= 0));
            pq7 pq7Var = this.l;
            if (pq7Var == null) {
                bf3 bf3Var = this.b;
                String str2 = this.a;
                Object obj = bf3Var.b;
                try {
                    cf3 cf3Var = new cf3(new vv5(new mo7(new vg4(new FileOutputStream(str2)))));
                    this.l = cf3Var;
                    pq7Var = cf3Var;
                } catch (FileNotFoundException e) {
                    throw new qq7("Error creating file output stream", e);
                }
            }
            sq7 sq7Var = new sq7(pq7Var.k(dt4Var), dt4Var);
            if (h == 1 && (i = dt4Var.R) > 0) {
                this.q = t7f.g0(i, 1000000L, dt4Var.P, RoundingMode.FLOOR);
            }
            this.d.put(h, sq7Var);
            t7f.M(h);
            LinkedHashMap linkedHashMap = mb3.a;
            synchronized (mb3.class) {
            }
            if (dt4Var.m != null) {
                while (true) {
                    hm7[] hm7VarArr = dt4Var.m.a;
                    if (i2 >= hm7VarArr.length) {
                        break;
                    }
                    this.l.g(hm7VarArr[i2]);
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
                evh.q(this.d.indexOfKey(1) >= 0);
                dt4 dt4Var3 = ((sq7) this.d.get(1)).a;
                if (!Objects.equals(dt4Var3.t, dt4Var.t)) {
                    throw new rq7("Audio format mismatch - sampleMimeType: " + dt4Var3.t + " != " + dt4Var.t);
                }
                if (dt4Var3.N != dt4Var.N) {
                    throw new rq7("Audio format mismatch - channelCount: " + dt4Var3.N + " != " + dt4Var.N);
                }
                if (dt4Var3.P == dt4Var.P) {
                    if (!dt4Var3.c(dt4Var)) {
                        throw new rq7("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new rq7("Audio format mismatch - sampleRate: " + dt4Var3.P + " != " + dt4Var.P);
            }
            return;
        }
        evh.q(this.d.indexOfKey(2) >= 0);
        dt4 dt4Var4 = ((sq7) this.d.get(2)).a;
        if (!Objects.equals(dt4Var4.t, dt4Var.t)) {
            throw new rq7("Video format mismatch - sampleMimeType: " + dt4Var4.t + " != " + dt4Var.t);
        }
        if (dt4Var4.A != dt4Var.A) {
            throw new rq7("Video format mismatch - width: " + dt4Var4.A + " != " + dt4Var.A);
        }
        if (dt4Var4.B != dt4Var.B) {
            throw new rq7("Video format mismatch - height: " + dt4Var4.B + " != " + dt4Var.B);
        }
        if (dt4Var4.G == dt4Var.G) {
            dt4 dt4Var5 = this.e;
            dt4Var5.getClass();
            if (!dt4Var.c(dt4Var5)) {
                throw new rq7("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new rq7("Video format mismatch - rotationDegrees: " + dt4Var4.G + " != " + dt4Var.G);
    }

    public final void b(int i) {
        boolean z = true;
        if (i == 0 && this.m == 1) {
            return;
        }
        this.f = false;
        pq7 pq7Var = this.l;
        if (pq7Var != null) {
            try {
                pq7Var.close();
            } catch (qq7 e) {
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
            cb4 cb4Var = ((rd3) this.c.b).o;
            if (length <= 0 && length != -1) {
                z = false;
            }
            evh.d(length, "Invalid file size = %s", z);
            cb4Var.c = length;
        }
    }

    public final boolean d(String str) {
        return ((uv5) this.b.b).a(sm7.h(str)).contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (sm7.h(r4.a.t) != r11) goto L14;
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
        evh.f(this.d.indexOfKey(i) >= 0);
        sq7 sq7Var = (sq7) this.d.get(i);
        SparseArray sparseArray = this.d;
        if (this.f) {
            if (sparseArray.size() != 1) {
                long j2 = j - ((sq7) sparseArray.get(i)).f;
                long j3 = t;
                if (j2 > j3) {
                    sq7 c = c(sparseArray);
                    c.getClass();
                }
                if (i != this.h) {
                    sq7 c2 = c(sparseArray);
                    c2.getClass();
                    this.i = c2.f;
                }
            }
            objArr = true;
            t7f.M(i);
            LinkedHashMap linkedHashMap = mb3.a;
            synchronized (mb3.class) {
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
            if (sq7Var.e == 0) {
                if (i == 2 && this.d.indexOfKey(1) >= 0 && j > 0) {
                    evh.q(this.p != -9223372036854775807L);
                    cdg.g("MuxerWrapper", "Shifting first video timestamp from " + j + " to zero.");
                    j = 0L;
                }
                sq7Var.c = j;
            }
            sq7Var.e++;
            sq7Var.d += byteBuffer.remaining();
            sq7Var.f = Math.max(sq7Var.f, j);
            eye eyeVar = (eye) ((rd3) this.c.b).h.b;
            h69 h69Var = eyeVar.t;
            if (h69Var != null) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) h69Var.d;
                scheduledFuture.getClass();
                scheduledFuture.cancel(false);
                h69Var.d = ((ScheduledExecutorService) h69Var.b).schedule(new ehf((uce) h69Var.c, (byte) 26), h69Var.a, TimeUnit.MILLISECONDS);
            } else {
                evh.q(((long) eyeVar.e) == -9223372036854775807L);
            }
            this.l.getClass();
            this.l.h(sq7Var.b, byteBuffer, new p21(j, byteBuffer.remaining(), z ? 1 : 0));
            t7f.M(i);
            mb3.b();
            this.h = i;
            return true;
        }
        objArr = false;
        t7f.M(i);
        LinkedHashMap linkedHashMap2 = mb3.a;
        synchronized (mb3.class) {
        }
    }
}
