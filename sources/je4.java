// default package

import android.net.Uri;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.ConcurrentMap$-EL;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class je4 implements t73, kc4 {
    public static final ConcurrentHashMap I = new ConcurrentHashMap();
    public static final ConcurrentHashMap J = new ConcurrentHashMap();
    public boolean E = true;
    public final ArrayList F = new ArrayList(1);
    public int G;
    public z73 H;
    public jc4 a;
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

    public static Uri k(int i, Object obj, TLRPC.Document document) {
        String s = zc4.s(null, document);
        zc4.H(i);
        File J2 = zc4.J(document);
        if (J2 != null && J2.exists()) {
            return Uri.fromFile(J2);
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
            sb.append(zc4.H(i).G(obj));
            sb.append("&name=");
            sb.append(URLEncoder.encode(zc4.C(document), "UTF-8"));
            sb.append("&reference=");
            byte[] bArr = document.file_reference;
            if (bArr == null) {
                bArr = new byte[0];
            }
            sb.append(Utilities.f(bArr));
            return Uri.parse("tg://" + s + sb.toString());
        } catch (UnsupportedEncodingException e) {
            ed4.g(e, true);
            return null;
        }
    }

    @Override // kc4
    public final void a() {
        CountDownLatch countDownLatch = this.n;
        this.n = null;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // t73
    public final void addTransferListener(t6c t6cVar) {
        t6cVar.getClass();
        ArrayList arrayList = this.F;
        if (arrayList.contains(t6cVar)) {
            return;
        }
        arrayList.add(t6cVar);
        this.G++;
    }

    @Override // t73
    public final void close() {
        ed4.d("FileStreamLoadOperation " + this.s.id + " close me=" + this);
        jc4 jc4Var = this.a;
        byte b = 1;
        if (jc4Var != null) {
            Utilities.d.c(new ac4(jc4Var, this, b));
        }
        RandomAccessFile randomAccessFile = this.r;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e) {
                ed4.g(e, true);
            }
            this.r = null;
        }
        this.b = null;
        I.remove(Long.valueOf(this.s.id));
        if (this.f) {
            this.f = false;
            z73 z73Var = this.H;
            String str = egc.a;
            for (int i = 0; i < this.G; i++) {
                ((xa3) ((t6c) this.F.get(i))).g(z73Var, this.E);
            }
            this.H = null;
        }
        CountDownLatch countDownLatch = this.n;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.n = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i) {
        z73 z73Var = this.H;
        String str = egc.a;
        for (int i2 = 0; i2 < this.G; i2++) {
            t6c t6cVar = (t6c) this.F.get(i2);
            boolean z = this.E;
            xa3 xa3Var = (xa3) t6cVar;
            synchronized (xa3Var) {
                if (z) {
                    if (z73Var != null) {
                    }
                    xa3Var.i += i;
                }
            }
        }
    }

    @Override // t73
    public final Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // t73
    public final Uri getUri() {
        return this.b;
    }

    public final int j() {
        Integer num = (Integer) ConcurrentMap$-EL.getOrDefault(J, Long.valueOf(this.s.id), null);
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x024b  */
    @Override // t73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long open(z73 z73Var) {
        int i;
        TLRPC.TL_document tL_document;
        ArrayList arrayList = this.F;
        Uri uri = z73Var.a;
        long j = z73Var.e;
        this.b = uri;
        for (int i2 = 0; i2 < this.G; i2++) {
            ((t6c) arrayList.get(i2)).getClass();
        }
        int intValue = Utilities.z(this.b.getQueryParameter("account")).intValue();
        this.x = intValue;
        this.w = zc4.H(intValue).H.get(Utilities.z(this.b.getQueryParameter("rid")));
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
        I.put(Long.valueOf(this.s.id), this);
        this.h = j;
        this.e = z73Var.f;
        zc4 H = zc4.H(this.x);
        TLRPC.TL_document tL_document4 = this.s;
        Object obj = this.w;
        long j2 = this.h;
        int j3 = j();
        int i3 = tL_document4 == null ? 1 : 0;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        jc4[] jc4VarArr = new jc4[1];
        zc4.K.c(new lc4(H, jc4VarArr, tL_document4, null, obj, j3, this, j2, false, i3, countDownLatch));
        zc4.a(countDownLatch, true);
        this.a = jc4VarArr[0];
        this.d = 0L;
        long j4 = this.s.size - j;
        this.c = j4;
        long j5 = this.e;
        if (j5 != -1) {
            this.c = Math.min(j4, j5);
        }
        this.f = true;
        this.H = z73Var;
        for (int i4 = 0; i4 < this.G; i4++) {
            ((xa3) ((t6c) arrayList.get(i4))).h(z73Var, this.E);
        }
        jc4 jc4Var = this.a;
        if (jc4Var != null) {
            File e = jc4Var.e();
            this.y = e;
            if (e != null) {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.y, "r");
                    this.r = randomAccessFile;
                    randomAccessFile.seek(this.h);
                } catch (Throwable unused) {
                }
                if (this.a.Y == 3) {
                    i = 0;
                    try {
                        this.E = false;
                        long length = this.y.length() - this.h;
                        this.c = length;
                        long j6 = this.e;
                        if (j6 != -1) {
                            this.c = Math.min(length, j6 - this.d);
                        }
                    } catch (Throwable unused2) {
                    }
                    ed4.d("FileStreamLoadOperation " + this.s.id + " open operation=" + this.a + " currentFile=" + this.y + " file=" + this.r + " bytesRemaining=" + this.c + " me=" + this);
                    StringBuilder sb = new StringBuilder("FileStreamLoadOperation ");
                    sb.append(this.s.id);
                    sb.append(" ");
                    sb.append(a77.h2(this.s));
                    sb.append("x");
                    sb.append(a77.h2(this.s));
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
                    ed4.d(sb.toString());
                    return this.c;
                }
            }
        }
        i = 0;
        ed4.d("FileStreamLoadOperation " + this.s.id + " open operation=" + this.a + " currentFile=" + this.y + " file=" + this.r + " bytesRemaining=" + this.c + " me=" + this);
        StringBuilder sb2 = new StringBuilder("FileStreamLoadOperation ");
        sb2.append(this.s.id);
        sb2.append(" ");
        sb2.append(a77.h2(this.s));
        sb2.append("x");
        sb2.append(a77.h2(this.s));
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
        ed4.d(sb2.toString());
        return this.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0022, code lost:
    
        if (r26.f == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.Serializable, long[]] */
    @Override // l73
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
                    ed4.g(e, true);
                    return -3;
                } catch (Exception e2) {
                    throw new IOException(e2);
                }
            }
            randomAccessFile = this.r;
            if (randomAccessFile != null) {
                break;
            }
            jc4 jc4Var = this.a;
            jc4Var.getClass();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ?? r6 = new long[2];
            Utilities.d.c(new zw4((Object) jc4Var, (Serializable) r6, this.h, i7, (Object) countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception unused) {
            }
            int i9 = (int) r6[i6];
            if (i9 == 0) {
                this.n = new CountDownLatch(1);
                zc4 H = zc4.H(this.x);
                TLRPC.TL_document tL_document = this.s;
                Object obj = this.w;
                long j2 = this.h;
                int j3 = j();
                int i10 = tL_document == null ? 1 : i6;
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                jc4[] jc4VarArr = new jc4[1];
                i3 = i9;
                i4 = i6;
                zc4.K.c(new lc4(H, jc4VarArr, tL_document, null, obj, j3, this, j2, false, i10, countDownLatch2));
                zc4.a(countDownLatch2, true);
                jc4 jc4Var2 = jc4VarArr[i4 == true ? 1 : 0];
                jc4 jc4Var3 = this.a;
                if (jc4Var3 != jc4Var2) {
                    jc4Var3.getClass();
                    Utilities.d.c(new ac4(jc4Var3, this, b));
                    this.a = jc4Var2;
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
            jc4 jc4Var4 = this.a;
            File file = (jc4Var4.Y == 3 && !jc4Var4.z && jc4Var4.O0) ? jc4Var4.L0 : jc4Var4.J0;
            if (this.r == null || !Objects.equals(this.y, file)) {
                if (g11.a) {
                    ed4.b("check stream file " + file);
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
                        if ((this.a.Y == 3 ? true : i4) != false) {
                            this.E = i4;
                            long length = this.y.length() - this.h;
                            this.c = length;
                            long j4 = this.e;
                            if (j4 != -1) {
                                this.c = Math.min(length, j4 - this.d);
                            }
                        }
                    } catch (Throwable unused3) {
                        if ((this.a.Y == 3) && !this.y.exists()) {
                            zc4.H(this.x).e(null, null, null, null, null, this.a.r);
                            zc4 H2 = zc4.H(this.x);
                            TLRPC.TL_document tL_document2 = this.s;
                            Object obj2 = this.w;
                            long j5 = this.h;
                            int j6 = j();
                            int i11 = tL_document2 == null ? 1 : 0;
                            CountDownLatch countDownLatch4 = new CountDownLatch(1);
                            jc4[] jc4VarArr2 = new jc4[1];
                            zc4.K.c(new lc4(H2, jc4VarArr2, tL_document2, null, obj2, j6, this, j5, false, i11, countDownLatch4));
                            zc4.a(countDownLatch4, true);
                            jc4 jc4Var5 = jc4VarArr2[0];
                            jc4 jc4Var6 = this.a;
                            if (jc4Var6 != jc4Var5) {
                                jc4Var6.getClass();
                                Utilities.d.c(new ac4(jc4Var6, this, b));
                                this.a = jc4Var5;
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
            long j7 = read;
            this.h += j7;
            this.c -= j7;
            this.d += j7;
            f(read);
        }
        return read;
    }
}
