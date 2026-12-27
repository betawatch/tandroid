// default package

import android.graphics.Typeface;
import android.util.Pair;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qj4 {
    public static j06 m1;
    public boolean A;
    public boolean A0;
    public File B;
    public boolean B0;
    public final boolean C;
    public boolean C0;
    public long D;
    public RandomAccessFile D0;
    public long E;
    public byte[] E0;
    public long F;
    public boolean F0;
    public long G;
    public final ArrayList G0;
    public byte H;
    public ArrayList H0;
    public final byte[] I;
    public ArrayList I0;
    public int J;
    public ArrayList J0;
    public final int K;
    public File K0;
    public boolean L;
    public File L0;
    public long M;
    public File M0;
    public ArrayList N;
    public File N0;
    public volatile ArrayList O;
    public File O0;
    public ArrayList P;
    public boolean P0;
    public ArrayList Q;
    public final String Q0;
    public long R;
    public RandomAccessFile R0;
    public int S;
    public RandomAccessFile S0;
    public boolean T;
    public RandomAccessFile T0;
    public int U;
    public File U0;
    public final int V;
    public File V0;
    public TLRPC.InputFileLocation W;
    public boolean W0;
    public final TLRPC.InputWebFileLocation X;
    public int X0;
    public final b3f Y;
    public final sk4 Y0;
    public volatile byte Z;
    public volatile boolean Z0;
    public boolean a;
    public volatile boolean a0;
    public volatile boolean a1;
    public rj4 b;
    public long b0;
    public boolean b1;
    public boolean c;
    public long c0;
    public final int c1;
    public long d;
    public final long d0;
    public xz d1;
    public boolean e;
    public long e0;
    public long e1;
    public boolean f;
    public long f0;
    public ik4 f1;
    public byte g;
    public pj4 g0;
    public final Runnable g1;
    public final Runnable h;
    public ek4 h0;
    public long h1;
    public d34 i;
    public final byte[] i0;
    public long i1;
    public boolean j;
    public final byte[] j0;
    public long j1;
    public final boolean k;
    public int k0;
    public int k1;
    public volatile boolean l;
    public int l0;
    public boolean m;
    public int m0;
    public ArrayList n;
    public int n0;
    public int o;
    public boolean o0;
    public byte p;
    public boolean p0;
    public byte q;
    public Object q0;
    public int r;
    public HashMap r0;
    public String s;
    public final boolean s0;
    public String t;
    public byte[] t0;
    public HashMap u;
    public byte[] u0;
    public HashMap v;
    public boolean v0;
    public RandomAccessFile w;
    public byte[] w0;
    public int x;
    public byte[] x0;
    public int y;
    public byte[] y0;
    public boolean z;
    public int z0;
    public static volatile iv3 l1 = new iv3("writeFileQueue");
    public static final Object n1 = new Object();

    public qj4(Object obj, TLRPC.Document document) {
        int lastIndexOf;
        this.g = (byte) 2;
        this.h = new gj4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.r = mf1.AUDIO_CONTENT_SAMPLING_RATE;
        this.I = new byte[24];
        this.Z = (byte) 0;
        this.G0 = new ArrayList();
        this.g1 = new gj4(this, (byte) 4);
        this.k = hh7.W4(document);
        if (document != null && !hh7.X2(document)) {
            "application/x-tgwallpattern".equals(document.mime_type);
        }
        s();
        try {
            this.q0 = obj;
            this.j = obj instanceof TL_stories.TL_storyItem;
            this.Y0 = gk4.G(obj);
            String str = "";
            if (document instanceof TLRPC.TL_documentEncrypted) {
                TLRPC.TL_inputEncryptedFileLocation tL_inputEncryptedFileLocation = new TLRPC.TL_inputEncryptedFileLocation();
                this.W = tL_inputEncryptedFileLocation;
                tL_inputEncryptedFileLocation.id = document.id;
                tL_inputEncryptedFileLocation.access_hash = document.access_hash;
                int i = document.dc_id;
                this.U = i;
                this.V = i;
                byte[] bArr = new byte[32];
                this.j0 = bArr;
                System.arraycopy(document.iv, 0, bArr, 0, 32);
                this.i0 = document.key;
            } else if (document instanceof TLRPC.TL_document) {
                TLRPC.TL_inputDocumentFileLocation tL_inputDocumentFileLocation = new TLRPC.TL_inputDocumentFileLocation();
                this.W = tL_inputDocumentFileLocation;
                tL_inputDocumentFileLocation.id = document.id;
                tL_inputDocumentFileLocation.access_hash = document.access_hash;
                byte[] bArr2 = document.file_reference;
                tL_inputDocumentFileLocation.file_reference = bArr2;
                tL_inputDocumentFileLocation.thumb_size = "";
                if (bArr2 == null) {
                    tL_inputDocumentFileLocation.file_reference = new byte[0];
                }
                int i2 = document.dc_id;
                this.U = i2;
                this.V = i2;
                this.p0 = true;
                int size = document.attributes.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                        this.C = true;
                        this.K = document.attributes.get(i3).preload_prefix_size;
                        break;
                    }
                    i3++;
                }
                if (this.j && this.C && this.K <= 0) {
                    this.K = TLObject.FLAG_19;
                }
            }
            this.b1 = "application/x-tgsticker".equals(document.mime_type) || "application/x-tgwallpattern".equals(document.mime_type);
            long j = document.size;
            this.c0 = j;
            if (this.i0 != null && j % 16 != 0) {
                long j2 = 16 - (j % 16);
                this.d0 = j2;
                this.c0 = j + j2;
            }
            String D = gk4.D(document);
            this.Q0 = D;
            if (D == null || (lastIndexOf = D.lastIndexOf(46)) == -1) {
                this.Q0 = "";
            } else {
                str = D.substring(lastIndexOf);
                this.Q0 = str;
            }
            if ("audio/ogg".equals(document.mime_type)) {
                this.c1 = ConnectionsManager.FileTypeAudio;
            } else {
                String str2 = document.mime_type;
                if ("video/mp4".equals(str2) || (pwa.x0 && "video/x-matroska".equals(str2))) {
                    this.c1 = 33554432;
                } else {
                    this.c1 = 67108864;
                }
            }
            if (str.length() <= 1) {
                this.Q0 = gk4.E(document.mime_type);
            }
        } catch (Exception e) {
            lk4.g(e, true);
            h(0, true);
        }
    }

    public static void l(long j, long j2, ArrayList arrayList) {
        boolean z;
        if (arrayList == null || j2 < j) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            oj4 oj4Var = (oj4) arrayList.get(i2);
            if (j == oj4Var.b) {
                oj4Var.b = j2;
            } else if (j2 == oj4Var.a) {
                oj4Var.a = j;
            }
            z = true;
        }
        z = false;
        Collections.sort(arrayList, new u43((byte) 17));
        while (i < arrayList.size() - 1) {
            oj4 oj4Var2 = (oj4) arrayList.get(i);
            int i3 = i + 1;
            oj4 oj4Var3 = (oj4) arrayList.get(i3);
            if (oj4Var2.b == oj4Var3.a) {
                oj4Var2.b = oj4Var3.b;
                arrayList.remove(i3);
                i--;
            }
            i++;
        }
        if (z) {
            return;
        }
        arrayList.add(new oj4(j, j2));
    }

    public final void a(long j, long j2, ArrayList arrayList, boolean z) {
        if (arrayList == null || j2 < j) {
            return;
        }
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            oj4 oj4Var = (oj4) arrayList.get(i);
            long j3 = oj4Var.a;
            long j4 = oj4Var.b;
            if (j > j3) {
                if (j2 < j4) {
                    arrayList.add(0, new oj4(j3, j));
                    oj4Var.a = j2;
                } else if (j < j4) {
                    oj4Var.b = j;
                }
                z2 = true;
                break;
            }
            if (j2 >= j4) {
                arrayList.remove(i);
            } else if (j2 > j3) {
                oj4Var.a = j2;
            }
            z2 = true;
            break;
        }
        if (z) {
            if (!z2) {
                if (z31.a) {
                    lk4.d(this.M0 + " downloaded duplicate file part " + j + " - " + j2);
                    return;
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            if (this.i != null) {
                l1.a(this.i);
            }
            synchronized (this) {
                this.Z0 = true;
            }
            iv3 iv3Var = l1;
            d34 d34Var = new d34(this, arrayList2, (byte) 19);
            this.i = d34Var;
            iv3Var.b(d34Var);
            g();
        }
    }

    public final void b() {
        try {
            RandomAccessFile randomAccessFile = this.R0;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.getChannel().close();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                this.R0.close();
                this.R0 = null;
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        try {
            RandomAccessFile randomAccessFile2 = this.w;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.getChannel().close();
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                this.w.close();
                this.w = null;
            }
        } catch (Exception e4) {
            lk4.g(e4, true);
        }
        try {
            RandomAccessFile randomAccessFile3 = this.D0;
            if (randomAccessFile3 != null) {
                try {
                    randomAccessFile3.getChannel().close();
                } catch (Exception e5) {
                    lk4.g(e5, true);
                }
                this.D0.close();
                this.D0 = null;
            }
        } catch (Exception e6) {
            lk4.g(e6, true);
        }
        try {
            if (this.T0 != null) {
                synchronized (this) {
                    if (this.Z0) {
                        this.a1 = true;
                    } else {
                        try {
                            this.T0.getChannel().close();
                        } catch (Exception e7) {
                            lk4.g(e7, true);
                        }
                        this.T0.close();
                        this.T0 = null;
                    }
                }
            }
        } catch (Exception e8) {
            lk4.g(e8, true);
        }
        try {
            RandomAccessFile randomAccessFile4 = this.S0;
            if (randomAccessFile4 != null) {
                randomAccessFile4.close();
                this.S0 = null;
            }
        } catch (Exception e9) {
            lk4.g(e9, true);
        }
        if (this.J0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            int size = this.J0.size();
            ArrayList arrayList = this.J0;
            if (i >= size) {
                arrayList.clear();
                return;
            }
            pj4 pj4Var = (pj4) arrayList.get(i);
            TLRPC.TL_upload_file tL_upload_file = pj4Var.f;
            if (tL_upload_file != null) {
                tL_upload_file.disableFree = false;
                tL_upload_file.freeResources();
            } else {
                TLRPC.TL_upload_webFile tL_upload_webFile = pj4Var.g;
                if (tL_upload_webFile != null) {
                    tL_upload_webFile.disableFree = false;
                    tL_upload_webFile.freeResources();
                } else {
                    TLRPC.TL_upload_cdnFile tL_upload_cdnFile = pj4Var.h;
                    if (tL_upload_cdnFile != null) {
                        tL_upload_cdnFile.disableFree = false;
                        tL_upload_cdnFile.freeResources();
                    }
                }
            }
            i++;
        }
    }

    public final void c(pj4 pj4Var, boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = Long.MAX_VALUE;
        int i = 0;
        while (true) {
            int size = this.H0.size();
            arrayList = this.H0;
            if (i >= size) {
                break;
            }
            pj4 pj4Var2 = (pj4) arrayList.get(i);
            j = Math.min(pj4Var2.e, j);
            if (this.z) {
                this.v.remove(Long.valueOf(pj4Var2.e));
            } else {
                ArrayList arrayList3 = this.P;
                long j2 = pj4Var2.e;
                l(j2, pj4Var2.c + j2, arrayList3);
            }
            if (pj4Var != pj4Var2 && pj4Var2.a != 0) {
                byte b = 1;
                pj4Var2.j = true;
                if (z2) {
                    this.I0.add(pj4Var2);
                    pj4Var2.l = new jj4(this, pj4Var2, b);
                    ConnectionsManager.getInstance(this.S).cancelRequest(pj4Var2.a, true, new kj4(pj4Var2, (byte) 0));
                } else {
                    ConnectionsManager.getInstance(this.S).cancelRequest(pj4Var2.a, true);
                    pj4Var2.k = true;
                }
            }
            i++;
        }
        arrayList.clear();
        an.h3(new gj4(this, (byte) 3));
        int i2 = 0;
        while (true) {
            int size2 = this.J0.size();
            arrayList2 = this.J0;
            if (i2 >= size2) {
                break;
            }
            pj4 pj4Var3 = (pj4) arrayList2.get(i2);
            if (this.z) {
                this.v.remove(Long.valueOf(pj4Var3.e));
            } else {
                ArrayList arrayList4 = this.P;
                long j3 = pj4Var3.e;
                l(j3, pj4Var3.c + j3, arrayList4);
            }
            TLRPC.TL_upload_file tL_upload_file = pj4Var3.f;
            if (tL_upload_file != null) {
                tL_upload_file.disableFree = false;
                tL_upload_file.freeResources();
            } else {
                TLRPC.TL_upload_webFile tL_upload_webFile = pj4Var3.g;
                if (tL_upload_webFile != null) {
                    tL_upload_webFile.disableFree = false;
                    tL_upload_webFile.freeResources();
                } else {
                    TLRPC.TL_upload_cdnFile tL_upload_cdnFile = pj4Var3.h;
                    if (tL_upload_cdnFile != null) {
                        tL_upload_cdnFile.disableFree = false;
                        tL_upload_cdnFile.freeResources();
                    }
                }
            }
            j = Math.min(pj4Var3.e, j);
            i2++;
        }
        arrayList2.clear();
        this.m0 = 0;
        if (!z && this.z) {
            this.R = this.y;
        } else if (this.N == null) {
            this.b0 = j;
            this.R = j;
        }
    }

    public final long d(long j, long j2, NativeByteBuffer nativeByteBuffer) {
        long j3;
        int limit = nativeByteBuffer.limit();
        long j4 = j;
        while (j4 >= j2 - 16) {
            long j5 = j2 + limit;
            if (j4 >= j5) {
                break;
            }
            long j6 = j5 - 16;
            byte[] bArr = this.I;
            if (j4 >= j6) {
                long j7 = j5 - j4;
                if (j7 > 2147483647L) {
                    zq4.h("!!!");
                    return 0L;
                }
                this.J = (int) j7;
                nativeByteBuffer.position(nativeByteBuffer.limit() - this.J);
                nativeByteBuffer.readBytes(bArr, 0, this.J, false);
                return j5;
            }
            if (this.J != 0) {
                nativeByteBuffer.position(0);
                int i = this.J;
                nativeByteBuffer.readBytes(bArr, i, 16 - i, false);
                this.J = 0;
                j3 = 0;
            } else {
                j3 = 0;
                long j8 = j4 - j2;
                if (j8 > 2147483647L) {
                    zq4.h("!!!");
                    return 0L;
                }
                nativeByteBuffer.position((int) j8);
                nativeByteBuffer.readBytes(bArr, 0, 16, false);
            }
            int i2 = ((bArr[0] & 255) << 24) + ((bArr[1] & 255) << 16) + ((bArr[2] & 255) << 8) + (bArr[3] & 255);
            if (i2 == 0) {
                return j3;
            }
            if (i2 == 1) {
                i2 = ((bArr[12] & 255) << 24) + ((bArr[13] & 255) << 16) + ((bArr[14] & 255) << 8) + (bArr[15] & 255);
            }
            if (bArr[4] == 109 && bArr[5] == 111 && bArr[6] == 111 && bArr[7] == 118) {
                return -i2;
            }
            j4 += i2;
            if (j4 >= j5) {
                return j4;
            }
        }
        return 0L;
    }

    public final File e() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        File[] fileArr = new File[1];
        Utilities.d.b(new o33(this, fileArr, countDownLatch, (byte) 25));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        return fileArr[0];
    }

    public final long f(long j, long j2, ArrayList arrayList) {
        long j3;
        if (arrayList != null && this.Z != 3 && !arrayList.isEmpty()) {
            int size = arrayList.size();
            oj4 oj4Var = null;
            int i = 0;
            while (true) {
                if (i >= size) {
                    j3 = j2;
                    break;
                }
                oj4 oj4Var2 = (oj4) arrayList.get(i);
                long j4 = oj4Var2.a;
                if (j <= j4 && (oj4Var == null || j4 < oj4Var.a)) {
                    oj4Var = oj4Var2;
                }
                if (j4 <= j && oj4Var2.b > j) {
                    j3 = 0;
                    break;
                }
                i++;
            }
            if (j3 != 0) {
                return oj4Var != null ? Math.min(j2, oj4Var.a - j) : Math.min(j2, Math.max(this.c0 - j, 0L));
            }
        } else {
            if (this.Z == 3) {
                return j2;
            }
            long j5 = this.b0;
            if (j5 != 0) {
                return Math.min(j2, Math.max(j5 - j, 0L));
            }
        }
        return 0L;
    }

    public final void g() {
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((rj4) this.n.get(i)).a();
            }
        }
    }

    public final void h(int i, boolean z) {
        b();
        this.Z = i == 1 ? (byte) 4 : (byte) 2;
        byte b = 0;
        if (this.h0 != null && z31.a) {
            long currentTimeMillis = this.e1 != 0 ? System.currentTimeMillis() - this.e1 : 0L;
            File file = this.M0;
            if (i == 1) {
                lk4.b("cancel downloading file to " + file + " time = " + currentTimeMillis + " dc = " + this.U + " size = " + an.j0(this.c0, false, false));
            } else {
                lk4.b("failed downloading file to " + file + " reason = " + i + " time = " + currentTimeMillis + " dc = " + this.U + " size = " + an.j0(this.c0, false, false));
            }
        }
        if (z) {
            Utilities.d.b(new ij4(this, i, b));
            return;
        }
        ek4 ek4Var = this.h0;
        if (ek4Var != null) {
            ek4Var.b(this, i);
        }
        g();
    }

    public final void i(int i, boolean z, boolean z2) {
        if (this.Z == 1 || this.Z == 5) {
            this.Z = (byte) 3;
            g();
            b();
            byte b = 24;
            if (!this.z && !z2) {
                l1.b(new sna((Object) this, (Object) this.N0, (Object) this.O0, (Object) this.B, (Serializable) this.K0, z, (byte) 9));
                this.N0 = null;
                this.O0 = null;
                this.B = null;
                this.h0.getClass();
                gk4.N.b(new d34(this, this.f1, b));
                return;
            }
            this.A = true;
            boolean z3 = z31.a;
            File file = this.K0;
            if (i == 1) {
                lk4.b("file already exist " + file);
            } else {
                StringBuilder sb = new StringBuilder("finished preloading file to ");
                sb.append(file);
                sb.append(" loaded ");
                sb.append(this.b0);
                sb.append(" of ");
                sb.append(this.c0);
                sb.append(" prefSize=");
                w50.q(this.K, sb);
            }
            if (this.Y0 != null) {
                byte b2 = 26;
                if (this.K0 != null) {
                    tk4 tk4Var = gk4.I(this.S).d;
                    List singletonList = Collections.singletonList(new z91(this.K0));
                    tk4Var.getClass();
                    tk4Var.i(new d34(tk4Var, singletonList, b2));
                }
                if (this.O0 != null) {
                    tk4 tk4Var2 = gk4.I(this.S).d;
                    List singletonList2 = Collections.singletonList(new z91(this.O0));
                    tk4Var2.getClass();
                    tk4Var2.i(new d34(tk4Var2, singletonList2, b2));
                }
            }
            this.h0.getClass();
            gk4.N.b(new d34(this, this.f1, b));
            this.h0.c(this, this.M0);
        }
    }

    public final void j() {
        if (this.Z != 1) {
            return;
        }
        this.a0 = true;
        this.h1 = 0L;
        Utilities.d.b(new gj4(this, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x02a8, code lost:
    
        if (r44.H0.isEmpty() != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x03ee, code lost:
    
        if (r12 != false) goto L170;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05ab A[Catch: Exception -> 0x05ca, TryCatch #0 {Exception -> 0x05ca, blocks: (B:70:0x007e, B:72:0x0082, B:74:0x008e, B:76:0x0098, B:78:0x009b, B:80:0x009f, B:82:0x00a2, B:84:0x00a6, B:88:0x00b1, B:90:0x00b5, B:92:0x00c9, B:96:0x05c6, B:98:0x00d4, B:100:0x00de, B:102:0x00ea, B:104:0x00fc, B:106:0x0106, B:107:0x0116, B:109:0x0109, B:111:0x010d, B:112:0x0110, B:114:0x0114, B:115:0x011c, B:117:0x012c, B:118:0x0170, B:120:0x0174, B:122:0x01b9, B:123:0x01c0, B:125:0x01df, B:127:0x01f0, B:129:0x0200, B:130:0x0216, B:131:0x021d, B:132:0x020c, B:133:0x0219, B:134:0x021f, B:136:0x0240, B:138:0x0244, B:140:0x024a, B:142:0x0250, B:146:0x025b, B:149:0x055e, B:151:0x0566, B:153:0x0572, B:155:0x057a, B:157:0x057d, B:159:0x0589, B:161:0x058d, B:162:0x0594, B:164:0x0598, B:165:0x059f, B:167:0x05a3, B:169:0x05ab, B:171:0x05b1, B:173:0x05b6, B:175:0x05bb, B:179:0x0269, B:181:0x026d, B:183:0x0278, B:187:0x028b, B:189:0x028f, B:191:0x0294, B:193:0x0298, B:197:0x02a2, B:201:0x02ad, B:204:0x02cf, B:206:0x02d8, B:208:0x02f1, B:210:0x02f9, B:212:0x0308, B:213:0x030d, B:214:0x031e, B:215:0x031f, B:217:0x0323, B:218:0x0355, B:220:0x0359, B:221:0x038f, B:223:0x03ab, B:225:0x03bb, B:227:0x03c9, B:230:0x03cf, B:234:0x03e1, B:236:0x03e7, B:240:0x03f0, B:242:0x0400, B:243:0x0416, B:245:0x041f, B:247:0x042e, B:248:0x0469, B:250:0x0477, B:252:0x047b, B:254:0x047f, B:255:0x04cc, B:257:0x04d0, B:258:0x04ee, B:260:0x04f8, B:261:0x0527, B:263:0x052b, B:264:0x0537, B:266:0x053f, B:268:0x0544, B:270:0x0548, B:271:0x0551, B:274:0x050d, B:275:0x0514, B:278:0x0515, B:284:0x02ba, B:288:0x02c2, B:297:0x00b8, B:299:0x00bc, B:300:0x00bf, B:302:0x00c3), top: B:69:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05b1 A[Catch: Exception -> 0x05ca, TryCatch #0 {Exception -> 0x05ca, blocks: (B:70:0x007e, B:72:0x0082, B:74:0x008e, B:76:0x0098, B:78:0x009b, B:80:0x009f, B:82:0x00a2, B:84:0x00a6, B:88:0x00b1, B:90:0x00b5, B:92:0x00c9, B:96:0x05c6, B:98:0x00d4, B:100:0x00de, B:102:0x00ea, B:104:0x00fc, B:106:0x0106, B:107:0x0116, B:109:0x0109, B:111:0x010d, B:112:0x0110, B:114:0x0114, B:115:0x011c, B:117:0x012c, B:118:0x0170, B:120:0x0174, B:122:0x01b9, B:123:0x01c0, B:125:0x01df, B:127:0x01f0, B:129:0x0200, B:130:0x0216, B:131:0x021d, B:132:0x020c, B:133:0x0219, B:134:0x021f, B:136:0x0240, B:138:0x0244, B:140:0x024a, B:142:0x0250, B:146:0x025b, B:149:0x055e, B:151:0x0566, B:153:0x0572, B:155:0x057a, B:157:0x057d, B:159:0x0589, B:161:0x058d, B:162:0x0594, B:164:0x0598, B:165:0x059f, B:167:0x05a3, B:169:0x05ab, B:171:0x05b1, B:173:0x05b6, B:175:0x05bb, B:179:0x0269, B:181:0x026d, B:183:0x0278, B:187:0x028b, B:189:0x028f, B:191:0x0294, B:193:0x0298, B:197:0x02a2, B:201:0x02ad, B:204:0x02cf, B:206:0x02d8, B:208:0x02f1, B:210:0x02f9, B:212:0x0308, B:213:0x030d, B:214:0x031e, B:215:0x031f, B:217:0x0323, B:218:0x0355, B:220:0x0359, B:221:0x038f, B:223:0x03ab, B:225:0x03bb, B:227:0x03c9, B:230:0x03cf, B:234:0x03e1, B:236:0x03e7, B:240:0x03f0, B:242:0x0400, B:243:0x0416, B:245:0x041f, B:247:0x042e, B:248:0x0469, B:250:0x0477, B:252:0x047b, B:254:0x047f, B:255:0x04cc, B:257:0x04d0, B:258:0x04ee, B:260:0x04f8, B:261:0x0527, B:263:0x052b, B:264:0x0537, B:266:0x053f, B:268:0x0544, B:270:0x0548, B:271:0x0551, B:274:0x050d, B:275:0x0514, B:278:0x0515, B:284:0x02ba, B:288:0x02c2, B:297:0x00b8, B:299:0x00bc, B:300:0x00bf, B:302:0x00c3), top: B:69:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02d8 A[Catch: Exception -> 0x05ca, TryCatch #0 {Exception -> 0x05ca, blocks: (B:70:0x007e, B:72:0x0082, B:74:0x008e, B:76:0x0098, B:78:0x009b, B:80:0x009f, B:82:0x00a2, B:84:0x00a6, B:88:0x00b1, B:90:0x00b5, B:92:0x00c9, B:96:0x05c6, B:98:0x00d4, B:100:0x00de, B:102:0x00ea, B:104:0x00fc, B:106:0x0106, B:107:0x0116, B:109:0x0109, B:111:0x010d, B:112:0x0110, B:114:0x0114, B:115:0x011c, B:117:0x012c, B:118:0x0170, B:120:0x0174, B:122:0x01b9, B:123:0x01c0, B:125:0x01df, B:127:0x01f0, B:129:0x0200, B:130:0x0216, B:131:0x021d, B:132:0x020c, B:133:0x0219, B:134:0x021f, B:136:0x0240, B:138:0x0244, B:140:0x024a, B:142:0x0250, B:146:0x025b, B:149:0x055e, B:151:0x0566, B:153:0x0572, B:155:0x057a, B:157:0x057d, B:159:0x0589, B:161:0x058d, B:162:0x0594, B:164:0x0598, B:165:0x059f, B:167:0x05a3, B:169:0x05ab, B:171:0x05b1, B:173:0x05b6, B:175:0x05bb, B:179:0x0269, B:181:0x026d, B:183:0x0278, B:187:0x028b, B:189:0x028f, B:191:0x0294, B:193:0x0298, B:197:0x02a2, B:201:0x02ad, B:204:0x02cf, B:206:0x02d8, B:208:0x02f1, B:210:0x02f9, B:212:0x0308, B:213:0x030d, B:214:0x031e, B:215:0x031f, B:217:0x0323, B:218:0x0355, B:220:0x0359, B:221:0x038f, B:223:0x03ab, B:225:0x03bb, B:227:0x03c9, B:230:0x03cf, B:234:0x03e1, B:236:0x03e7, B:240:0x03f0, B:242:0x0400, B:243:0x0416, B:245:0x041f, B:247:0x042e, B:248:0x0469, B:250:0x0477, B:252:0x047b, B:254:0x047f, B:255:0x04cc, B:257:0x04d0, B:258:0x04ee, B:260:0x04f8, B:261:0x0527, B:263:0x052b, B:264:0x0537, B:266:0x053f, B:268:0x0544, B:270:0x0548, B:271:0x0551, B:274:0x050d, B:275:0x0514, B:278:0x0515, B:284:0x02ba, B:288:0x02c2, B:297:0x00b8, B:299:0x00bc, B:300:0x00bf, B:302:0x00c3), top: B:69:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0323 A[Catch: Exception -> 0x05ca, TryCatch #0 {Exception -> 0x05ca, blocks: (B:70:0x007e, B:72:0x0082, B:74:0x008e, B:76:0x0098, B:78:0x009b, B:80:0x009f, B:82:0x00a2, B:84:0x00a6, B:88:0x00b1, B:90:0x00b5, B:92:0x00c9, B:96:0x05c6, B:98:0x00d4, B:100:0x00de, B:102:0x00ea, B:104:0x00fc, B:106:0x0106, B:107:0x0116, B:109:0x0109, B:111:0x010d, B:112:0x0110, B:114:0x0114, B:115:0x011c, B:117:0x012c, B:118:0x0170, B:120:0x0174, B:122:0x01b9, B:123:0x01c0, B:125:0x01df, B:127:0x01f0, B:129:0x0200, B:130:0x0216, B:131:0x021d, B:132:0x020c, B:133:0x0219, B:134:0x021f, B:136:0x0240, B:138:0x0244, B:140:0x024a, B:142:0x0250, B:146:0x025b, B:149:0x055e, B:151:0x0566, B:153:0x0572, B:155:0x057a, B:157:0x057d, B:159:0x0589, B:161:0x058d, B:162:0x0594, B:164:0x0598, B:165:0x059f, B:167:0x05a3, B:169:0x05ab, B:171:0x05b1, B:173:0x05b6, B:175:0x05bb, B:179:0x0269, B:181:0x026d, B:183:0x0278, B:187:0x028b, B:189:0x028f, B:191:0x0294, B:193:0x0298, B:197:0x02a2, B:201:0x02ad, B:204:0x02cf, B:206:0x02d8, B:208:0x02f1, B:210:0x02f9, B:212:0x0308, B:213:0x030d, B:214:0x031e, B:215:0x031f, B:217:0x0323, B:218:0x0355, B:220:0x0359, B:221:0x038f, B:223:0x03ab, B:225:0x03bb, B:227:0x03c9, B:230:0x03cf, B:234:0x03e1, B:236:0x03e7, B:240:0x03f0, B:242:0x0400, B:243:0x0416, B:245:0x041f, B:247:0x042e, B:248:0x0469, B:250:0x0477, B:252:0x047b, B:254:0x047f, B:255:0x04cc, B:257:0x04d0, B:258:0x04ee, B:260:0x04f8, B:261:0x0527, B:263:0x052b, B:264:0x0537, B:266:0x053f, B:268:0x0544, B:270:0x0548, B:271:0x0551, B:274:0x050d, B:275:0x0514, B:278:0x0515, B:284:0x02ba, B:288:0x02c2, B:297:0x00b8, B:299:0x00bc, B:300:0x00bf, B:302:0x00c3), top: B:69:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0359 A[Catch: Exception -> 0x05ca, TryCatch #0 {Exception -> 0x05ca, blocks: (B:70:0x007e, B:72:0x0082, B:74:0x008e, B:76:0x0098, B:78:0x009b, B:80:0x009f, B:82:0x00a2, B:84:0x00a6, B:88:0x00b1, B:90:0x00b5, B:92:0x00c9, B:96:0x05c6, B:98:0x00d4, B:100:0x00de, B:102:0x00ea, B:104:0x00fc, B:106:0x0106, B:107:0x0116, B:109:0x0109, B:111:0x010d, B:112:0x0110, B:114:0x0114, B:115:0x011c, B:117:0x012c, B:118:0x0170, B:120:0x0174, B:122:0x01b9, B:123:0x01c0, B:125:0x01df, B:127:0x01f0, B:129:0x0200, B:130:0x0216, B:131:0x021d, B:132:0x020c, B:133:0x0219, B:134:0x021f, B:136:0x0240, B:138:0x0244, B:140:0x024a, B:142:0x0250, B:146:0x025b, B:149:0x055e, B:151:0x0566, B:153:0x0572, B:155:0x057a, B:157:0x057d, B:159:0x0589, B:161:0x058d, B:162:0x0594, B:164:0x0598, B:165:0x059f, B:167:0x05a3, B:169:0x05ab, B:171:0x05b1, B:173:0x05b6, B:175:0x05bb, B:179:0x0269, B:181:0x026d, B:183:0x0278, B:187:0x028b, B:189:0x028f, B:191:0x0294, B:193:0x0298, B:197:0x02a2, B:201:0x02ad, B:204:0x02cf, B:206:0x02d8, B:208:0x02f1, B:210:0x02f9, B:212:0x0308, B:213:0x030d, B:214:0x031e, B:215:0x031f, B:217:0x0323, B:218:0x0355, B:220:0x0359, B:221:0x038f, B:223:0x03ab, B:225:0x03bb, B:227:0x03c9, B:230:0x03cf, B:234:0x03e1, B:236:0x03e7, B:240:0x03f0, B:242:0x0400, B:243:0x0416, B:245:0x041f, B:247:0x042e, B:248:0x0469, B:250:0x0477, B:252:0x047b, B:254:0x047f, B:255:0x04cc, B:257:0x04d0, B:258:0x04ee, B:260:0x04f8, B:261:0x0527, B:263:0x052b, B:264:0x0537, B:266:0x053f, B:268:0x0544, B:270:0x0548, B:271:0x0551, B:274:0x050d, B:275:0x0514, B:278:0x0515, B:284:0x02ba, B:288:0x02c2, B:297:0x00b8, B:299:0x00bc, B:300:0x00bf, B:302:0x00c3), top: B:69:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03ab A[Catch: Exception -> 0x05ca, TryCatch #0 {Exception -> 0x05ca, blocks: (B:70:0x007e, B:72:0x0082, B:74:0x008e, B:76:0x0098, B:78:0x009b, B:80:0x009f, B:82:0x00a2, B:84:0x00a6, B:88:0x00b1, B:90:0x00b5, B:92:0x00c9, B:96:0x05c6, B:98:0x00d4, B:100:0x00de, B:102:0x00ea, B:104:0x00fc, B:106:0x0106, B:107:0x0116, B:109:0x0109, B:111:0x010d, B:112:0x0110, B:114:0x0114, B:115:0x011c, B:117:0x012c, B:118:0x0170, B:120:0x0174, B:122:0x01b9, B:123:0x01c0, B:125:0x01df, B:127:0x01f0, B:129:0x0200, B:130:0x0216, B:131:0x021d, B:132:0x020c, B:133:0x0219, B:134:0x021f, B:136:0x0240, B:138:0x0244, B:140:0x024a, B:142:0x0250, B:146:0x025b, B:149:0x055e, B:151:0x0566, B:153:0x0572, B:155:0x057a, B:157:0x057d, B:159:0x0589, B:161:0x058d, B:162:0x0594, B:164:0x0598, B:165:0x059f, B:167:0x05a3, B:169:0x05ab, B:171:0x05b1, B:173:0x05b6, B:175:0x05bb, B:179:0x0269, B:181:0x026d, B:183:0x0278, B:187:0x028b, B:189:0x028f, B:191:0x0294, B:193:0x0298, B:197:0x02a2, B:201:0x02ad, B:204:0x02cf, B:206:0x02d8, B:208:0x02f1, B:210:0x02f9, B:212:0x0308, B:213:0x030d, B:214:0x031e, B:215:0x031f, B:217:0x0323, B:218:0x0355, B:220:0x0359, B:221:0x038f, B:223:0x03ab, B:225:0x03bb, B:227:0x03c9, B:230:0x03cf, B:234:0x03e1, B:236:0x03e7, B:240:0x03f0, B:242:0x0400, B:243:0x0416, B:245:0x041f, B:247:0x042e, B:248:0x0469, B:250:0x0477, B:252:0x047b, B:254:0x047f, B:255:0x04cc, B:257:0x04d0, B:258:0x04ee, B:260:0x04f8, B:261:0x0527, B:263:0x052b, B:264:0x0537, B:266:0x053f, B:268:0x0544, B:270:0x0548, B:271:0x0551, B:274:0x050d, B:275:0x0514, B:278:0x0515, B:284:0x02ba, B:288:0x02c2, B:297:0x00b8, B:299:0x00bc, B:300:0x00bf, B:302:0x00c3), top: B:69:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x052b A[Catch: Exception -> 0x05ca, TryCatch #0 {Exception -> 0x05ca, blocks: (B:70:0x007e, B:72:0x0082, B:74:0x008e, B:76:0x0098, B:78:0x009b, B:80:0x009f, B:82:0x00a2, B:84:0x00a6, B:88:0x00b1, B:90:0x00b5, B:92:0x00c9, B:96:0x05c6, B:98:0x00d4, B:100:0x00de, B:102:0x00ea, B:104:0x00fc, B:106:0x0106, B:107:0x0116, B:109:0x0109, B:111:0x010d, B:112:0x0110, B:114:0x0114, B:115:0x011c, B:117:0x012c, B:118:0x0170, B:120:0x0174, B:122:0x01b9, B:123:0x01c0, B:125:0x01df, B:127:0x01f0, B:129:0x0200, B:130:0x0216, B:131:0x021d, B:132:0x020c, B:133:0x0219, B:134:0x021f, B:136:0x0240, B:138:0x0244, B:140:0x024a, B:142:0x0250, B:146:0x025b, B:149:0x055e, B:151:0x0566, B:153:0x0572, B:155:0x057a, B:157:0x057d, B:159:0x0589, B:161:0x058d, B:162:0x0594, B:164:0x0598, B:165:0x059f, B:167:0x05a3, B:169:0x05ab, B:171:0x05b1, B:173:0x05b6, B:175:0x05bb, B:179:0x0269, B:181:0x026d, B:183:0x0278, B:187:0x028b, B:189:0x028f, B:191:0x0294, B:193:0x0298, B:197:0x02a2, B:201:0x02ad, B:204:0x02cf, B:206:0x02d8, B:208:0x02f1, B:210:0x02f9, B:212:0x0308, B:213:0x030d, B:214:0x031e, B:215:0x031f, B:217:0x0323, B:218:0x0355, B:220:0x0359, B:221:0x038f, B:223:0x03ab, B:225:0x03bb, B:227:0x03c9, B:230:0x03cf, B:234:0x03e1, B:236:0x03e7, B:240:0x03f0, B:242:0x0400, B:243:0x0416, B:245:0x041f, B:247:0x042e, B:248:0x0469, B:250:0x0477, B:252:0x047b, B:254:0x047f, B:255:0x04cc, B:257:0x04d0, B:258:0x04ee, B:260:0x04f8, B:261:0x0527, B:263:0x052b, B:264:0x0537, B:266:0x053f, B:268:0x0544, B:270:0x0548, B:271:0x0551, B:274:0x050d, B:275:0x0514, B:278:0x0515, B:284:0x02ba, B:288:0x02c2, B:297:0x00b8, B:299:0x00bc, B:300:0x00bf, B:302:0x00c3), top: B:69:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0548 A[Catch: Exception -> 0x05ca, TryCatch #0 {Exception -> 0x05ca, blocks: (B:70:0x007e, B:72:0x0082, B:74:0x008e, B:76:0x0098, B:78:0x009b, B:80:0x009f, B:82:0x00a2, B:84:0x00a6, B:88:0x00b1, B:90:0x00b5, B:92:0x00c9, B:96:0x05c6, B:98:0x00d4, B:100:0x00de, B:102:0x00ea, B:104:0x00fc, B:106:0x0106, B:107:0x0116, B:109:0x0109, B:111:0x010d, B:112:0x0110, B:114:0x0114, B:115:0x011c, B:117:0x012c, B:118:0x0170, B:120:0x0174, B:122:0x01b9, B:123:0x01c0, B:125:0x01df, B:127:0x01f0, B:129:0x0200, B:130:0x0216, B:131:0x021d, B:132:0x020c, B:133:0x0219, B:134:0x021f, B:136:0x0240, B:138:0x0244, B:140:0x024a, B:142:0x0250, B:146:0x025b, B:149:0x055e, B:151:0x0566, B:153:0x0572, B:155:0x057a, B:157:0x057d, B:159:0x0589, B:161:0x058d, B:162:0x0594, B:164:0x0598, B:165:0x059f, B:167:0x05a3, B:169:0x05ab, B:171:0x05b1, B:173:0x05b6, B:175:0x05bb, B:179:0x0269, B:181:0x026d, B:183:0x0278, B:187:0x028b, B:189:0x028f, B:191:0x0294, B:193:0x0298, B:197:0x02a2, B:201:0x02ad, B:204:0x02cf, B:206:0x02d8, B:208:0x02f1, B:210:0x02f9, B:212:0x0308, B:213:0x030d, B:214:0x031e, B:215:0x031f, B:217:0x0323, B:218:0x0355, B:220:0x0359, B:221:0x038f, B:223:0x03ab, B:225:0x03bb, B:227:0x03c9, B:230:0x03cf, B:234:0x03e1, B:236:0x03e7, B:240:0x03f0, B:242:0x0400, B:243:0x0416, B:245:0x041f, B:247:0x042e, B:248:0x0469, B:250:0x0477, B:252:0x047b, B:254:0x047f, B:255:0x04cc, B:257:0x04d0, B:258:0x04ee, B:260:0x04f8, B:261:0x0527, B:263:0x052b, B:264:0x0537, B:266:0x053f, B:268:0x0544, B:270:0x0548, B:271:0x0551, B:274:0x050d, B:275:0x0514, B:278:0x0515, B:284:0x02ba, B:288:0x02c2, B:297:0x00b8, B:299:0x00bc, B:300:0x00bf, B:302:0x00c3), top: B:69:0x007e }] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(pj4 pj4Var, TLRPC.TL_error tL_error) {
        int i;
        long j;
        NativeByteBuffer nativeByteBuffer;
        ?? r15;
        char c;
        String str;
        char c2;
        char c3;
        char c4;
        boolean z;
        boolean z2;
        byte[] bArr;
        boolean z3;
        RandomAccessFile randomAccessFile;
        boolean z4;
        boolean z5;
        long j2;
        boolean z6;
        TLRPC.TL_fileHash tL_fileHash;
        Integer num;
        byte b = 3;
        if (this.Z != 1 && this.Z != 5) {
            boolean z7 = z31.a;
            if (this.Z != 3) {
                return false;
            }
            StringBuilder sb = new StringBuilder("trying to write to finished file ");
            sb.append(this.s);
            sb.append(" offset ");
            sb.append(pj4Var.e);
            sb.append(" ");
            sb.append(this.c0);
            sb.append(" reqToken=");
            sb.append(pj4Var.a);
            sb.append(" (state=");
            lk4.f(new kk4(uwb.j(sb, this.Z, ")")));
            return false;
        }
        int i2 = pj4Var.a;
        this.H0.remove(pj4Var);
        an.h3(new ij4(this, i2, b));
        String str2 = " secret = ";
        if (tL_error == null) {
            try {
                if (this.N == null) {
                    j = 0;
                    i = 0;
                    if (this.b0 != pj4Var.e) {
                        this.J0.add(pj4Var);
                        TLRPC.TL_upload_file tL_upload_file = pj4Var.f;
                        if (tL_upload_file != null) {
                            tL_upload_file.disableFree = true;
                            return false;
                        }
                        TLRPC.TL_upload_webFile tL_upload_webFile = pj4Var.g;
                        if (tL_upload_webFile != null) {
                            tL_upload_webFile.disableFree = true;
                            return false;
                        }
                        TLRPC.TL_upload_cdnFile tL_upload_cdnFile = pj4Var.h;
                        if (tL_upload_cdnFile == null) {
                            return false;
                        }
                        tL_upload_cdnFile.disableFree = true;
                        return false;
                    }
                } else {
                    i = 0;
                    j = 0;
                }
                TLRPC.TL_upload_file tL_upload_file2 = pj4Var.f;
                if (tL_upload_file2 != null) {
                    nativeByteBuffer = tL_upload_file2.bytes;
                } else {
                    TLRPC.TL_upload_webFile tL_upload_webFile2 = pj4Var.g;
                    if (tL_upload_webFile2 != null) {
                        nativeByteBuffer = tL_upload_webFile2.bytes;
                    } else {
                        TLRPC.TL_upload_cdnFile tL_upload_cdnFile2 = pj4Var.h;
                        nativeByteBuffer = tL_upload_cdnFile2 != null ? tL_upload_cdnFile2.bytes : null;
                    }
                }
                if (nativeByteBuffer == null) {
                    r15 = 0;
                } else if (nativeByteBuffer.limit() == 0) {
                    r15 = i;
                } else {
                    int limit = nativeByteBuffer.limit();
                    if (this.v0) {
                        long j3 = (pj4Var.e / 131072) << 17;
                        HashMap hashMap = this.r0;
                        if (hashMap != null) {
                            c = 17;
                            tL_fileHash = (TLRPC.TL_fileHash) hashMap.get(Long.valueOf(j3));
                        } else {
                            c = 17;
                            tL_fileHash = null;
                        }
                        if (tL_fileHash == null) {
                            this.J0.add(pj4Var);
                            TLRPC.TL_upload_file tL_upload_file3 = pj4Var.f;
                            if (tL_upload_file3 != null) {
                                tL_upload_file3.disableFree = true;
                            } else {
                                TLRPC.TL_upload_webFile tL_upload_webFile3 = pj4Var.g;
                                if (tL_upload_webFile3 != null) {
                                    tL_upload_webFile3.disableFree = true;
                                } else {
                                    TLRPC.TL_upload_cdnFile tL_upload_cdnFile3 = pj4Var.h;
                                    if (tL_upload_cdnFile3 != null) {
                                        tL_upload_cdnFile3.disableFree = true;
                                    }
                                }
                            }
                            m(j3);
                            return true;
                        }
                    } else {
                        c = 17;
                    }
                    if (pj4Var.h != null) {
                        c2 = '\r';
                        long j4 = pj4Var.e / 16;
                        c3 = '\f';
                        byte[] bArr2 = this.w0;
                        str = " volume_id = ";
                        c4 = '\b';
                        bArr2[15] = (byte) (j4 & 255);
                        bArr2[14] = (byte) ((j4 >> 8) & 255);
                        bArr2[13] = (byte) ((j4 >> 16) & 255);
                        bArr2[12] = (byte) ((j4 >> 24) & 255);
                        Utilities.aesCtrDecryption(nativeByteBuffer.buffer, this.x0, bArr2, i, nativeByteBuffer.limit());
                    } else {
                        str = " volume_id = ";
                        c2 = '\r';
                        c3 = '\f';
                        c4 = '\b';
                    }
                    if (this.z) {
                        this.w.writeLong(pj4Var.e);
                        long j5 = limit;
                        this.w.writeLong(j5);
                        this.x += 16;
                        this.w.getChannel().write(nativeByteBuffer.buffer);
                        boolean z8 = z31.a;
                        lk4.b("save preload file part " + this.B + " offset " + pj4Var.e + " size " + limit);
                        HashMap hashMap2 = this.u;
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap();
                            this.u = hashMap2;
                        }
                        hashMap2.put(Long.valueOf(pj4Var.e), new nj4(this.x, j5));
                        this.y += limit;
                        this.x += limit;
                        if (this.H == 0) {
                            long d = d(this.E, pj4Var.e, nativeByteBuffer);
                            long j6 = this.D;
                            int i3 = this.k0;
                            if (d < j) {
                                d *= -1;
                                long j7 = j6 + i3;
                                this.D = j7;
                                if (j7 < this.c0 / 2) {
                                    long j8 = 1048576 + d;
                                    this.F = j8;
                                    this.G = j8;
                                    this.H = (byte) 1;
                                } else {
                                    this.F = 2097152L;
                                    this.G = 2097152L;
                                    this.H = (byte) 2;
                                }
                                this.D = -1L;
                            } else {
                                this.D = j6 + i3;
                            }
                            this.E = d;
                        }
                        this.w.writeLong(this.F);
                        this.w.writeLong(this.D);
                        this.w.writeLong(this.E);
                        this.x += 24;
                        long j9 = this.D;
                        z4 = j9 == j || (this.H != 0 && this.F < j) || this.y > 2097152 || j9 >= this.c0;
                        if (z4) {
                            this.w.seek(j);
                            this.w.write(1);
                        } else if (this.H != 0) {
                            this.F -= this.k0;
                        }
                        z5 = false;
                    } else {
                        long j10 = limit;
                        long j11 = this.b0 + j10;
                        this.b0 = j11;
                        long j12 = this.c0;
                        if (j12 > 0) {
                            if (j11 < j12) {
                                int i4 = this.K;
                                if (i4 > 0 && j11 >= i4) {
                                    if (this.j && this.X0 < 3) {
                                    }
                                }
                                z6 = false;
                                z = z6;
                                if (this.b0 < this.c0) {
                                    z2 = true;
                                    boolean z9 = z31.a;
                                    bArr = this.i0;
                                    if (bArr != null) {
                                        Utilities.c(nativeByteBuffer.buffer, bArr, this.j0, false, true, 0, nativeByteBuffer.limit());
                                        if (z && this.d0 != 0) {
                                            long limit2 = nativeByteBuffer.limit() - this.d0;
                                            if (limit2 > 2147483647L) {
                                                throw new RuntimeException("Out of limit" + limit2);
                                            }
                                            nativeByteBuffer.limit((int) limit2);
                                        }
                                    }
                                    if (this.o0) {
                                        long j13 = pj4Var.e / 16;
                                        byte[] bArr3 = this.u0;
                                        bArr3[15] = (byte) (j13 & 255);
                                        bArr3[14] = (byte) ((j13 >> c4) & 255);
                                        bArr3[c2] = (byte) ((j13 >> 16) & 255);
                                        bArr3[c3] = (byte) ((j13 >> 24) & 255);
                                        Utilities.aesCtrDecryption(nativeByteBuffer.buffer, this.t0, bArr3, 0, nativeByteBuffer.limit());
                                    }
                                    if (this.N != null) {
                                        this.R0.seek(pj4Var.e);
                                        lk4.b("save file part " + this.s + " offset=" + pj4Var.e + " chunk_size=" + this.k0 + " isCdn=" + this.v0);
                                    }
                                    this.R0.getChannel().write(nativeByteBuffer.buffer);
                                    ArrayList arrayList = this.N;
                                    long j14 = pj4Var.e;
                                    a(j14, j14 + j10, arrayList, true);
                                    if (this.v0) {
                                        long j15 = pj4Var.e / 131072;
                                        int size = this.Q.size();
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= size) {
                                                break;
                                            }
                                            oj4 oj4Var = (oj4) this.Q.get(i5);
                                            if (oj4Var.a > j15 || j15 > oj4Var.b) {
                                                i5++;
                                                str = str;
                                                str2 = str2;
                                                z2 = z2;
                                            } else {
                                                long j16 = j15 << c;
                                                long f = f(j16, 131072L, this.N);
                                                if (f != 0) {
                                                    if (f != 131072) {
                                                        long j17 = this.c0;
                                                        if (j17 > 0) {
                                                            if (f != j17 - j16) {
                                                            }
                                                        }
                                                    }
                                                    TLRPC.TL_fileHash tL_fileHash2 = (TLRPC.TL_fileHash) this.r0.get(Long.valueOf(j16));
                                                    RandomAccessFile randomAccessFile2 = this.D0;
                                                    if (randomAccessFile2 == null) {
                                                        this.E0 = new byte[131072];
                                                        z3 = z2;
                                                        randomAccessFile2 = new RandomAccessFile(this.K0, "r");
                                                        this.D0 = randomAccessFile2;
                                                    } else {
                                                        z3 = z2;
                                                    }
                                                    randomAccessFile2.seek(j16);
                                                    boolean z10 = z31.a;
                                                    if (f > 2147483647L) {
                                                        throw new RuntimeException("!!!");
                                                    }
                                                    this.D0.readFully(this.E0, 0, (int) f);
                                                    if (this.o0) {
                                                        long j18 = j16 / 16;
                                                        byte[] bArr4 = this.u0;
                                                        bArr4[15] = (byte) (j18 & 255);
                                                        bArr4[14] = (byte) ((j18 >> c4) & 255);
                                                        bArr4[c2] = (byte) ((j18 >> 16) & 255);
                                                        bArr4[c3] = (byte) ((j18 >> 24) & 255);
                                                        Utilities.aesCtrDecryptionByteArray(this.E0, this.t0, bArr4, 0, f, 0);
                                                        j2 = f;
                                                    } else {
                                                        j2 = f;
                                                    }
                                                    if (!Arrays.equals(Utilities.o(j2, this.E0), tL_fileHash2.hash)) {
                                                        if (z31.a) {
                                                            if (this.W != null) {
                                                                lk4.d("invalid cdn hash " + this.W + " id = " + this.W.id + " local_id = " + this.W.local_id + " access_hash = " + this.W.access_hash + str + this.W.volume_id + str2 + this.W.secret);
                                                            } else if (this.X != null) {
                                                                lk4.d("invalid cdn hash  " + this.X + " id = " + this.s);
                                                            }
                                                        }
                                                        h(0, false);
                                                        this.K0.delete();
                                                        return false;
                                                    }
                                                    this.r0.remove(Long.valueOf(j16));
                                                    a(j15, j15 + 1, this.Q, false);
                                                }
                                            }
                                        }
                                    }
                                    z3 = z2;
                                    randomAccessFile = this.S0;
                                    if (randomAccessFile != null) {
                                        randomAccessFile.seek(0L);
                                        this.S0.write(this.j0);
                                    }
                                    if (this.c0 > 0 && this.Z == 1) {
                                        if (this.N != null) {
                                            this.O = new ArrayList(this.N);
                                        }
                                        this.h0.a(this, this.b0, this.c0);
                                    }
                                    z4 = z;
                                    z5 = z3;
                                }
                            }
                            z6 = true;
                            z = z6;
                            if (this.b0 < this.c0) {
                            }
                        } else {
                            int i6 = this.k0;
                            z = (limit == i6 && j12 != j11 && j11 % ((long) i6) == 0) ? false : true;
                        }
                        z2 = false;
                        boolean z92 = z31.a;
                        bArr = this.i0;
                        if (bArr != null) {
                        }
                        if (this.o0) {
                        }
                        if (this.N != null) {
                        }
                        this.R0.getChannel().write(nativeByteBuffer.buffer);
                        ArrayList arrayList2 = this.N;
                        long j142 = pj4Var.e;
                        a(j142, j142 + j10, arrayList2, true);
                        if (this.v0) {
                        }
                        z3 = z2;
                        randomAccessFile = this.S0;
                        if (randomAccessFile != null) {
                        }
                        if (this.c0 > 0) {
                            if (this.N != null) {
                            }
                            this.h0.a(this, this.b0, this.c0);
                        }
                        z4 = z;
                        z5 = z3;
                    }
                    for (int i7 = 0; i7 < this.J0.size(); i7++) {
                        pj4 pj4Var2 = (pj4) this.J0.get(i7);
                        if (this.N != null || this.b0 == pj4Var2.e) {
                            this.J0.remove(i7);
                            if (!k(pj4Var2, null)) {
                                TLRPC.TL_upload_file tL_upload_file4 = pj4Var2.f;
                                if (tL_upload_file4 != null) {
                                    tL_upload_file4.disableFree = false;
                                    tL_upload_file4.freeResources();
                                } else {
                                    TLRPC.TL_upload_webFile tL_upload_webFile4 = pj4Var2.g;
                                    if (tL_upload_webFile4 != null) {
                                        tL_upload_webFile4.disableFree = false;
                                        tL_upload_webFile4.freeResources();
                                    } else {
                                        TLRPC.TL_upload_cdnFile tL_upload_cdnFile4 = pj4Var2.h;
                                        if (tL_upload_cdnFile4 != null) {
                                            tL_upload_cdnFile4.disableFree = false;
                                            tL_upload_cdnFile4.freeResources();
                                        }
                                    }
                                }
                            }
                            if (!z4) {
                                i(0, true, z5);
                                return false;
                            }
                            if (this.Z != 4 && this.Z != 5) {
                                q(pj4Var.d);
                                return false;
                            }
                        }
                    }
                    if (!z4) {
                    }
                }
                i(r15, true, r15);
                return r15;
            } catch (Exception e) {
                lk4.g(e, ((e instanceof FileNotFoundException) || (e instanceof EOFException) || an.H1(e)) ? false : true);
                if (an.H1(e)) {
                    h(-1, false);
                } else if (an.I1(e)) {
                    pwa.h(this.M0);
                    h(-1, true);
                } else {
                    h(0, false);
                }
            }
        } else {
            if (tL_error.text.contains("LIMIT_INVALID") && !pj4Var.i) {
                Runnable runnable = pj4Var.l;
                if (runnable != null) {
                    runnable.run();
                }
                ArrayList arrayList3 = this.P;
                long j19 = pj4Var.e;
                l(j19, pj4Var.c + j19, arrayList3);
                if (!this.e) {
                    this.e = true;
                    this.k0 = 32768;
                    this.l0 = 4;
                }
                q(pj4Var.d);
                return false;
            }
            boolean contains = tL_error.text.contains("FILE_MIGRATE_");
            String str3 = tL_error.text;
            if (!contains) {
                if (str3.contains("OFFSET_INVALID")) {
                    if (this.b0 % this.k0 != 0) {
                        h(0, false);
                        return false;
                    }
                    try {
                        i(0, true, false);
                        return false;
                    } catch (Exception e2) {
                        lk4.f(e2);
                        h(0, false);
                        return false;
                    }
                }
                if (tL_error.text.contains("RETRY_LIMIT")) {
                    h(2, false);
                    return false;
                }
                if (z31.a) {
                    TLRPC.InputFileLocation inputFileLocation = this.W;
                    if (inputFileLocation != null) {
                        boolean z11 = inputFileLocation instanceof TLRPC.TL_inputPeerPhotoFileLocation;
                        String str4 = tL_error.text;
                        if (z11) {
                            lk4.d(str4 + " " + this.W + " peer_did = " + cm3.m(((TLRPC.TL_inputPeerPhotoFileLocation) this.W).peer) + " peer_access_hash=" + ((TLRPC.TL_inputPeerPhotoFileLocation) this.W).peer.access_hash + " photo_id=" + ((TLRPC.TL_inputPeerPhotoFileLocation) this.W).photo_id + " big=" + ((TLRPC.TL_inputPeerPhotoFileLocation) this.W).big);
                        } else {
                            lk4.d(str4 + " " + this.W + " id = " + this.W.id + " local_id = " + this.W.local_id + " access_hash = " + this.W.access_hash + " volume_id = " + this.W.volume_id + str2 + this.W.secret);
                        }
                    } else if (this.X != null) {
                        lk4.d(tL_error.text + " " + this.X + " id = " + this.s);
                    }
                }
                h(0, false);
                return false;
            }
            Scanner scanner = new Scanner(str3.replace("FILE_MIGRATE_", ""));
            scanner.useDelimiter("");
            try {
                num = Integer.valueOf(scanner.nextInt());
            } catch (Exception unused) {
                num = null;
            }
            if (num == null) {
                h(0, false);
            } else {
                this.U = num.intValue();
                this.b0 = 0L;
                this.R = 0L;
                q(pj4Var.d);
            }
        }
        return false;
    }

    public final void m(long j) {
        if (this.F0) {
            return;
        }
        this.F0 = true;
        bid bidVar = new bid();
        bidVar.file_token = this.y0;
        bidVar.offset = j;
        ConnectionsManager.getInstance(this.S).sendRequest(bidVar, new sg(this, (byte) 25), null, null, 0, this.U, 1, true);
    }

    public final void n(pj4 pj4Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (this.B0) {
            return;
        }
        c(null, false, false);
        this.B0 = true;
        this.C0 = true;
        Object obj = this.q0;
        if (obj instanceof hh7) {
            hh7 hh7Var = (hh7) obj;
            if (hh7Var.i1() < 0 && (message = hh7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null) {
                this.q0 = webPage;
                this.j = false;
            }
        }
        if (z31.a) {
            lk4.b("debug_loading: " + this.M0.getName() + " file reference expired ");
        }
        il4.n(this.S).u(new Object[]{this.W, this, pj4Var}, this.q0);
    }

    public final void o(boolean z) {
        if (this.z != z) {
            if (!z || this.c0 > 2097152) {
                lk4.d("setIsPreloadVideoOperation " + z + " file=" + this.s);
                if (z || !this.z) {
                    this.z = z;
                    return;
                }
                if (this.Z != 3) {
                    if (this.Z == 1) {
                        Utilities.d.b(new lj4(this, z, (byte) 2));
                        return;
                    } else {
                        this.z = z;
                        return;
                    }
                }
                this.z = z;
                if (this.k0 != 0 && !this.e && !this.j && !this.s0) {
                    r();
                }
                this.Z = (byte) 0;
                this.A = false;
                p();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0386, code lost:
    
        if (r9 != r33.M0.length()) goto L127;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0621 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0899 A[Catch: Exception -> 0x089f, TRY_LEAVE, TryCatch #10 {Exception -> 0x089f, blocks: (B:273:0x0888, B:275:0x0899), top: B:272:0x0888 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0431  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        long j;
        String q;
        String str;
        String str2;
        String str3;
        String q2;
        String q3;
        String k;
        String q4;
        String str4;
        String str5;
        String str6;
        Object obj;
        File file;
        boolean exists;
        int i;
        int i2;
        boolean z;
        boolean[] zArr;
        boolean z2;
        boolean[] zArr2;
        String str7;
        long j2;
        ArrayList arrayList;
        ek4 ek4Var;
        int i3;
        boolean z3;
        long j3;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        String str8;
        final rj4 rj4Var = this.b;
        final long j4 = this.d;
        final boolean z4 = this.c;
        this.e1 = System.currentTimeMillis();
        s();
        if (this.k0 == 0) {
            if (this.e) {
                if (z31.a) {
                    lk4.b("debug_loading: restart with small chunk");
                }
                this.k0 = 32768;
                this.l0 = 4;
            } else if (this.j) {
                this.k0 = this.o;
                this.l0 = this.q;
            } else if (this.s0) {
                this.k0 = 131072;
                this.l0 = 4;
            } else {
                boolean z5 = this.c0 >= 10485760;
                this.k0 = z5 ? this.o : 32768;
                this.l0 = z5 ? this.q : this.p;
                r();
            }
        }
        final boolean z6 = this.Z != 0;
        this.a0 = false;
        if (rj4Var != null) {
            Utilities.d.b(new Runnable() { // from class: mj4
                @Override // java.lang.Runnable
                public final void run() {
                    qj4 qj4Var = qj4.this;
                    boolean z7 = z4;
                    long j5 = j4;
                    rj4 rj4Var2 = rj4Var;
                    boolean z8 = z6;
                    if (qj4Var.n == null) {
                        qj4Var.n = new ArrayList();
                    }
                    long j6 = qj4Var.k0;
                    if (z7) {
                        long j7 = (j5 / j6) * j6;
                        pj4 pj4Var = qj4Var.g0;
                        if (pj4Var != null && pj4Var.e != j7) {
                            int i4 = pj4Var.a;
                            qj4Var.H0.remove(pj4Var);
                            an.h3(new ij4(qj4Var, i4, (byte) 2));
                            long j8 = qj4Var.R;
                            long j9 = qj4Var.k0;
                            qj4Var.R = j8 - j9;
                            ArrayList arrayList2 = qj4Var.P;
                            long j10 = qj4Var.g0.e;
                            qj4.l(j10, j9 + j10, arrayList2);
                            if (qj4Var.g0.a != 0) {
                                ConnectionsManager.getInstance(qj4Var.S).cancelRequest(qj4Var.g0.a, true);
                                qj4Var.m0--;
                            }
                            boolean z9 = z31.a;
                            g09.r(qj4Var.g0.e, new StringBuilder("frame get cancel request at offset "));
                            pj4Var = null;
                            qj4Var.g0 = null;
                        }
                        if (pj4Var == null) {
                            qj4Var.f0 = j7;
                        }
                    } else {
                        qj4Var.e0 = (j5 / j6) * j6;
                    }
                    if (!qj4Var.n.contains(rj4Var2)) {
                        qj4Var.n.add(rj4Var2);
                        lk4.d("FileLoadOperation " + qj4Var.s + " start, adding stream " + rj4Var2);
                    }
                    if (!qj4Var.n.isEmpty()) {
                        Utilities.d.a(qj4Var.g1);
                    }
                    if (z8) {
                        if (qj4Var.u != null) {
                            if (qj4Var.f(qj4Var.e0, 1L, qj4Var.N) == 0 && qj4Var.u.get(Long.valueOf(qj4Var.e0)) != null) {
                                qj4Var.L = true;
                            }
                        }
                        qj4Var.q(-1);
                        qj4Var.L = false;
                    }
                    if (qj4Var.N != null) {
                        qj4Var.g();
                    }
                }
            });
        } else if (z6) {
            Utilities.d.b(new gj4(this, (byte) 6));
        }
        if (z6) {
            return;
        }
        if (this.W == null && this.X == null) {
            boolean z7 = z31.a;
            lk4.b("loadOperation: no location, failing");
            h(0, true);
            return;
        }
        long j5 = this.k0;
        this.e0 = (j4 / j5) * j5;
        if (this.p0) {
            long j6 = this.c0;
            if (j6 > 0 && j6 > j5) {
                this.N = new ArrayList();
                this.P = new ArrayList();
            }
        }
        if (this.X != null) {
            String a = Utilities.a(this.Y.a);
            if (this.o0) {
                q3 = jl4.q(a, ".temp.enc");
                StringBuilder sb = new StringBuilder();
                sb.append(a);
                sb.append(".");
                str8 = w50.k(sb, this.Q0, ".enc");
                if (this.i0 != null) {
                    q4 = jl4.q(a, "_64.iv.enc");
                    str5 = str8;
                    j = 0;
                }
                q4 = null;
                str5 = str8;
                j = 0;
            } else {
                String q5 = jl4.q(a, ".temp");
                String str9 = a + "." + this.Q0;
                if (this.i0 != null) {
                    q4 = jl4.q(a, "_64.iv");
                    q3 = q5;
                    str8 = str9;
                    str5 = str8;
                    j = 0;
                } else {
                    q3 = q5;
                    str8 = str9;
                    q4 = null;
                    str5 = str8;
                    j = 0;
                }
            }
            this.H0 = new ArrayList(this.l0);
            this.I0 = new ArrayList();
            this.J0 = new ArrayList(this.l0 - 1);
            this.Z = (byte) 1;
            obj = this.q0;
            if (!(obj instanceof TLRPC.TL_theme)) {
                file = new File(a.h(), cz6.q(new StringBuilder("remote"), ((TLRPC.TL_theme) obj).id, ".attheme"));
                this.M0 = file;
            } else if (this.o0) {
                file = new File(this.U0, str5);
                this.M0 = file;
            } else {
                file = new File(this.U0, this.t);
                this.M0 = file;
            }
            exists = file.exists();
            this.P0 = exists;
            if (exists) {
                if (!(this.q0 instanceof TLRPC.TL_theme)) {
                    long j7 = this.c0;
                    if (j7 != j) {
                        if (!this.b1) {
                        }
                    }
                }
                ek4 ek4Var2 = this.h0;
                final String file2 = this.M0.toString();
                final tk4 tk4Var = ek4Var2.e.d;
                tk4Var.getClass();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final boolean[] zArr3 = {false};
                final byte b = 0;
                tk4Var.i(new Runnable() { // from class: pk4
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
                    
                        if (r1 == null) goto L9;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
                    
                        if (r1 == null) goto L29;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        byte b2 = b;
                        SQLiteCursor sQLiteCursor = null;
                        CountDownLatch countDownLatch2 = countDownLatch;
                        boolean[] zArr4 = zArr3;
                        String str10 = file2;
                        tk4 tk4Var2 = tk4Var;
                        switch (b2) {
                            case 0:
                                tk4Var2.c();
                                try {
                                    try {
                                        sQLiteCursor = tk4Var2.c.queryFinalized("SELECT flags FROM paths WHERE path = ?", str10);
                                        if (sQLiteCursor.next()) {
                                            zArr4[0] = (sQLiteCursor.intValue(0) & 1) != 0;
                                        }
                                    } finally {
                                    }
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    break;
                                }
                                sQLiteCursor.dispose();
                                countDownLatch2.countDown();
                                return;
                            default:
                                tk4Var2.c();
                                try {
                                    try {
                                        sQLiteCursor = tk4Var2.c.queryFinalized("SELECT document_id FROM paths WHERE path = ?", str10);
                                        if (sQLiteCursor.next()) {
                                            zArr4[0] = true;
                                        }
                                    } catch (Exception e2) {
                                        lk4.g(e2, true);
                                        break;
                                    }
                                    sQLiteCursor.dispose();
                                    countDownLatch2.countDown();
                                    return;
                                } finally {
                                }
                        }
                    }
                });
                try {
                    countDownLatch.await();
                } catch (InterruptedException e) {
                    lk4.g(e, true);
                }
                if (!zArr3[0]) {
                    if (z31.a) {
                        lk4.b("debug_loading: delete existing file cause file size mismatch " + this.M0.getName() + " totalSize=" + this.c0 + " existingFileSize=" + this.M0.length());
                    }
                    ek4 ek4Var3 = this.h0;
                    final String file3 = this.M0.toString();
                    final tk4 tk4Var2 = ek4Var3.e.d;
                    tk4Var2.getClass();
                    final CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    final boolean[] zArr4 = {false};
                    final byte b2 = 1;
                    tk4Var2.i(new Runnable() { // from class: pk4
                        /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
                        
                            if (r1 == null) goto L9;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
                        
                            if (r1 == null) goto L29;
                         */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            byte b22 = b2;
                            SQLiteCursor sQLiteCursor = null;
                            CountDownLatch countDownLatch22 = countDownLatch2;
                            boolean[] zArr42 = zArr4;
                            String str10 = file3;
                            tk4 tk4Var22 = tk4Var2;
                            switch (b22) {
                                case 0:
                                    tk4Var22.c();
                                    try {
                                        try {
                                            sQLiteCursor = tk4Var22.c.queryFinalized("SELECT flags FROM paths WHERE path = ?", str10);
                                            if (sQLiteCursor.next()) {
                                                zArr42[0] = (sQLiteCursor.intValue(0) & 1) != 0;
                                            }
                                        } finally {
                                        }
                                    } catch (Exception e2) {
                                        lk4.g(e2, true);
                                        break;
                                    }
                                    sQLiteCursor.dispose();
                                    countDownLatch22.countDown();
                                    return;
                                default:
                                    tk4Var22.c();
                                    try {
                                        try {
                                            sQLiteCursor = tk4Var22.c.queryFinalized("SELECT document_id FROM paths WHERE path = ?", str10);
                                            if (sQLiteCursor.next()) {
                                                zArr42[0] = true;
                                            }
                                        } catch (Exception e22) {
                                            lk4.g(e22, true);
                                            break;
                                        }
                                        sQLiteCursor.dispose();
                                        countDownLatch22.countDown();
                                        return;
                                    } finally {
                                    }
                            }
                        }
                    });
                    try {
                        countDownLatch2.await();
                    } catch (InterruptedException e2) {
                        lk4.g(e2, true);
                    }
                    if (!zArr4[0]) {
                        this.M0.delete();
                    }
                    exists = false;
                }
            }
            if (!exists) {
                this.T = true;
                try {
                    i(1, false, false);
                    xz xzVar = this.d1;
                    if (xzVar != null) {
                        ek4 ek4Var4 = this.h0;
                        File file4 = this.M0;
                        tk4 tk4Var3 = ek4Var4.e.d;
                        long j8 = xzVar.b;
                        int i4 = xzVar.c;
                        byte b3 = xzVar.d;
                        String file5 = file4 != null ? file4.toString() : null;
                        tk4Var3.getClass();
                        tk4Var3.i(new qk4(tk4Var3, j8, i4, b3, file5, 0));
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    lk4.g(e3, false);
                    if (an.H1(e3)) {
                        LaunchActivity.E(1);
                        i = -1;
                        h(-1, true);
                    } else {
                        i = -1;
                    }
                    if (!an.I1(e3)) {
                        h(0, true);
                        return;
                    } else {
                        pwa.h(this.M0);
                        h(i, true);
                        return;
                    }
                }
            }
            this.K0 = new File(this.V0, str6);
            if (this.b1) {
                this.L0 = new File(this.V0, str6.concat(".gz"));
            }
            if (this.o0) {
                File file6 = new File(a.b.getCacheDir(), str5.concat(".key"));
                try {
                    randomAccessFile2 = new RandomAccessFile(file6, "rws");
                    long length = file6.length();
                    byte[] bArr = new byte[32];
                    this.t0 = bArr;
                    this.u0 = new byte[16];
                    if (length <= j || length % 48 != j) {
                        SecureRandom secureRandom = Utilities.b;
                        secureRandom.nextBytes(bArr);
                        secureRandom.nextBytes(this.u0);
                        randomAccessFile2.write(this.t0);
                        randomAccessFile2.write(this.u0);
                        z = true;
                    } else {
                        randomAccessFile2.read(bArr, 0, 32);
                        randomAccessFile2.read(this.u0, 0, 16);
                        z = false;
                    }
                } catch (Exception e4) {
                    e = e4;
                    z = false;
                }
                try {
                    try {
                        randomAccessFile2.getChannel().close();
                    } catch (Exception e5) {
                        lk4.g(e5, true);
                    }
                    randomAccessFile2.close();
                    i2 = 1;
                } catch (Exception e6) {
                    e = e6;
                    i2 = 1;
                    if (an.H1(e)) {
                        LaunchActivity.E(1);
                        lk4.g(e, false);
                    } else if (an.I1(e)) {
                        pwa.h(this.M0);
                        lk4.g(e, false);
                    } else {
                        lk4.g(e, true);
                    }
                    zArr = new boolean[i2];
                    zArr[0] = false;
                    if (this.C) {
                    }
                    z2 = z;
                    zArr2 = zArr;
                    str7 = str4;
                    j2 = 2;
                    if (str7 != null) {
                    }
                    if (this.Y0 != null) {
                    }
                    if (this.K0.exists()) {
                    }
                    arrayList = this.N;
                    if (arrayList != null) {
                    }
                    if (z31.a) {
                    }
                    if (str2 != null) {
                    }
                    if (!this.z) {
                    }
                    ek4Var = this.h0;
                    if (ek4Var != null) {
                    }
                    RandomAccessFile randomAccessFile3 = new RandomAccessFile(this.K0, "rws");
                    this.R0 = randomAccessFile3;
                    j3 = this.b0;
                    if (j3 != 0) {
                    }
                    z3 = true;
                    i3 = 0;
                    if (this.R0 != null) {
                    }
                }
            } else {
                i2 = 1;
                z = false;
            }
            zArr = new boolean[i2];
            zArr[0] = false;
            if (this.C || q2 == null) {
                z2 = z;
                zArr2 = zArr;
                str7 = str4;
                j2 = 2;
            } else {
                this.B = new File(this.V0, q2);
                try {
                    RandomAccessFile randomAccessFile4 = new RandomAccessFile(this.B, "rws");
                    this.w = randomAccessFile4;
                    long length2 = randomAccessFile4.length();
                    this.x = 1;
                    if (length2 > 1) {
                        zArr[0] = this.w.readByte() != 0;
                        long j9 = 1;
                        while (j9 < length2) {
                            if (length2 - j9 < 8) {
                                break;
                            }
                            long readLong = this.w.readLong();
                            if (length2 - (j9 + 8) < 8 || readLong < j) {
                                break;
                            }
                            j2 = 2;
                            try {
                                if (readLong <= this.c0) {
                                    long readLong2 = this.w.readLong();
                                    long j10 = j9 + 16;
                                    if (length2 - j10 >= readLong2) {
                                        zArr2 = zArr;
                                        if (readLong2 <= this.k0) {
                                            try {
                                                nj4 nj4Var = new nj4(j10, readLong2);
                                                long j11 = j10 + readLong2;
                                                this.w.seek(j11);
                                                if (length2 - j11 >= 24) {
                                                    long readLong3 = this.w.readLong();
                                                    this.F = readLong3;
                                                    if (readLong3 != j) {
                                                        z2 = z;
                                                        try {
                                                            str7 = str4;
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            str7 = str4;
                                                            lk4.g(e, false);
                                                            if (!this.z) {
                                                                this.B = null;
                                                                try {
                                                                    randomAccessFile = this.w;
                                                                    if (randomAccessFile != null) {
                                                                    }
                                                                } catch (Exception e8) {
                                                                    lk4.g(e8, true);
                                                                }
                                                            }
                                                            if (str7 != null) {
                                                            }
                                                            if (this.Y0 != null) {
                                                            }
                                                            if (this.K0.exists()) {
                                                            }
                                                            arrayList = this.N;
                                                            if (arrayList != null) {
                                                            }
                                                            if (z31.a) {
                                                            }
                                                            if (str2 != null) {
                                                            }
                                                            if (!this.z) {
                                                                this.O = new ArrayList(this.N);
                                                            }
                                                            ek4Var = this.h0;
                                                            if (ek4Var != null) {
                                                            }
                                                            RandomAccessFile randomAccessFile32 = new RandomAccessFile(this.K0, "rws");
                                                            this.R0 = randomAccessFile32;
                                                            j3 = this.b0;
                                                            if (j3 != 0) {
                                                            }
                                                            z3 = true;
                                                            i3 = 0;
                                                            if (this.R0 != null) {
                                                            }
                                                        }
                                                        try {
                                                            this.H = this.D > this.c0 / 2 ? (byte) 2 : (byte) 1;
                                                            this.G = readLong3;
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            lk4.g(e, false);
                                                            if (!this.z) {
                                                            }
                                                            if (str7 != null) {
                                                            }
                                                            if (this.Y0 != null) {
                                                            }
                                                            if (this.K0.exists()) {
                                                            }
                                                            arrayList = this.N;
                                                            if (arrayList != null) {
                                                            }
                                                            if (z31.a) {
                                                            }
                                                            if (str2 != null) {
                                                            }
                                                            if (!this.z) {
                                                            }
                                                            ek4Var = this.h0;
                                                            if (ek4Var != null) {
                                                            }
                                                            RandomAccessFile randomAccessFile322 = new RandomAccessFile(this.K0, "rws");
                                                            this.R0 = randomAccessFile322;
                                                            j3 = this.b0;
                                                            if (j3 != 0) {
                                                            }
                                                            z3 = true;
                                                            i3 = 0;
                                                            if (this.R0 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        z2 = z;
                                                        str7 = str4;
                                                    }
                                                    this.D = this.w.readLong();
                                                    this.E = this.w.readLong();
                                                    j9 = j11 + 24;
                                                    if (this.u == null) {
                                                        this.u = new HashMap();
                                                    }
                                                    if (this.v == null) {
                                                        this.v = new HashMap();
                                                    }
                                                    this.u.put(Long.valueOf(readLong), nj4Var);
                                                    this.v.put(Long.valueOf(readLong), 1);
                                                    this.y = (int) (this.y + readLong2);
                                                    this.x = (int) (readLong2 + 36 + this.x);
                                                    z = z2;
                                                    zArr = zArr2;
                                                    str4 = str7;
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                                z2 = z;
                                            }
                                        }
                                        z2 = z;
                                        str7 = str4;
                                        break;
                                    }
                                }
                                z2 = z;
                                zArr2 = zArr;
                                str7 = str4;
                                break;
                            } catch (Exception e11) {
                                e = e11;
                                z2 = z;
                                zArr2 = zArr;
                            }
                        }
                    }
                    z2 = z;
                    zArr2 = zArr;
                    str7 = str4;
                    j2 = 2;
                    this.w.seek(this.x);
                } catch (Exception e12) {
                    e = e12;
                    z2 = z;
                    zArr2 = zArr;
                    str7 = str4;
                    j2 = 2;
                }
                if (!this.z && this.u == null) {
                    this.B = null;
                    randomAccessFile = this.w;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.getChannel().close();
                        } catch (Exception e13) {
                            lk4.g(e13, true);
                        }
                        this.w.close();
                        this.w = null;
                    }
                }
            }
            if (str7 != null) {
                this.O0 = new File(this.V0, str7);
                if (!this.K0.exists()) {
                    this.O0.delete();
                }
                try {
                    RandomAccessFile randomAccessFile5 = new RandomAccessFile(this.O0, "rws");
                    this.T0 = randomAccessFile5;
                    long length3 = randomAccessFile5.length();
                    if (length3 % 8 == 4) {
                        int readInt = this.T0.readInt();
                        if (readInt <= (length3 - 4) / j2) {
                            for (int i5 = 0; i5 < readInt; i5++) {
                                long readLong4 = this.T0.readLong();
                                long readLong5 = this.T0.readLong();
                                this.N.add(new oj4(readLong4, readLong5));
                                this.P.add(new oj4(readLong4, readLong5));
                            }
                        }
                    }
                } catch (Exception e14) {
                    Typeface typeface = an.a;
                    lk4.g(e14, !((e14 instanceof FileNotFoundException) || (e14 instanceof EOFException)));
                }
            }
            if (this.Y0 != null) {
                tk4 tk4Var4 = gk4.I(this.S).d;
                File file7 = this.O0;
                sk4 sk4Var = this.Y0;
                tk4Var4.getClass();
                byte b4 = 28;
                if (file7 != null && sk4Var != null) {
                    tk4Var4.i(new o33(tk4Var4, file7, sk4Var, b4));
                }
                tk4 tk4Var5 = gk4.I(this.S).d;
                File file8 = this.K0;
                sk4 sk4Var2 = this.Y0;
                tk4Var5.getClass();
                if (file8 != null && sk4Var2 != null) {
                    tk4Var5.i(new o33(tk4Var5, file8, sk4Var2, b4));
                }
            }
            if (this.K0.exists()) {
                ArrayList arrayList2 = this.N;
                if (arrayList2 != null && arrayList2.isEmpty()) {
                    this.N.add(new oj4(0L, this.c0));
                    this.P.add(new oj4(0L, this.c0));
                }
            } else {
                File file9 = this.K0;
                if (z2) {
                    file9.delete();
                } else {
                    long length4 = file9.length();
                    if (str2 == null || length4 % this.k0 == j) {
                        long j12 = j;
                        long length5 = this.K0.length();
                        int i6 = this.k0;
                        long j13 = i6;
                        long j14 = length5 / j13;
                        if ((length5 ^ j13) < j12 && j13 * j14 != length5) {
                            j14--;
                        }
                        long j15 = j14 * i6;
                        this.b0 = j15;
                        this.R = j15;
                    } else {
                        this.R = j;
                    }
                    ArrayList arrayList3 = this.N;
                    if (arrayList3 != null && arrayList3.isEmpty()) {
                        this.N.add(new oj4(this.b0, this.c0));
                        this.P.add(new oj4(this.b0, this.c0));
                    }
                }
            }
            arrayList = this.N;
            if (arrayList != null) {
                this.b0 = this.c0;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    oj4 oj4Var = (oj4) this.N.get(i7);
                    this.b0 -= oj4Var.b - oj4Var.a;
                }
                this.R = this.b0;
            }
            if (z31.a) {
                boolean z8 = this.z;
                File file10 = this.K0;
                if (z8) {
                    lk4.b("start preloading file to temp = " + file10);
                } else {
                    StringBuilder sb2 = new StringBuilder("start loading file to temp = ");
                    sb2.append(file10);
                    sb2.append(" final = ");
                    sb2.append(this.M0);
                    sb2.append(" priority");
                    w50.q(this.X0, sb2);
                }
            }
            if (str2 != null) {
                this.N0 = new File(this.V0, str2);
                try {
                    this.S0 = new RandomAccessFile(this.N0, "rws");
                    if (this.b0 != 0 && !z2) {
                        long length6 = this.N0.length();
                        if (length6 <= 0 || length6 % 64 != 0) {
                            this.b0 = 0L;
                            this.R = 0L;
                        } else {
                            this.S0.read(this.j0, 0, 64);
                        }
                    }
                } catch (Exception e15) {
                    this.b0 = 0L;
                    this.R = 0L;
                    if (an.H1(e15)) {
                        LaunchActivity.E(1);
                        lk4.g(e15, false);
                    } else if (an.I1(e15)) {
                        pwa.h(this.M0);
                        lk4.g(e15, false);
                    } else {
                        lk4.g(e15, true);
                    }
                }
            }
            if (!this.z && this.b0 != 0 && this.c0 > 0 && this.N != null) {
                this.O = new ArrayList(this.N);
            }
            ek4Var = this.h0;
            if (ek4Var != null) {
                long j16 = this.b0;
                long j17 = this.c0;
                if (j16 != j17 && j17 > 0) {
                    ek4Var.a(this, j16, j17);
                }
            }
            try {
                RandomAccessFile randomAccessFile3222 = new RandomAccessFile(this.K0, "rws");
                this.R0 = randomAccessFile3222;
                j3 = this.b0;
                if (j3 != 0) {
                    randomAccessFile3222.seek(j3);
                }
                z3 = true;
                i3 = 0;
            } catch (Exception e16) {
                i3 = 0;
                lk4.g(e16, false);
                z3 = true;
                if (an.H1(e16)) {
                    LaunchActivity.E(1);
                    h(-1, true);
                    return;
                } else if (an.I1(e16)) {
                    pwa.h(this.M0);
                    lk4.g(e16, false);
                    h(-1, true);
                    return;
                }
            }
            if (this.R0 != null) {
                h(i3, z3);
                return;
            } else {
                this.T = z3;
                Utilities.d.b(new d34(this, zArr2, (byte) 20));
                return;
            }
        }
        TLRPC.InputFileLocation inputFileLocation = this.W;
        long j18 = inputFileLocation.volume_id;
        j = 0;
        if (j18 == 0 || inputFileLocation.local_id == 0) {
            int i8 = this.U;
            if (i8 == 0 || inputFileLocation.id == 0) {
                h(0, true);
                return;
            }
            if (this.o0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i8);
                sb3.append("_");
                q3 = cz6.q(sb3, this.W.id, ".temp.enc");
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.U);
                sb4.append("_");
                sb4.append(this.W.id);
                k = w50.k(sb4, this.Q0, ".enc");
                if (this.i0 != null) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this.U);
                    sb5.append("_");
                    q4 = cz6.q(sb5, this.W.id, "_64.iv.enc");
                    str5 = k;
                }
                str5 = k;
                q2 = null;
                str4 = null;
                str6 = q3;
                str2 = null;
                this.H0 = new ArrayList(this.l0);
                this.I0 = new ArrayList();
                this.J0 = new ArrayList(this.l0 - 1);
                this.Z = (byte) 1;
                obj = this.q0;
                if (!(obj instanceof TLRPC.TL_theme)) {
                }
                exists = file.exists();
                this.P0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i8);
                sb6.append("_");
                q = cz6.q(sb6, this.W.id, ".temp");
                str = this.U + "_" + this.W.id + this.Q0;
                if (this.i0 != null) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(this.U);
                    sb7.append("_");
                    str2 = cz6.q(sb7, this.W.id, "_64.iv");
                } else {
                    str2 = null;
                }
                if (this.N != null) {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(this.U);
                    sb8.append("_");
                    str3 = cz6.q(sb8, this.W.id, "_64.pt");
                } else {
                    str3 = null;
                }
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.U);
                sb9.append("_");
                q2 = cz6.q(sb9, this.W.id, "_64.preload");
                str4 = str3;
                str5 = str;
                str6 = q;
                this.H0 = new ArrayList(this.l0);
                this.I0 = new ArrayList();
                this.J0 = new ArrayList(this.l0 - 1);
                this.Z = (byte) 1;
                obj = this.q0;
                if (!(obj instanceof TLRPC.TL_theme)) {
                }
                exists = file.exists();
                this.P0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            }
        } else {
            int i9 = this.U;
            if (i9 == Integer.MIN_VALUE || j18 == -2147483648L || i9 == 0) {
                h(0, true);
                return;
            }
            boolean z9 = this.o0;
            long j19 = inputFileLocation.volume_id;
            if (z9) {
                StringBuilder sb10 = new StringBuilder();
                sb10.append(j19);
                sb10.append("_");
                q3 = uwb.j(sb10, this.W.local_id, ".temp.enc");
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.W.volume_id);
                sb11.append("_");
                sb11.append(this.W.local_id);
                sb11.append(".");
                k = w50.k(sb11, this.Q0, ".enc");
                if (this.i0 != null) {
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(this.W.volume_id);
                    sb12.append("_");
                    q4 = uwb.j(sb12, this.W.local_id, "_64.iv.enc");
                    str5 = k;
                }
                str5 = k;
                q2 = null;
                str4 = null;
                str6 = q3;
                str2 = null;
                this.H0 = new ArrayList(this.l0);
                this.I0 = new ArrayList();
                this.J0 = new ArrayList(this.l0 - 1);
                this.Z = (byte) 1;
                obj = this.q0;
                if (!(obj instanceof TLRPC.TL_theme)) {
                }
                exists = file.exists();
                this.P0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            } else {
                StringBuilder sb13 = new StringBuilder();
                sb13.append(j19);
                sb13.append("_");
                q = uwb.j(sb13, this.W.local_id, ".temp");
                str = this.W.volume_id + "_" + this.W.local_id + "." + this.Q0;
                if (this.i0 != null) {
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append(this.W.volume_id);
                    sb14.append("_");
                    str2 = uwb.j(sb14, this.W.local_id, "_64.iv");
                } else {
                    str2 = null;
                }
                if (this.N != null) {
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(this.W.volume_id);
                    sb15.append("_");
                    str3 = uwb.j(sb15, this.W.local_id, "_64.pt");
                } else {
                    str3 = null;
                }
                StringBuilder sb16 = new StringBuilder();
                sb16.append(this.W.volume_id);
                sb16.append("_");
                q2 = uwb.j(sb16, this.W.local_id, "_64.preload");
                str4 = str3;
                str5 = str;
                str6 = q;
                this.H0 = new ArrayList(this.l0);
                this.I0 = new ArrayList();
                this.J0 = new ArrayList(this.l0 - 1);
                this.Z = (byte) 1;
                obj = this.q0;
                if (!(obj instanceof TLRPC.TL_theme)) {
                }
                exists = file.exists();
                this.P0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            }
        }
        q2 = null;
        str4 = null;
        str6 = q3;
        str2 = q4;
        this.H0 = new ArrayList(this.l0);
        this.I0 = new ArrayList();
        this.J0 = new ArrayList(this.l0 - 1);
        this.Z = (byte) 1;
        obj = this.q0;
        if (!(obj instanceof TLRPC.TL_theme)) {
        }
        exists = file.exists();
        this.P0 = exists;
        if (exists) {
        }
        if (!exists) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0102, code lost:
    
        if ("speech_model".equals(r2) != false) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(int i) {
        int i2;
        int max;
        int i3;
        long j;
        byte b;
        int i4;
        long j2;
        long j3;
        long j4;
        int i5;
        TLMethod<?> tLMethod;
        byte b2;
        long j5;
        TLRPC.InputFileLocation inputFileLocation;
        byte b3;
        HashMap hashMap;
        nj4 nj4Var;
        ArrayList arrayList;
        byte b4;
        boolean z;
        Pair m;
        Pair m2;
        qj4 qj4Var = this;
        Utilities.d.a(qj4Var.h);
        boolean z2 = z31.a;
        byte b5 = 1;
        if (qj4Var.Z == 5) {
            qj4Var.Z = (byte) 1;
        }
        if (qj4Var.a0 || qj4Var.A0 || qj4Var.Z != 1 || qj4Var.B0) {
            return;
        }
        long j6 = 0;
        if (qj4Var.j || qj4Var.f0 != 0 || qj4Var.L || qj4Var.J0.size() + qj4Var.H0.size() < qj4Var.l0) {
            if (qj4Var.z) {
                if (qj4Var.R > 2097152) {
                    return;
                }
                if (qj4Var.H != 0 && qj4Var.H0.size() > 0) {
                    return;
                }
            }
            ?? r10 = 0;
            if (qj4Var.j) {
                max = Math.max(0, qj4Var.l0 - qj4Var.H0.size());
            } else {
                if (qj4Var.f0 != 0 || qj4Var.L || ((qj4Var.z && qj4Var.H == 0) || qj4Var.c0 <= 0)) {
                    i2 = 1;
                    if (!qj4Var.C0) {
                        il4 n = il4.n(qj4Var.S);
                        Object obj = qj4Var.q0;
                        Object[] objArr = {qj4Var.W, qj4Var};
                        Pair p = il4.p(objArr, obj);
                        if (p != null) {
                            TLRPC.InputFileLocation inputFileLocation2 = (TLRPC.InputFileLocation) p.first;
                            String str = (String) p.second;
                            String o = il4.o(obj);
                            if (o != null) {
                                if (obj instanceof String) {
                                    String str2 = (String) obj;
                                    String str3 = "wallpaper";
                                    if (!"wallpaper".equals(str2)) {
                                        str3 = "gif";
                                        if (!str2.startsWith("gif")) {
                                            str3 = "recent";
                                            if (!"recent".equals(str2)) {
                                                str3 = "fav";
                                                if (!"fav".equals(str2)) {
                                                    str3 = "update";
                                                    if (!"update".equals(str2)) {
                                                        str3 = "speech_model";
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    str = str3;
                                }
                                fl4 b6 = n.b(str);
                                if (b6 == null || (m2 = n.m(inputFileLocation2, o, b6.a, objArr)) == null) {
                                    fl4 b7 = n.b(o);
                                    if (b7 != null && (m = n.m(inputFileLocation2, null, b7.a, objArr)) != null) {
                                        z = il4.w((byte[]) m.first, (TLRPC.InputFileLocation) m.second, inputFileLocation2, objArr);
                                    }
                                } else {
                                    z = il4.w((byte[]) m2.first, (TLRPC.InputFileLocation) m2.second, inputFileLocation2, objArr);
                                }
                                if (z) {
                                    lk4.b(qj4Var.s + " before download updated file ref from file ref cache!");
                                }
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    }
                    i3 = 0;
                    qj4 qj4Var2 = qj4Var;
                    while (i3 < i2) {
                        if (!qj4Var2.z) {
                            j = j6;
                            ArrayList arrayList2 = qj4Var2.P;
                            if (arrayList2 != null) {
                                long j7 = qj4Var2.f0;
                                if (j7 == j) {
                                    j7 = qj4Var2.e0;
                                }
                                int size = arrayList2.size();
                                int i6 = r10;
                                long j8 = Long.MAX_VALUE;
                                long j9 = Long.MAX_VALUE;
                                while (true) {
                                    if (i6 >= size) {
                                        b = b5;
                                        i4 = i2;
                                        j3 = Long.MAX_VALUE;
                                        j7 = j8;
                                        break;
                                    }
                                    j3 = Long.MAX_VALUE;
                                    oj4 oj4Var = (oj4) qj4Var2.P.get(i6);
                                    if (j7 != j) {
                                        i4 = i2;
                                        long j10 = oj4Var.a;
                                        b = b5;
                                        j4 = j8;
                                        if (j10 <= j7 && oj4Var.b > j7) {
                                            j9 = Long.MAX_VALUE;
                                            break;
                                        } else if (j7 < j10 && j10 < j4) {
                                            j8 = j10;
                                            j9 = Math.min(j9, oj4Var.a);
                                            i6++;
                                            i2 = i4;
                                            b5 = b;
                                        }
                                    } else {
                                        b = b5;
                                        j4 = j8;
                                        i4 = i2;
                                    }
                                    j8 = j4;
                                    j9 = Math.min(j9, oj4Var.a);
                                    i6++;
                                    i2 = i4;
                                    b5 = b;
                                }
                                if (j7 != j3) {
                                    j2 = j7;
                                } else {
                                    if (j9 == j3) {
                                        boolean z3 = z31.a;
                                        return;
                                    }
                                    j2 = j9;
                                }
                            } else {
                                b = b5;
                                i4 = i2;
                                j2 = qj4Var2.R;
                            }
                        } else {
                            if (qj4Var2.H != 0 && qj4Var2.G <= j6) {
                                boolean z4 = z31.a;
                                return;
                            }
                            j2 = qj4Var2.D;
                            if (j2 == -1) {
                                int i7 = (TLObject.FLAG_21 / qj4Var2.k0) + 2;
                                long j11 = j6;
                                while (true) {
                                    if (i7 == 0) {
                                        j = j6;
                                        j2 = j11;
                                        break;
                                    }
                                    if (!qj4Var2.v.containsKey(Long.valueOf(j11))) {
                                        j2 = j11;
                                        b4 = b5;
                                        j = j6;
                                        break;
                                    }
                                    long j12 = qj4Var2.k0;
                                    j11 += j12;
                                    long j13 = qj4Var2.c0;
                                    if (j11 > j13) {
                                        j2 = j11;
                                        j = j6;
                                        break;
                                    }
                                    long j14 = j6;
                                    if (qj4Var2.H == 2 && j11 == (r4 << 3)) {
                                        j11 = ((j13 - 1048576) / j12) * j12;
                                    }
                                    i7--;
                                    j6 = j14;
                                }
                                b4 = r10;
                                if (b4 == 0 && qj4Var2.H0.isEmpty()) {
                                    qj4Var2.i(r10, r10, r10);
                                }
                            } else {
                                j = j6;
                            }
                            HashMap hashMap2 = qj4Var2.v;
                            if (hashMap2 == null) {
                                hashMap2 = new HashMap();
                                qj4Var2.v = hashMap2;
                            }
                            hashMap2.put(Long.valueOf(j2), Integer.valueOf(b5));
                            boolean z5 = z31.a;
                            StringBuilder o2 = g09.o(j2, "start next preload from ", " size ");
                            o2.append(qj4Var2.c0);
                            o2.append(" for ");
                            o2.append(qj4Var2.B);
                            lk4.b(o2.toString());
                            qj4Var2.G -= qj4Var2.k0;
                            b = b5;
                            i4 = i2;
                        }
                        int i8 = qj4Var2.K;
                        if (i8 > 0 && j2 >= i8 && qj4Var2.j && qj4Var2.X0 < 3) {
                            boolean z6 = z31.a;
                            return;
                        }
                        long j15 = qj4Var2.c0;
                        if (j15 > j && j2 > j && j2 >= j15) {
                            boolean z7 = z31.a;
                            return;
                        }
                        if (!qj4Var2.z && (arrayList = qj4Var2.P) != null) {
                            qj4Var2.a(j2, qj4Var2.k0 + j2, arrayList, false);
                            boolean z8 = z31.a;
                        }
                        long j16 = qj4Var2.c0;
                        boolean z9 = (j16 <= j || i3 == i4 + (-1) || (j16 > j && ((long) qj4Var2.k0) + j2 >= j16)) ? b : 0;
                        int i9 = i == -1 ? ((qj4Var2.m0 & (qj4Var2.g - 1)) << 16) | 2 : i;
                        int i10 = qj4Var2.W0 ? 32 : 0;
                        if (qj4Var2.f) {
                            i10 = j16 < 20480 ? i10 | 393216 : 262144 | i10;
                        }
                        if (qj4Var2.v0) {
                            aid aidVar = new aid();
                            aidVar.file_token = qj4Var2.y0;
                            aidVar.offset = j2;
                            i5 = qj4Var2.k0;
                            aidVar.limit = i5;
                            i10 |= 1;
                            tLMethod = aidVar;
                        } else if (qj4Var2.X != null) {
                            did didVar = new did();
                            didVar.location = qj4Var2.X;
                            didVar.offset = (int) j2;
                            i5 = qj4Var2.k0;
                            didVar.limit = i5;
                            tLMethod = didVar;
                        } else {
                            cid cidVar = new cid();
                            cidVar.location = qj4Var2.W;
                            cidVar.offset = j2;
                            i5 = qj4Var2.k0;
                            cidVar.limit = i5;
                            cidVar.cdn_supported = b;
                            tLMethod = cidVar;
                        }
                        TLMethod<?> tLMethod2 = tLMethod;
                        qj4Var2.R += i5;
                        pj4 pj4Var = new pj4();
                        qj4Var2.H0.add(pj4Var);
                        pj4Var.e = j2;
                        pj4Var.c = qj4Var2.k0;
                        pj4Var.i = qj4Var2.e;
                        pj4Var.d = i9;
                        if (!qj4Var2.z && qj4Var2.C && qj4Var2.w != null && (hashMap = qj4Var2.u) != null && (nj4Var = (nj4) hashMap.get(Long.valueOf(j2))) != null) {
                            pj4Var.f = new TLRPC.TL_upload_file();
                            try {
                                boolean z10 = z31.a;
                            } catch (Exception unused) {
                            }
                            if (nj4Var.b > 2147483647L) {
                                b2 = 0;
                                throw new RuntimeException("cast long to integer");
                            }
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer((int) nj4Var.b);
                            qj4Var2.w.seek(nj4Var.a);
                            qj4Var2.w.getChannel().read(nativeByteBuffer.buffer);
                            b2 = 0;
                            try {
                                nativeByteBuffer.buffer.position(0);
                                pj4Var.f.bytes = nativeByteBuffer;
                                Utilities.d.b(new jj4(qj4Var2, pj4Var, b2));
                                j5 = j;
                            } catch (Exception unused2) {
                            }
                            b3 = 1;
                            i3++;
                            r10 = b2;
                            j6 = j5;
                            b5 = b3;
                            i2 = i4;
                            qj4Var2 = qj4Var2;
                            if (qj4Var2.f0 == j) {
                                boolean z11 = z31.a;
                                g09.r(qj4Var2.f0, new StringBuilder("frame get offset = "));
                                j5 = j;
                                qj4Var2.f0 = j5;
                                qj4Var2.g0 = pj4Var;
                            } else {
                                j5 = j;
                            }
                            inputFileLocation = qj4Var2.W;
                            if ((inputFileLocation instanceof TLRPC.TL_inputPeerPhotoFileLocation) || ((TLRPC.TL_inputPeerPhotoFileLocation) inputFileLocation).photo_id != j5) {
                                pj4Var.i = qj4Var2.e;
                                if (z31.a) {
                                    pj4Var.b = System.currentTimeMillis();
                                }
                                int i11 = i10 | 2048;
                                int i12 = !qj4Var2.v0 ? qj4Var2.z0 : qj4Var2.U;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(qj4Var2.S);
                                Object obj2 = qj4Var2;
                                int i13 = i9;
                                qj4Var2 = obj2;
                                int sendRequestSync = connectionsManager.sendRequestSync(tLMethod2, new lr3(obj2, pj4Var, i12, i13, tLMethod2, (byte) 2), null, null, i11, i12, i13, z9);
                                pj4Var.a = sendRequestSync;
                                if (z31.a) {
                                    StringBuilder sb = new StringBuilder("debug_loading: ");
                                    sb.append(qj4Var2.M0.getName());
                                    sb.append(" dc=");
                                    sb.append(i12);
                                    sb.append(" send reqId ");
                                    sb.append(pj4Var.a);
                                    sb.append(" offset=");
                                    sb.append(pj4Var.e);
                                    sb.append(" conType=");
                                    sb.append(i13);
                                    sb.append(" priority=");
                                    w50.q(qj4Var2.X0, sb);
                                }
                                b3 = 1;
                                an.h3(new ij4(qj4Var2, sendRequestSync, b3));
                                qj4Var2.m0++;
                                i3++;
                                r10 = b2;
                                j6 = j5;
                                b5 = b3;
                                i2 = i4;
                                qj4Var2 = qj4Var2;
                            } else {
                                qj4Var2.n(pj4Var);
                                b3 = 1;
                                i3++;
                                r10 = b2;
                                j6 = j5;
                                b5 = b3;
                                i2 = i4;
                                qj4Var2 = qj4Var2;
                            }
                        }
                        b2 = 0;
                        if (qj4Var2.f0 == j) {
                        }
                        inputFileLocation = qj4Var2.W;
                        if (inputFileLocation instanceof TLRPC.TL_inputPeerPhotoFileLocation) {
                        }
                        pj4Var.i = qj4Var2.e;
                        if (z31.a) {
                        }
                        int i112 = i10 | 2048;
                        int i122 = !qj4Var2.v0 ? qj4Var2.z0 : qj4Var2.U;
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(qj4Var2.S);
                        Object obj22 = qj4Var2;
                        int i132 = i9;
                        qj4Var2 = obj22;
                        int sendRequestSync2 = connectionsManager2.sendRequestSync(tLMethod2, new lr3(obj22, pj4Var, i122, i132, tLMethod2, (byte) 2), null, null, i112, i122, i132, z9);
                        pj4Var.a = sendRequestSync2;
                        if (z31.a) {
                        }
                        b3 = 1;
                        an.h3(new ij4(qj4Var2, sendRequestSync2, b3));
                        qj4Var2.m0++;
                        i3++;
                        r10 = b2;
                        j6 = j5;
                        b5 = b3;
                        i2 = i4;
                        qj4Var2 = qj4Var2;
                    }
                }
                max = Math.max(0, (qj4Var.l0 - qj4Var.H0.size()) - (qj4Var.f ? qj4Var.J0.size() : 0));
            }
            i2 = max;
            if (!qj4Var.C0) {
            }
            i3 = 0;
            qj4 qj4Var22 = qj4Var;
            while (i3 < i2) {
            }
        }
    }

    public final void r() {
        boolean z = !wp7.w1(this.S).r4.K0.f && this.c0 > 0 && this.i0 == null && !this.o0 && !this.z && this.K == 0;
        this.f = z;
        if (z) {
            boolean p = aee.h(this.S).p();
            this.g = p ? (byte) 8 : (byte) 2;
            this.l0 = ((p ? 16 : 2) << 20) / this.k0;
        }
    }

    public final void s() {
        int i;
        int i2 = 131072;
        if ((this.K > 0 || wp7.w1(this.S).r4.h3.f) && !this.e) {
            i = TLObject.FLAG_19;
            this.o = TLObject.FLAG_19;
            this.p = (byte) 8;
            this.q = (byte) 8;
        } else {
            this.o = 131072;
            this.p = (byte) 4;
            this.q = (byte) 4;
            i = 131072;
        }
        if (this.j) {
            this.o = 131072;
            this.q = (byte) 8;
        } else {
            i2 = i;
        }
        this.r = (int) (2097152000 / i2);
    }

    public qj4(nfa nfaVar) {
        this.g = (byte) 2;
        this.h = new gj4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.r = mf1.AUDIO_CONTENT_SAMPLING_RATE;
        this.I = new byte[24];
        this.Z = (byte) 0;
        this.G0 = new ArrayList();
        this.g1 = new gj4(this, (byte) 4);
        s();
        TLRPC.TL_inputSecureFileLocation tL_inputSecureFileLocation = new TLRPC.TL_inputSecureFileLocation();
        this.W = tL_inputSecureFileLocation;
        TLRPC.TL_secureFile tL_secureFile = nfaVar.b;
        tL_inputSecureFileLocation.id = tL_secureFile.id;
        tL_inputSecureFileLocation.access_hash = tL_secureFile.access_hash;
        this.U = tL_secureFile.dc_id;
        this.c0 = tL_secureFile.size;
        this.p0 = true;
        this.c1 = 67108864;
        this.Q0 = ".jpg";
    }

    public qj4(int i, b3f b3fVar) {
        this.g = (byte) 2;
        this.h = new gj4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.r = mf1.AUDIO_CONTENT_SAMPLING_RATE;
        this.I = new byte[24];
        this.Z = (byte) 0;
        this.G0 = new ArrayList();
        this.g1 = new gj4(this, (byte) 4);
        s();
        this.S = i;
        this.Y = b3fVar;
        this.X = b3fVar.b;
        this.c0 = b3fVar.d;
        int i2 = wp7.w1(i).x3;
        this.U = i2;
        this.V = i2;
        String J = gk4.J(b3fVar.e);
        if (b3fVar.e.startsWith("image/")) {
            this.c1 = 16777216;
        } else if (b3fVar.e.equals("audio/ogg")) {
            this.c1 = ConnectionsManager.FileTypeAudio;
        } else if (b3fVar.e.startsWith("video/")) {
            this.c1 = 33554432;
        } else {
            this.c1 = 67108864;
        }
        this.p0 = true;
        this.Q0 = lz5.x(b3fVar.a, J);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qj4(mz5 mz5Var, Object obj, String str, long j) {
        TLRPC.InputFileLocation tL_inputDocumentFileLocation;
        this.g = (byte) 2;
        this.h = new gj4(this, 0 == true ? 1 : 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.r = mf1.AUDIO_CONTENT_SAMPLING_RATE;
        this.I = new byte[24];
        this.Z = (byte) 0;
        this.G0 = new ArrayList();
        this.g1 = new gj4(this, (byte) 4);
        s();
        this.q0 = obj;
        this.j = obj instanceof TL_stories.TL_storyItem;
        this.Y0 = gk4.G(obj);
        this.s0 = mz5Var.p == 2;
        if (mz5Var.c != null) {
            TLRPC.TL_inputEncryptedFileLocation tL_inputEncryptedFileLocation = new TLRPC.TL_inputEncryptedFileLocation();
            this.W = tL_inputEncryptedFileLocation;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = mz5Var.f;
            long j2 = tL_fileLocationToBeDeprecated.volume_id;
            tL_inputEncryptedFileLocation.id = j2;
            tL_inputEncryptedFileLocation.volume_id = j2;
            tL_inputEncryptedFileLocation.local_id = tL_fileLocationToBeDeprecated.local_id;
            tL_inputEncryptedFileLocation.access_hash = mz5Var.e;
            byte[] bArr = new byte[32];
            this.j0 = bArr;
            System.arraycopy(mz5Var.d, 0, bArr, 0, 32);
            this.i0 = mz5Var.c;
        } else if (mz5Var.n != null) {
            TLRPC.TL_inputPeerPhotoFileLocation tL_inputPeerPhotoFileLocation = new TLRPC.TL_inputPeerPhotoFileLocation();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = mz5Var.f;
            long j3 = tL_fileLocationToBeDeprecated2.volume_id;
            tL_inputPeerPhotoFileLocation.id = j3;
            tL_inputPeerPhotoFileLocation.volume_id = j3;
            tL_inputPeerPhotoFileLocation.local_id = tL_fileLocationToBeDeprecated2.local_id;
            tL_inputPeerPhotoFileLocation.photo_id = mz5Var.s;
            tL_inputPeerPhotoFileLocation.big = mz5Var.m == 0;
            tL_inputPeerPhotoFileLocation.peer = mz5Var.n;
            this.W = tL_inputPeerPhotoFileLocation;
        } else if (mz5Var.o != null) {
            TLRPC.TL_inputStickerSetThumb tL_inputStickerSetThumb = new TLRPC.TL_inputStickerSetThumb();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = mz5Var.f;
            long j4 = tL_fileLocationToBeDeprecated3.volume_id;
            tL_inputStickerSetThumb.id = j4;
            tL_inputStickerSetThumb.volume_id = j4;
            tL_inputStickerSetThumb.local_id = tL_fileLocationToBeDeprecated3.local_id;
            tL_inputStickerSetThumb.thumb_version = mz5Var.q;
            tL_inputStickerSetThumb.stickerset = mz5Var.o;
            this.W = tL_inputStickerSetThumb;
        } else if (mz5Var.u != null) {
            if (mz5Var.s != 0) {
                tL_inputDocumentFileLocation = new TLRPC.TL_inputPhotoFileLocation();
                this.W = tL_inputDocumentFileLocation;
                tL_inputDocumentFileLocation.id = mz5Var.s;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated4 = mz5Var.f;
                tL_inputDocumentFileLocation.volume_id = tL_fileLocationToBeDeprecated4.volume_id;
                tL_inputDocumentFileLocation.local_id = tL_fileLocationToBeDeprecated4.local_id;
                tL_inputDocumentFileLocation.access_hash = mz5Var.e;
                tL_inputDocumentFileLocation.file_reference = mz5Var.b;
                tL_inputDocumentFileLocation.thumb_size = mz5Var.u;
                if (mz5Var.p == 2) {
                    this.p0 = true;
                }
            } else {
                tL_inputDocumentFileLocation = new TLRPC.TL_inputDocumentFileLocation();
                this.W = tL_inputDocumentFileLocation;
                tL_inputDocumentFileLocation.id = mz5Var.t;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated5 = mz5Var.f;
                tL_inputDocumentFileLocation.volume_id = tL_fileLocationToBeDeprecated5.volume_id;
                tL_inputDocumentFileLocation.local_id = tL_fileLocationToBeDeprecated5.local_id;
                tL_inputDocumentFileLocation.access_hash = mz5Var.e;
                tL_inputDocumentFileLocation.file_reference = mz5Var.b;
                tL_inputDocumentFileLocation.thumb_size = mz5Var.u;
            }
            if (tL_inputDocumentFileLocation.file_reference == null) {
                tL_inputDocumentFileLocation.file_reference = new byte[0];
            }
        } else {
            TLRPC.TL_inputFileLocation tL_inputFileLocation = new TLRPC.TL_inputFileLocation();
            this.W = tL_inputFileLocation;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated6 = mz5Var.f;
            tL_inputFileLocation.volume_id = tL_fileLocationToBeDeprecated6.volume_id;
            tL_inputFileLocation.local_id = tL_fileLocationToBeDeprecated6.local_id;
            tL_inputFileLocation.secret = mz5Var.e;
            byte[] bArr2 = mz5Var.b;
            tL_inputFileLocation.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputFileLocation.file_reference = new byte[0];
            }
            this.p0 = true;
        }
        byte b = mz5Var.p;
        this.b1 = b == 1 || b == 3;
        int i = mz5Var.a;
        this.U = i;
        this.V = i;
        this.c1 = 16777216;
        this.c0 = j;
        this.Q0 = str == null ? "jpg" : str;
    }
}
