// default package

import android.net.Uri;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.ConcurrentMap$-EL;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallEngine;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fe4 implements p63, ec4 {
    public static final ConcurrentHashMap L = new ConcurrentHashMap();
    public static final ConcurrentHashMap M = new ConcurrentHashMap();
    public boolean H = true;
    public final ArrayList I = new ArrayList(1);
    public int J;
    public v63 K;
    public dc4 a;
    public Uri b;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public long h;
    public CountDownLatch n;
    public RandomAccessFile r;
    public rsb s;
    public Object w;
    public int x;
    public File y;

    public static Uri e(int i, dsb dsbVar, Object obj) {
        String t = sc4.t(null, dsbVar);
        sc4.I(i);
        File L2 = sc4.L(dsbVar);
        if (L2 != null && L2.exists()) {
            return Uri.fromFile(L2);
        }
        try {
            StringBuilder sb = new StringBuilder("?account=");
            sb.append(i);
            sb.append("&id=");
            sb.append(dsbVar.id);
            sb.append("&hash=");
            sb.append(dsbVar.access_hash);
            sb.append("&dc=");
            sb.append(dsbVar.dc_id);
            sb.append("&size=");
            sb.append(dsbVar.size);
            sb.append("&mime=");
            sb.append(URLEncoder.encode(dsbVar.mime_type, "UTF-8"));
            sb.append("&rid=");
            sb.append(sc4.I(i).H(obj));
            sb.append("&name=");
            sb.append(URLEncoder.encode(sc4.D(dsbVar), "UTF-8"));
            sb.append("&reference=");
            byte[] bArr = dsbVar.file_reference;
            if (bArr == null) {
                bArr = new byte[0];
            }
            sb.append(Utilities.f(bArr));
            return Uri.parse("tg://" + t + sb.toString());
        } catch (UnsupportedEncodingException e) {
            xc4.g(e, true);
            return null;
        }
    }

    @Override // ec4
    public final void a() {
        CountDownLatch countDownLatch = this.n;
        this.n = null;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // p63
    public final void addTransferListener(m9f m9fVar) {
        m9fVar.getClass();
        ArrayList arrayList = this.I;
        if (arrayList.contains(m9fVar)) {
            return;
        }
        arrayList.add(m9fVar);
        this.J++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i) {
        v63 v63Var = this.K;
        String str = ojf.a;
        for (int i2 = 0; i2 < this.J; i2++) {
            m9f m9fVar = (m9f) this.I.get(i2);
            boolean z = this.H;
            aa3 aa3Var = (aa3) m9fVar;
            synchronized (aa3Var) {
                if (z) {
                    if (v63Var != null) {
                    }
                    aa3Var.i += i;
                }
            }
        }
    }

    @Override // p63
    public final void close() {
        xc4.d("FileStreamLoadOperation " + this.s.id + " close me=" + this);
        dc4 dc4Var = this.a;
        byte b = 1;
        if (dc4Var != null) {
            Utilities.d.b(new ub4(dc4Var, this, b));
        }
        RandomAccessFile randomAccessFile = this.r;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e) {
                xc4.g(e, true);
            }
            this.r = null;
        }
        this.b = null;
        L.remove(Long.valueOf(this.s.id));
        if (this.f) {
            this.f = false;
            v63 v63Var = this.K;
            String str = ojf.a;
            for (int i = 0; i < this.J; i++) {
                ((aa3) ((m9f) this.I.get(i))).g(v63Var, this.H);
            }
            this.K = null;
        }
        CountDownLatch countDownLatch = this.n;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.n = null;
        }
    }

    public final int d() {
        Integer num = (Integer) ConcurrentMap$-EL.getOrDefault(M, Long.valueOf(this.s.id), null);
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    @Override // p63
    public final Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // p63
    public final Uri getUri() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x024b  */
    @Override // p63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long open(v63 v63Var) {
        int i;
        rsb rsbVar;
        ArrayList arrayList = this.I;
        Uri uri = v63Var.a;
        long j = v63Var.e;
        this.b = uri;
        for (int i2 = 0; i2 < this.J; i2++) {
            ((m9f) arrayList.get(i2)).getClass();
        }
        int intValue = Utilities.A(this.b.getQueryParameter("account")).intValue();
        this.x = intValue;
        this.w = sc4.I(intValue).K.get(Utilities.A(this.b.getQueryParameter("rid")));
        rsb rsbVar2 = new rsb();
        this.s = rsbVar2;
        rsbVar2.access_hash = Utilities.B(this.b.getQueryParameter("hash")).longValue();
        this.s.id = Utilities.B(this.b.getQueryParameter("id")).longValue();
        this.s.size = Utilities.B(this.b.getQueryParameter("size")).longValue();
        this.s.dc_id = Utilities.A(this.b.getQueryParameter("dc")).intValue();
        this.s.mime_type = this.b.getQueryParameter("mime");
        this.s.file_reference = Utilities.w(this.b.getQueryParameter(GroupCallEngine.NAME_REFERENCE));
        jsb jsbVar = new jsb();
        jsbVar.file_name = this.b.getQueryParameter("name");
        this.s.attributes.add(jsbVar);
        boolean startsWith = this.s.mime_type.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND);
        rsb rsbVar3 = this.s;
        if (startsWith) {
            rsbVar3.attributes.add(new psb());
        } else if (rsbVar3.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
            this.s.attributes.add(new gsb());
        }
        L.put(Long.valueOf(this.s.id), this);
        this.h = j;
        this.e = v63Var.f;
        sc4 I = sc4.I(this.x);
        rsb rsbVar4 = this.s;
        Object obj = this.w;
        long j2 = this.h;
        int d = d();
        int i3 = rsbVar4 == null ? 1 : 0;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        dc4[] dc4VarArr = new dc4[1];
        sc4.N.b(new fc4(I, dc4VarArr, rsbVar4, null, obj, d, this, j2, false, i3, countDownLatch));
        sc4.a(countDownLatch, true);
        this.a = dc4VarArr[0];
        this.d = 0L;
        long j3 = this.s.size - j;
        this.c = j3;
        long j4 = this.e;
        if (j4 != -1) {
            this.c = Math.min(j3, j4);
        }
        this.f = true;
        this.K = v63Var;
        for (int i4 = 0; i4 < this.J; i4++) {
            ((aa3) ((m9f) arrayList.get(i4))).h(v63Var, this.H);
        }
        dc4 dc4Var = this.a;
        if (dc4Var != null) {
            File g = dc4Var.g();
            this.y = g;
            if (g != null) {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.y, "r");
                    this.r = randomAccessFile;
                    randomAccessFile.seek(this.h);
                } catch (Throwable unused) {
                }
                if (this.a.X == 3) {
                    i = 0;
                    try {
                        this.H = false;
                        long length = this.y.length() - this.h;
                        this.c = length;
                        long j5 = this.e;
                        if (j5 != -1) {
                            this.c = Math.min(length, j5 - this.d);
                        }
                    } catch (Throwable unused2) {
                    }
                    xc4.d("FileStreamLoadOperation " + this.s.id + " open operation=" + this.a + " currentFile=" + this.y + " file=" + this.r + " bytesRemaining=" + this.c + " me=" + this);
                    StringBuilder sb = new StringBuilder("FileStreamLoadOperation ");
                    sb.append(this.s.id);
                    sb.append(" ");
                    sb.append(n57.r2(this.s));
                    sb.append("x");
                    sb.append(n57.r2(this.s));
                    sb.append(" mime_type=");
                    sb.append(this.s.mime_type);
                    sb.append(" codec=");
                    rsbVar = this.s;
                    String str = null;
                    if (rsbVar != null) {
                        int size = rsbVar.attributes.size();
                        int i5 = i;
                        while (true) {
                            if (i5 >= size) {
                                break;
                            }
                            esb esbVar = rsbVar.attributes.get(i5);
                            if (esbVar instanceof psb) {
                                str = ((psb) esbVar).video_codec;
                                break;
                            }
                            i5++;
                        }
                    }
                    sb.append(str);
                    sb.append(" size=");
                    sb.append(this.s.size);
                    xc4.d(sb.toString());
                    return this.c;
                }
            }
        }
        i = 0;
        xc4.d("FileStreamLoadOperation " + this.s.id + " open operation=" + this.a + " currentFile=" + this.y + " file=" + this.r + " bytesRemaining=" + this.c + " me=" + this);
        StringBuilder sb2 = new StringBuilder("FileStreamLoadOperation ");
        sb2.append(this.s.id);
        sb2.append(" ");
        sb2.append(n57.r2(this.s));
        sb2.append("x");
        sb2.append(n57.r2(this.s));
        sb2.append(" mime_type=");
        sb2.append(this.s.mime_type);
        sb2.append(" codec=");
        rsbVar = this.s;
        String str2 = null;
        if (rsbVar != null) {
        }
        sb2.append(str2);
        sb2.append(" size=");
        sb2.append(this.s.size);
        xc4.d(sb2.toString());
        return this.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0022, code lost:
    
        if (r26.f == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // h63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        RandomAccessFile randomAccessFile;
        int i5 = i2;
        int i6 = 0;
        if (i5 == 0) {
            return 0;
        }
        long j = this.c;
        if (j == 0) {
            return -1;
        }
        if (j < i5) {
            i5 = (int) j;
        }
        int i7 = i5;
        int i8 = 0;
        while (true) {
            byte b = 1;
            if (i8 == 0) {
                try {
                } catch (InterruptedException e) {
                    xc4.g(e, true);
                    return -3;
                } catch (Exception e2) {
                    throw new IOException(e2);
                }
            }
            randomAccessFile = this.r;
            if (randomAccessFile != null) {
                break;
            }
            dc4 dc4Var = this.a;
            dc4Var.getClass();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            long[] jArr = new long[2];
            Utilities.d.b(new qw4(dc4Var, jArr, this.h, i7, countDownLatch));
            try {
                countDownLatch.await();
            } catch (Exception unused) {
            }
            int i9 = (int) jArr[i6];
            if (i9 == 0) {
                this.n = new CountDownLatch(1);
                sc4 I = sc4.I(this.x);
                rsb rsbVar = this.s;
                Object obj = this.w;
                long j2 = this.h;
                int d = d();
                int i10 = rsbVar == null ? 1 : i6;
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                dc4[] dc4VarArr = new dc4[1];
                i3 = i9;
                i4 = i6;
                sc4.N.b(new fc4(I, dc4VarArr, rsbVar, null, obj, d, this, j2, false, i10, countDownLatch2));
                sc4.a(countDownLatch2, true);
                dc4 dc4Var2 = dc4VarArr[i4 == true ? 1 : 0];
                dc4 dc4Var3 = this.a;
                if (dc4Var3 != dc4Var2) {
                    dc4Var3.getClass();
                    Utilities.d.b(new ub4(dc4Var3, this, b));
                    this.a = dc4Var2;
                }
                CountDownLatch countDownLatch3 = this.n;
                if (countDownLatch3 != null) {
                    countDownLatch3.await();
                    this.n = null;
                }
            } else {
                i3 = i9;
                i4 = i6;
            }
            dc4 dc4Var4 = this.a;
            File file = (dc4Var4.X == 3 && !dc4Var4.z && dc4Var4.L0) ? dc4Var4.I0 : dc4Var4.G0;
            if (this.r == null || !Objects.equals(this.y, file)) {
                if (i21.a) {
                    xc4.b("check stream file " + file);
                }
                RandomAccessFile randomAccessFile2 = this.r;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (Exception unused2) {
                    }
                }
                this.y = file;
                if (file != null) {
                    try {
                        RandomAccessFile randomAccessFile3 = new RandomAccessFile(this.y, "r");
                        this.r = randomAccessFile3;
                        randomAccessFile3.seek(this.h);
                        if ((this.a.X == 3 ? true : i4) != false) {
                            this.H = i4;
                            long length = this.y.length() - this.h;
                            this.c = length;
                            long j3 = this.e;
                            if (j3 != -1) {
                                this.c = Math.min(length, j3 - this.d);
                            }
                        }
                    } catch (Throwable unused3) {
                        if ((this.a.X == 3) && !this.y.exists()) {
                            sc4.I(this.x).e(null, null, null, null, null, this.a.r);
                            sc4 I2 = sc4.I(this.x);
                            rsb rsbVar2 = this.s;
                            Object obj2 = this.w;
                            long j4 = this.h;
                            int d2 = d();
                            int i11 = rsbVar2 == null ? 1 : 0;
                            CountDownLatch countDownLatch4 = new CountDownLatch(1);
                            dc4[] dc4VarArr2 = new dc4[1];
                            sc4.N.b(new fc4(I2, dc4VarArr2, rsbVar2, null, obj2, d2, this, j4, false, i11, countDownLatch4));
                            sc4.a(countDownLatch4, true);
                            dc4 dc4Var5 = dc4VarArr2[0];
                            dc4 dc4Var6 = this.a;
                            if (dc4Var6 != dc4Var5) {
                                dc4Var6.getClass();
                                Utilities.d.b(new ub4(dc4Var6, this, b));
                                this.a = dc4Var5;
                            }
                        }
                    }
                }
            }
            i8 = i3;
            i6 = 0;
        }
        if (!this.f) {
            return 0;
        }
        int read = randomAccessFile.read(bArr, i, i8);
        if (read > 0) {
            long j5 = read;
            this.h += j5;
            this.c -= j5;
            this.d += j5;
            c(read);
        }
        return read;
    }
}
