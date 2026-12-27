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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jx7 {
    public static final long t = ufe.X(500);
    public final String a;
    public final jb5 b;
    public final jb5 c;
    public final SparseArray d;
    public final bx4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public fx7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    /* JADX WARN: Multi-variable type inference failed */
    public jx7(String str, jb5 jb5Var, jb5 jb5Var2, int i, bx4 bx4Var) {
        this.a = str;
        this.b = jb5Var;
        this.c = jb5Var2;
        boolean z = false;
        v2h.f(i == 0 || i == 1);
        this.m = i;
        if ((i == 0 && bx4Var == null) || (i == 1 && bx4Var != null)) {
            z = true;
        }
        v2h.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z);
        this.e = bx4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static ix7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        ix7 ix7Var = (ix7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            ix7 ix7Var2 = (ix7) sparseArray.valueAt(i);
            if (ix7Var2.f < ix7Var.f) {
                ix7Var = ix7Var2;
            }
        }
        return ix7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(bx4 bx4Var) {
        int i;
        String str = bx4Var.t;
        int h = ht7.h(str);
        int i2 = 0;
        v2h.h(h == 1 || h == 2, "Unsupported track format: %s", str);
        if (h == 2) {
            ax4 a = bx4Var.a();
            a.F = (bx4Var.G + this.r) % 360;
            bx4Var = new bx4(a);
            if (this.m == 1) {
                bx4 bx4Var2 = this.e;
                bx4Var2.getClass();
                boolean c = bx4Var.c(bx4Var2);
                List list = bx4Var.w;
                List list2 = bx4Var2.w;
                if (!c) {
                    if (Objects.equals(bx4Var2.t, "video/avc") && Objects.equals(bx4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bArr.length) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = dmf.a;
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
                    throw new hx7("Switching to MUXER_MODE_APPEND will fail.");
                }
                ax4 a2 = bx4Var.a();
                a2.v = list;
                bx4Var = new bx4(a2);
            }
        }
        if (this.m != 2) {
            int i5 = this.s;
            v2h.p("The track count should be set before the formats are added.", i5 > 0);
            v2h.p("All track formats have already been added.", this.d.size() < i5);
            v2h.o(h, "There is already a track of type %s", !(this.d.indexOfKey(h) >= 0));
            fx7 fx7Var = this.l;
            if (fx7Var == null) {
                jb5 jb5Var = this.b;
                String str2 = this.a;
                Object obj = jb5Var.a;
                try {
                    vh3 vh3Var = new vh3(new j16(new bv7(new nk4(new FileOutputStream(str2)))));
                    this.l = vh3Var;
                    fx7Var = vh3Var;
                } catch (FileNotFoundException e) {
                    throw new gx7("Error creating file output stream", e);
                }
            }
            ix7 ix7Var = new ix7(fx7Var.k(bx4Var), bx4Var);
            if (h == 1 && (i = bx4Var.R) > 0) {
                this.q = ufe.g0(i, 1000000L, bx4Var.P, RoundingMode.FLOOR);
            }
            this.d.put(h, ix7Var);
            ufe.M(h);
            LinkedHashMap linkedHashMap = ie3.a;
            synchronized (ie3.class) {
            }
            if (bx4Var.m != null) {
                while (true) {
                    ws7[] ws7VarArr = bx4Var.m.a;
                    if (i2 >= ws7VarArr.length) {
                        break;
                    }
                    this.l.g(ws7VarArr[i2]);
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
                v2h.q(this.d.indexOfKey(1) >= 0);
                bx4 bx4Var3 = ((ix7) this.d.get(1)).a;
                if (!Objects.equals(bx4Var3.t, bx4Var.t)) {
                    throw new hx7("Audio format mismatch - sampleMimeType: " + bx4Var3.t + " != " + bx4Var.t);
                }
                if (bx4Var3.N != bx4Var.N) {
                    throw new hx7("Audio format mismatch - channelCount: " + bx4Var3.N + " != " + bx4Var.N);
                }
                if (bx4Var3.P == bx4Var.P) {
                    if (!bx4Var3.c(bx4Var)) {
                        throw new hx7("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new hx7("Audio format mismatch - sampleRate: " + bx4Var3.P + " != " + bx4Var.P);
            }
            return;
        }
        v2h.q(this.d.indexOfKey(2) >= 0);
        bx4 bx4Var4 = ((ix7) this.d.get(2)).a;
        if (!Objects.equals(bx4Var4.t, bx4Var.t)) {
            throw new hx7("Video format mismatch - sampleMimeType: " + bx4Var4.t + " != " + bx4Var.t);
        }
        if (bx4Var4.A != bx4Var.A) {
            throw new hx7("Video format mismatch - width: " + bx4Var4.A + " != " + bx4Var.A);
        }
        if (bx4Var4.B != bx4Var.B) {
            throw new hx7("Video format mismatch - height: " + bx4Var4.B + " != " + bx4Var.B);
        }
        if (bx4Var4.G == bx4Var.G) {
            bx4 bx4Var5 = this.e;
            bx4Var5.getClass();
            if (!bx4Var.c(bx4Var5)) {
                throw new hx7("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new hx7("Video format mismatch - rotationDegrees: " + bx4Var4.G + " != " + bx4Var.G);
    }

    public final void b(int i) {
        boolean z = true;
        if (i == 0 && this.m == 1) {
            return;
        }
        this.f = false;
        fx7 fx7Var = this.l;
        if (fx7Var != null) {
            try {
                fx7Var.close();
            } catch (gx7 e) {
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
            qe4 qe4Var = ((ng3) this.c.a).o;
            if (length <= 0 && length != -1) {
                z = false;
            }
            v2h.d(length, "Invalid file size = %s", z);
            qe4Var.c = length;
        }
    }

    public final boolean d(String str) {
        return ((i16) this.b.a).a(ht7.h(str)).contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (ht7.h(r4.a.t) != r11) goto L14;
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
        v2h.f(this.d.indexOfKey(i) >= 0);
        ix7 ix7Var = (ix7) this.d.get(i);
        SparseArray sparseArray = this.d;
        if (this.f) {
            if (sparseArray.size() != 1) {
                long j2 = j - ((ix7) sparseArray.get(i)).f;
                long j3 = t;
                if (j2 > j3) {
                    ix7 c = c(sparseArray);
                    c.getClass();
                }
                if (i != this.h) {
                    ix7 c2 = c(sparseArray);
                    c2.getClass();
                    this.i = c2.f;
                }
            }
            objArr = true;
            ufe.M(i);
            LinkedHashMap linkedHashMap = ie3.a;
            synchronized (ie3.class) {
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
            if (ix7Var.e == 0) {
                if (i == 2 && this.d.indexOfKey(1) >= 0 && j > 0) {
                    v2h.q(this.p != -9223372036854775807L);
                    flf.g("MuxerWrapper", "Shifting first video timestamp from " + j + " to zero.");
                    j = 0L;
                }
                ix7Var.c = j;
            }
            ix7Var.e++;
            ix7Var.d += byteBuffer.remaining();
            ix7Var.f = Math.max(ix7Var.f, j);
            q5e q5eVar = (q5e) ((ng3) this.c.a).h.b;
            he9 he9Var = q5eVar.t;
            if (he9Var != null) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) he9Var.d;
                scheduledFuture.getClass();
                scheduledFuture.cancel(false);
                he9Var.d = ((ScheduledExecutorService) he9Var.b).schedule(new xpe((tjd) he9Var.c, (byte) 23), he9Var.a, TimeUnit.MILLISECONDS);
            } else {
                v2h.q(((long) q5eVar.e) == -9223372036854775807L);
            }
            this.l.getClass();
            this.l.h(ix7Var.b, byteBuffer, new q31(j, byteBuffer.remaining(), z ? 1 : 0));
            ufe.M(i);
            ie3.b();
            this.h = i;
            return true;
        }
        objArr = false;
        ufe.M(i);
        LinkedHashMap linkedHashMap2 = ie3.a;
        synchronized (ie3.class) {
        }
    }
}
