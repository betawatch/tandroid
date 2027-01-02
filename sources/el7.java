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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class el7 {
    public static final long t = ojf.X(500);
    public final String a;
    public final ya3 b;
    public final ya3 c;
    public final SparseArray d;
    public final wo4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public al7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    /* JADX WARN: Multi-variable type inference failed */
    public el7(String str, ya3 ya3Var, ya3 ya3Var2, int i, wo4 wo4Var) {
        this.a = str;
        this.b = ya3Var;
        this.c = ya3Var2;
        boolean z = false;
        d7i.f(i == 0 || i == 1);
        this.m = i;
        if ((i == 0 && wo4Var == null) || (i == 1 && wo4Var != null)) {
            z = true;
        }
        d7i.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z);
        this.e = wo4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static dl7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        dl7 dl7Var = (dl7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            dl7 dl7Var2 = (dl7) sparseArray.valueAt(i);
            if (dl7Var2.f < dl7Var.f) {
                dl7Var = dl7Var2;
            }
        }
        return dl7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(wo4 wo4Var) {
        int i;
        String str = wo4Var.t;
        int h = ch7.h(str);
        int i2 = 0;
        d7i.h(h == 1 || h == 2, "Unsupported track format: %s", str);
        if (h == 2) {
            vo4 a = wo4Var.a();
            a.F = (wo4Var.G + this.r) % 360;
            wo4Var = new wo4(a);
            if (this.m == 1) {
                wo4 wo4Var2 = this.e;
                wo4Var2.getClass();
                boolean c = wo4Var.c(wo4Var2);
                List list = wo4Var.w;
                List list2 = wo4Var2.w;
                if (!c) {
                    if (Objects.equals(wo4Var2.t, "video/avc") && Objects.equals(wo4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bArr.length) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = dpg.a;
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
                    throw new cl7("Switching to MUXER_MODE_APPEND will fail.");
                }
                vo4 a2 = wo4Var.a();
                a2.v = list;
                wo4Var = new wo4(a2);
            }
        }
        if (this.m != 2) {
            int i5 = this.s;
            d7i.p("The track count should be set before the formats are added.", i5 > 0);
            d7i.p("All track formats have already been added.", this.d.size() < i5);
            d7i.o(h, "There is already a track of type %s", !(this.d.indexOfKey(h) >= 0));
            al7 al7Var = this.l;
            if (al7Var == null) {
                ya3 ya3Var = this.b;
                String str2 = this.a;
                Object obj = ya3Var.b;
                try {
                    hc3 hc3Var = new hc3(new pq5(new wi7(new zc4(new FileOutputStream(str2)))));
                    this.l = hc3Var;
                    al7Var = hc3Var;
                } catch (FileNotFoundException e) {
                    throw new bl7("Error creating file output stream", e);
                }
            }
            dl7 dl7Var = new dl7(al7Var.k(wo4Var), wo4Var);
            if (h == 1 && (i = wo4Var.R) > 0) {
                this.q = ojf.g0(i, 1000000L, wo4Var.P, RoundingMode.FLOOR);
            }
            this.d.put(h, dl7Var);
            ojf.M(h);
            LinkedHashMap linkedHashMap = t83.a;
            synchronized (t83.class) {
            }
            if (wo4Var.m != null) {
                while (true) {
                    rg7[] rg7VarArr = wo4Var.m.a;
                    if (i2 >= rg7VarArr.length) {
                        break;
                    }
                    this.l.g(rg7VarArr[i2]);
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
                d7i.q(this.d.indexOfKey(1) >= 0);
                wo4 wo4Var3 = ((dl7) this.d.get(1)).a;
                if (!Objects.equals(wo4Var3.t, wo4Var.t)) {
                    throw new cl7("Audio format mismatch - sampleMimeType: " + wo4Var3.t + " != " + wo4Var.t);
                }
                if (wo4Var3.N != wo4Var.N) {
                    throw new cl7("Audio format mismatch - channelCount: " + wo4Var3.N + " != " + wo4Var.N);
                }
                if (wo4Var3.P == wo4Var.P) {
                    if (!wo4Var3.c(wo4Var)) {
                        throw new cl7("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new cl7("Audio format mismatch - sampleRate: " + wo4Var3.P + " != " + wo4Var.P);
            }
            return;
        }
        d7i.q(this.d.indexOfKey(2) >= 0);
        wo4 wo4Var4 = ((dl7) this.d.get(2)).a;
        if (!Objects.equals(wo4Var4.t, wo4Var.t)) {
            throw new cl7("Video format mismatch - sampleMimeType: " + wo4Var4.t + " != " + wo4Var.t);
        }
        if (wo4Var4.A != wo4Var.A) {
            throw new cl7("Video format mismatch - width: " + wo4Var4.A + " != " + wo4Var.A);
        }
        if (wo4Var4.B != wo4Var.B) {
            throw new cl7("Video format mismatch - height: " + wo4Var4.B + " != " + wo4Var.B);
        }
        if (wo4Var4.G == wo4Var.G) {
            wo4 wo4Var5 = this.e;
            wo4Var5.getClass();
            if (!wo4Var.c(wo4Var5)) {
                throw new cl7("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new cl7("Video format mismatch - rotationDegrees: " + wo4Var4.G + " != " + wo4Var.G);
    }

    public final void b(int i) {
        boolean z = true;
        if (i == 0 && this.m == 1) {
            return;
        }
        this.f = false;
        al7 al7Var = this.l;
        if (al7Var != null) {
            try {
                al7Var.close();
            } catch (bl7 e) {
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
            k74 k74Var = ((za3) this.c.b).o;
            if (length <= 0 && length != -1) {
                z = false;
            }
            d7i.d(length, "Invalid file size = %s", z);
            k74Var.c = length;
        }
    }

    public final boolean d(String str) {
        return ((oq5) this.b.b).a(ch7.h(str)).contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (ch7.h(r4.a.t) != r11) goto L14;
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
        d7i.f(this.d.indexOfKey(i) >= 0);
        dl7 dl7Var = (dl7) this.d.get(i);
        SparseArray sparseArray = this.d;
        if (this.f) {
            if (sparseArray.size() != 1) {
                long j2 = j - ((dl7) sparseArray.get(i)).f;
                long j3 = t;
                if (j2 > j3) {
                    dl7 c = c(sparseArray);
                    c.getClass();
                }
                if (i != this.h) {
                    dl7 c2 = c(sparseArray);
                    c2.getClass();
                    this.i = c2.f;
                }
            }
            objArr = true;
            ojf.M(i);
            LinkedHashMap linkedHashMap = t83.a;
            synchronized (t83.class) {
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
            if (dl7Var.e == 0) {
                if (i == 2 && this.d.indexOfKey(1) >= 0 && j > 0) {
                    d7i.q(this.p != -9223372036854775807L);
                    dog.g("MuxerWrapper", "Shifting first video timestamp from " + j + " to zero.");
                    j = 0L;
                }
                dl7Var.c = j;
            }
            dl7Var.e++;
            dl7Var.d += byteBuffer.remaining();
            dl7Var.f = Math.max(dl7Var.f, j);
            s9f s9fVar = (s9f) ((za3) this.c.b).h.b;
            iz8 iz8Var = s9fVar.t;
            if (iz8Var != null) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) iz8Var.d;
                scheduledFuture.getClass();
                scheduledFuture.cancel(false);
                iz8Var.d = ((ScheduledExecutorService) iz8Var.b).schedule(new e5g((d4b) iz8Var.c, (byte) 0), iz8Var.a, TimeUnit.MILLISECONDS);
            } else {
                d7i.q(((long) s9fVar.e) == -9223372036854775807L);
            }
            this.l.getClass();
            this.l.h(dl7Var.b, byteBuffer, new z11(j, byteBuffer.remaining(), z ? 1 : 0));
            ojf.M(i);
            t83.b();
            this.h = i;
            return true;
        }
        objArr = false;
        ojf.M(i);
        LinkedHashMap linkedHashMap2 = t83.a;
        synchronized (t83.class) {
        }
    }
}
