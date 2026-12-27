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
import org.telegram.tgnet.TLRPC;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ul4 implements ec3, sj4 {
    public static final ConcurrentHashMap L = new ConcurrentHashMap();
    public static final ConcurrentHashMap M = new ConcurrentHashMap();
    public boolean H = true;
    public final ArrayList I = new ArrayList(1);
    public int J;
    public kc3 K;
    public rj4 a;
    public Uri b;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public long h;
    public CountDownLatch n;
    public RandomAccessFile r;
    public TLRPC.TL_document s;
    public Object w;
    public int x;
    public File y;

    public static Uri g(int i, Object obj, TLRPC.Document document) {
        String t = hk4.t(null, document);
        hk4.I(i);
        File L2 = hk4.L(document);
        if (L2 != null && L2.exists()) {
            return Uri.fromFile(L2);
        }
        try {
            StringBuilder sb = new StringBuilder("?account=");
            sb.append(i);
            sb.append("&id=");
            sb.append(document.id);
            sb.append("&hash=");
            sb.append(document.access_hash);
            sb.append("&dc=");
            sb.append(document.dc_id);
            sb.append("&size=");
            sb.append(document.size);
            sb.append("&mime=");
            sb.append(URLEncoder.encode(document.mime_type, "UTF-8"));
            sb.append("&rid=");
            sb.append(hk4.I(i).H(obj));
            sb.append("&name=");
            sb.append(URLEncoder.encode(hk4.D(document), "UTF-8"));
            sb.append("&reference=");
            byte[] bArr = document.file_reference;
            if (bArr == null) {
                bArr = new byte[0];
            }
            sb.append(Utilities.f(bArr));
            return Uri.parse("tg://" + t + sb.toString());
        } catch (UnsupportedEncodingException e) {
            mk4.g(e, true);
            return null;
        }
    }

    @Override // sj4
    public final void a() {
        CountDownLatch countDownLatch = this.n;
        this.n = null;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // ec3
    public final void addTransferListener(w6e w6eVar) {
        w6eVar.getClass();
        ArrayList arrayList = this.I;
        if (arrayList.contains(w6eVar)) {
            return;
        }
        arrayList.add(w6eVar);
        this.J++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i) {
        kc3 kc3Var = this.K;
        String str = ghe.a;
        for (int i2 = 0; i2 < this.J; i2++) {
            w6e w6eVar = (w6e) this.I.get(i2);
            boolean z = this.H;
            qf3 qf3Var = (qf3) w6eVar;
            synchronized (qf3Var) {
                if (z) {
                    if (kc3Var != null) {
                    }
                    qf3Var.i += i;
                }
            }
        }
    }

    @Override // ec3
    public final void close() {
        mk4.d("FileStreamLoadOperation " + this.s.id + " close me=" + this);
        rj4 rj4Var = this.a;
        byte b = 1;
        if (rj4Var != null) {
            Utilities.d.b(new ij4(rj4Var, this, b));
        }
        RandomAccessFile randomAccessFile = this.r;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e) {
                mk4.g(e, true);
            }
            this.r = null;
        }
        this.b = null;
        L.remove(Long.valueOf(this.s.id));
        if (this.f) {
            this.f = false;
            kc3 kc3Var = this.K;
            String str = ghe.a;
            for (int i = 0; i < this.J; i++) {
                ((qf3) ((w6e) this.I.get(i))).g(kc3Var, this.H);
            }
            this.K = null;
        }
        CountDownLatch countDownLatch = this.n;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.n = null;
        }
    }

    public final int f() {
        Integer num = (Integer) ConcurrentMap$-EL.getOrDefault(M, Long.valueOf(this.s.id), null);
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    @Override // ec3
    public final Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // ec3
    public final Uri getUri() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x024b  */
    @Override // ec3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long open(kc3 kc3Var) {
        int i;
        TLRPC.TL_document tL_document;
        ArrayList arrayList = this.I;
        Uri uri = kc3Var.a;
        long j = kc3Var.e;
        this.b = uri;
        for (int i2 = 0; i2 < this.J; i2++) {
            ((w6e) arrayList.get(i2)).getClass();
        }
        int intValue = Utilities.z(this.b.getQueryParameter("account")).intValue();
        this.x = intValue;
        this.w = hk4.I(intValue).K.get(Utilities.z(this.b.getQueryParameter("rid")));
        TLRPC.TL_document tL_document2 = new TLRPC.TL_document();
        this.s = tL_document2;
        tL_document2.access_hash = Utilities.A(this.b.getQueryParameter("hash")).longValue();
        this.s.id = Utilities.A(this.b.getQueryParameter("id")).longValue();
        this.s.size = Utilities.A(this.b.getQueryParameter("size")).longValue();
        this.s.dc_id = Utilities.z(this.b.getQueryParameter("dc")).intValue();
        this.s.mime_type = this.b.getQueryParameter("mime");
        this.s.file_reference = Utilities.v(this.b.getQueryParameter(GroupCallEngine.NAME_REFERENCE));
        TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
        tL_documentAttributeFilename.file_name = this.b.getQueryParameter("name");
        this.s.attributes.add(tL_documentAttributeFilename);
        boolean startsWith = this.s.mime_type.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND);
        TLRPC.TL_document tL_document3 = this.s;
        if (startsWith) {
            tL_document3.attributes.add(new TLRPC.TL_documentAttributeVideo());
        } else if (tL_document3.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
            this.s.attributes.add(new TLRPC.TL_documentAttributeAudio());
        }
        L.put(Long.valueOf(this.s.id), this);
        this.h = j;
        this.e = kc3Var.f;
        hk4 I = hk4.I(this.x);
        TLRPC.TL_document tL_document4 = this.s;
        Object obj = this.w;
        long j2 = this.h;
        int f = f();
        int i3 = tL_document4 == null ? 1 : 0;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        rj4[] rj4VarArr = new rj4[1];
        hk4.N.b(new tj4(I, rj4VarArr, tL_document4, null, obj, f, this, j2, false, i3, countDownLatch));
        hk4.a(countDownLatch, true);
        this.a = rj4VarArr[0];
        this.d = 0L;
        long j3 = this.s.size - j;
        this.c = j3;
        long j4 = this.e;
        if (j4 != -1) {
            this.c = Math.min(j3, j4);
        }
        this.f = true;
        this.K = kc3Var;
        for (int i4 = 0; i4 < this.J; i4++) {
            ((qf3) ((w6e) arrayList.get(i4))).h(kc3Var, this.H);
        }
        rj4 rj4Var = this.a;
        if (rj4Var != null) {
            File e = rj4Var.e();
            this.y = e;
            if (e != null) {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.y, "r");
                    this.r = randomAccessFile;
                    randomAccessFile.seek(this.h);
                } catch (Throwable unused) {
                }
                if (this.a.Z == 3) {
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
                    mk4.d("FileStreamLoadOperation " + this.s.id + " open operation=" + this.a + " currentFile=" + this.y + " file=" + this.r + " bytesRemaining=" + this.c + " me=" + this);
                    StringBuilder sb = new StringBuilder("FileStreamLoadOperation ");
                    sb.append(this.s.id);
                    sb.append(" ");
                    sb.append(vh7.p2(this.s));
                    sb.append("x");
                    sb.append(vh7.p2(this.s));
                    sb.append(" mime_type=");
                    sb.append(this.s.mime_type);
                    sb.append(" codec=");
                    tL_document = this.s;
                    String str = null;
                    if (tL_document != null) {
                        int size = tL_document.attributes.size();
                        int i5 = i;
                        while (true) {
                            if (i5 >= size) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute = tL_document.attributes.get(i5);
                            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                str = ((TLRPC.TL_documentAttributeVideo) documentAttribute).video_codec;
                                break;
                            }
                            i5++;
                        }
                    }
                    sb.append(str);
                    sb.append(" size=");
                    sb.append(this.s.size);
                    mk4.d(sb.toString());
                    return this.c;
                }
            }
        }
        i = 0;
        mk4.d("FileStreamLoadOperation " + this.s.id + " open operation=" + this.a + " currentFile=" + this.y + " file=" + this.r + " bytesRemaining=" + this.c + " me=" + this);
        StringBuilder sb2 = new StringBuilder("FileStreamLoadOperation ");
        sb2.append(this.s.id);
        sb2.append(" ");
        sb2.append(vh7.p2(this.s));
        sb2.append("x");
        sb2.append(vh7.p2(this.s));
        sb2.append(" mime_type=");
        sb2.append(this.s.mime_type);
        sb2.append(" codec=");
        tL_document = this.s;
        String str2 = null;
        if (tL_document != null) {
        }
        sb2.append(str2);
        sb2.append(" size=");
        sb2.append(this.s.size);
        mk4.d(sb2.toString());
        return this.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0022, code lost:
    
        if (r26.f == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // wb3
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
                    mk4.g(e, true);
                    return -3;
                } catch (Exception e2) {
                    throw new IOException(e2);
                }
            }
            randomAccessFile = this.r;
            if (randomAccessFile != null) {
                break;
            }
            rj4 rj4Var = this.a;
            rj4Var.getClass();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            long[] jArr = new long[2];
            Utilities.d.b(new a55(rj4Var, jArr, this.h, i7, countDownLatch));
            try {
                countDownLatch.await();
            } catch (Exception unused) {
            }
            int i9 = (int) jArr[i6];
            if (i9 == 0) {
                this.n = new CountDownLatch(1);
                hk4 I = hk4.I(this.x);
                TLRPC.TL_document tL_document = this.s;
                Object obj = this.w;
                long j2 = this.h;
                int f = f();
                int i10 = tL_document == null ? 1 : i6;
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                rj4[] rj4VarArr = new rj4[1];
                i3 = i9;
                i4 = i6;
                hk4.N.b(new tj4(I, rj4VarArr, tL_document, null, obj, f, this, j2, false, i10, countDownLatch2));
                hk4.a(countDownLatch2, true);
                rj4 rj4Var2 = rj4VarArr[i4 == true ? 1 : 0];
                rj4 rj4Var3 = this.a;
                if (rj4Var3 != rj4Var2) {
                    rj4Var3.getClass();
                    Utilities.d.b(new ij4(rj4Var3, this, b));
                    this.a = rj4Var2;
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
            rj4 rj4Var4 = this.a;
            File file = (rj4Var4.Z == 3 && !rj4Var4.A && rj4Var4.P0) ? rj4Var4.M0 : rj4Var4.K0;
            if (this.r == null || !Objects.equals(this.y, file)) {
                if (a41.a) {
                    mk4.b("check stream file " + file);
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
                        if ((this.a.Z == 3 ? true : i4) != false) {
                            this.H = i4;
                            long length = this.y.length() - this.h;
                            this.c = length;
                            long j3 = this.e;
                            if (j3 != -1) {
                                this.c = Math.min(length, j3 - this.d);
                            }
                        }
                    } catch (Throwable unused3) {
                        if ((this.a.Z == 3) && !this.y.exists()) {
                            hk4.I(this.x).e(null, null, null, null, null, this.a.s);
                            hk4 I2 = hk4.I(this.x);
                            TLRPC.TL_document tL_document2 = this.s;
                            Object obj2 = this.w;
                            long j4 = this.h;
                            int f2 = f();
                            int i11 = tL_document2 == null ? 1 : 0;
                            CountDownLatch countDownLatch4 = new CountDownLatch(1);
                            rj4[] rj4VarArr2 = new rj4[1];
                            hk4.N.b(new tj4(I2, rj4VarArr2, tL_document2, null, obj2, f2, this, j4, false, i11, countDownLatch4));
                            hk4.a(countDownLatch4, true);
                            rj4 rj4Var5 = rj4VarArr2[0];
                            rj4 rj4Var6 = this.a;
                            if (rj4Var6 != rj4Var5) {
                                rj4Var6.getClass();
                                Utilities.d.b(new ij4(rj4Var6, this, b));
                                this.a = rj4Var5;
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
