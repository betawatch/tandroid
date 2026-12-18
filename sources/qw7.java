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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qw7 {
    public static final long t = ovc.X(500);
    public final String a;
    public final ah3 b;
    public final y2a c;
    public final SparseArray d;
    public final ew4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public mw7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    /* JADX WARN: Multi-variable type inference failed */
    public qw7(String str, ah3 ah3Var, y2a y2aVar, int i, ew4 ew4Var) {
        this.a = str;
        this.b = ah3Var;
        this.c = y2aVar;
        boolean z = false;
        nif.f(i == 0 || i == 1);
        this.m = i;
        if ((i == 0 && ew4Var == null) || (i == 1 && ew4Var != null)) {
            z = true;
        }
        nif.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z);
        this.e = ew4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static pw7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        pw7 pw7Var = (pw7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            pw7 pw7Var2 = (pw7) sparseArray.valueAt(i);
            if (pw7Var2.f < pw7Var.f) {
                pw7Var = pw7Var2;
            }
        }
        return pw7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ew4 ew4Var) {
        int i;
        String str = ew4Var.t;
        int h = ns7.h(str);
        int i2 = 0;
        nif.h(h == 1 || h == 2, "Unsupported track format: %s", str);
        if (h == 2) {
            dw4 a = ew4Var.a();
            a.F = (ew4Var.G + this.r) % 360;
            ew4Var = new ew4(a);
            if (this.m == 1) {
                ew4 ew4Var2 = this.e;
                ew4Var2.getClass();
                boolean c = ew4Var.c(ew4Var2);
                List list = ew4Var.w;
                List list2 = ew4Var2.w;
                if (!c) {
                    if (Objects.equals(ew4Var2.t, "video/avc") && Objects.equals(ew4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bArr.length) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = h1e.c;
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
                    throw new ow7("Switching to MUXER_MODE_APPEND will fail.");
                }
                dw4 a2 = ew4Var.a();
                a2.v = list;
                ew4Var = new ew4(a2);
            }
        }
        if (this.m != 2) {
            int i5 = this.s;
            nif.p("The track count should be set before the formats are added.", i5 > 0);
            nif.p("All track formats have already been added.", this.d.size() < i5);
            nif.o(h, "There is already a track of type %s", !(this.d.indexOfKey(h) >= 0));
            mw7 mw7Var = this.l;
            if (mw7Var == null) {
                ah3 ah3Var = this.b;
                String str2 = this.a;
                Object obj = ah3Var.a;
                try {
                    bh3 bh3Var = new bh3(new m06(new hu7(new rj4(new FileOutputStream(str2)))));
                    this.l = bh3Var;
                    mw7Var = bh3Var;
                } catch (FileNotFoundException e) {
                    throw new nw7("Error creating file output stream", e);
                }
            }
            pw7 pw7Var = new pw7(mw7Var.j(ew4Var), ew4Var);
            if (h == 1 && (i = ew4Var.R) > 0) {
                this.q = ovc.g0(i, 1000000L, ew4Var.P, RoundingMode.FLOOR);
            }
            this.d.put(h, pw7Var);
            ovc.M(h);
            LinkedHashMap linkedHashMap = nd3.a;
            synchronized (nd3.class) {
            }
            if (ew4Var.m != null) {
                while (true) {
                    cs7[] cs7VarArr = ew4Var.m.a;
                    if (i2 >= cs7VarArr.length) {
                        break;
                    }
                    this.l.f(cs7VarArr[i2]);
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
                nif.q(this.d.indexOfKey(1) >= 0);
                ew4 ew4Var3 = ((pw7) this.d.get(1)).a;
                if (!Objects.equals(ew4Var3.t, ew4Var.t)) {
                    throw new ow7("Audio format mismatch - sampleMimeType: " + ew4Var3.t + " != " + ew4Var.t);
                }
                if (ew4Var3.N != ew4Var.N) {
                    throw new ow7("Audio format mismatch - channelCount: " + ew4Var3.N + " != " + ew4Var.N);
                }
                if (ew4Var3.P == ew4Var.P) {
                    if (!ew4Var3.c(ew4Var)) {
                        throw new ow7("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new ow7("Audio format mismatch - sampleRate: " + ew4Var3.P + " != " + ew4Var.P);
            }
            return;
        }
        nif.q(this.d.indexOfKey(2) >= 0);
        ew4 ew4Var4 = ((pw7) this.d.get(2)).a;
        if (!Objects.equals(ew4Var4.t, ew4Var.t)) {
            throw new ow7("Video format mismatch - sampleMimeType: " + ew4Var4.t + " != " + ew4Var.t);
        }
        if (ew4Var4.A != ew4Var.A) {
            throw new ow7("Video format mismatch - width: " + ew4Var4.A + " != " + ew4Var.A);
        }
        if (ew4Var4.B != ew4Var.B) {
            throw new ow7("Video format mismatch - height: " + ew4Var4.B + " != " + ew4Var.B);
        }
        if (ew4Var4.G == ew4Var.G) {
            ew4 ew4Var5 = this.e;
            ew4Var5.getClass();
            if (!ew4Var.c(ew4Var5)) {
                throw new ow7("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new ow7("Video format mismatch - rotationDegrees: " + ew4Var4.G + " != " + ew4Var.G);
    }

    public final void b(int i) {
        boolean z = true;
        if (i == 0 && this.m == 1) {
            return;
        }
        this.f = false;
        mw7 mw7Var = this.l;
        if (mw7Var != null) {
            try {
                mw7Var.close();
            } catch (nw7 e) {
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
            ud4 ud4Var = ((sf3) this.c.b).o;
            if (length <= 0 && length != -1) {
                z = false;
            }
            nif.d(length, "Invalid file size = %s", z);
            ud4Var.c = length;
        }
    }

    public final boolean d(String str) {
        return ((l06) this.b.a).a(ns7.h(str)).contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (ns7.h(r4.a.t) != r11) goto L14;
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
        nif.f(this.d.indexOfKey(i) >= 0);
        pw7 pw7Var = (pw7) this.d.get(i);
        SparseArray sparseArray = this.d;
        if (this.f) {
            if (sparseArray.size() != 1) {
                long j2 = j - ((pw7) sparseArray.get(i)).f;
                long j3 = t;
                if (j2 > j3) {
                    pw7 c = c(sparseArray);
                    c.getClass();
                }
                if (i != this.h) {
                    pw7 c2 = c(sparseArray);
                    c2.getClass();
                    this.i = c2.f;
                }
            }
            objArr = true;
            ovc.M(i);
            LinkedHashMap linkedHashMap = nd3.a;
            synchronized (nd3.class) {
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
            if (pw7Var.e == 0) {
                if (i == 2 && this.d.indexOfKey(1) >= 0 && j > 0) {
                    nif.q(this.p != -9223372036854775807L);
                    v0e.g("MuxerWrapper", "Shifting first video timestamp from " + j + " to zero.");
                    j = 0L;
                }
                pw7Var.c = j;
            }
            pw7Var.e++;
            pw7Var.d += byteBuffer.remaining();
            pw7Var.f = Math.max(pw7Var.f, j);
            ulc ulcVar = (ulc) ((sf3) this.c.b).h.b;
            sd9 sd9Var = ulcVar.t;
            if (sd9Var != null) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) sd9Var.d;
                scheduledFuture.getClass();
                scheduledFuture.cancel(false);
                sd9Var.d = ((ScheduledExecutorService) sd9Var.b).schedule(new m6d((t6c) sd9Var.c, (byte) 19), sd9Var.a, TimeUnit.MILLISECONDS);
            } else {
                nif.q(((long) ulcVar.e) == -9223372036854775807L);
            }
            this.l.getClass();
            this.l.g(pw7Var.b, byteBuffer, new x21(j, byteBuffer.remaining(), z ? 1 : 0));
            ovc.M(i);
            nd3.b();
            this.h = i;
            return true;
        }
        objArr = false;
        ovc.M(i);
        LinkedHashMap linkedHashMap2 = nd3.a;
        synchronized (nd3.class) {
        }
    }
}
