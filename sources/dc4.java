// default package

import android.graphics.Typeface;
import android.util.Pair;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.ByteBuffer;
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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dc4 {
    public static qp5 i1;
    public File A;
    public boolean A0;
    public final boolean B;
    public boolean B0;
    public long C;
    public final ArrayList C0;
    public long D;
    public ArrayList D0;
    public long E;
    public ArrayList E0;
    public long F;
    public ArrayList F0;
    public byte G;
    public File G0;
    public final byte[] H;
    public File H0;
    public int I;
    public File I0;
    public final int J;
    public File J0;
    public boolean K;
    public File K0;
    public long L;
    public boolean L0;
    public ArrayList M;
    public final String M0;
    public volatile ArrayList N;
    public RandomAccessFile N0;
    public ArrayList O;
    public RandomAccessFile O0;
    public long P;
    public RandomAccessFile P0;
    public int Q;
    public File Q0;
    public boolean R;
    public File R0;
    public int S;
    public boolean S0;
    public final int T;
    public int T0;
    public rzb U;
    public final ed4 U0;
    public final w6c V;
    public volatile boolean V0;
    public final k6g W;
    public volatile boolean W0;
    public volatile byte X;
    public boolean X0;
    public volatile boolean Y;
    public final int Y0;
    public long Z;
    public dz Z0;
    public boolean a;
    public long a0;
    public long a1;
    public ec4 b;
    public final long b0;
    public uc4 b1;
    public boolean c;
    public long c0;
    public final Runnable c1;
    public long d;
    public long d0;
    public long d1;
    public boolean e;
    public cc4 e0;
    public long e1;
    public boolean f;
    public qc4 f0;
    public long f1;
    public byte g;
    public final byte[] g0;
    public int g1;
    public final Runnable h;
    public final byte[] h0;
    public yw3 i;
    public int i0;
    public boolean j;
    public int j0;
    public final boolean k;
    public int k0;
    public volatile boolean l;
    public int l0;
    public boolean m;
    public boolean m0;
    public ArrayList n;
    public boolean n0;
    public int o;
    public Object o0;
    public byte p;
    public HashMap p0;
    public byte q;
    public final boolean q0;
    public String r;
    public byte[] r0;
    public String s;
    public byte[] s0;
    public HashMap t;
    public boolean t0;
    public HashMap u;
    public byte[] u0;
    public RandomAccessFile v;
    public byte[] v0;
    public int w;
    public byte[] w0;
    public int x;
    public int x0;
    public boolean y;
    public boolean y0;
    public boolean z;
    public boolean z0;
    public static volatile kp3 h1 = new kp3("writeFileQueue");
    public static final Object j1 = new Object();

    public dc4(dsb dsbVar, Object obj) {
        int lastIndexOf;
        this.g = (byte) 2;
        byte b = 0;
        this.h = new tb4(this, b);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new tb4(this, (byte) 4);
        this.k = n57.Y4(dsbVar);
        if (dsbVar != null && !n57.Z2(dsbVar)) {
            "application/x-tgwallpattern".equals(dsbVar.mime_type);
        }
        u();
        try {
            this.o0 = obj;
            this.j = obj instanceof k0d;
            this.U0 = sc4.G(obj);
            String str = "";
            if (dsbVar instanceof TLRPC.TL_documentEncrypted) {
                tzb tzbVar = new tzb(b);
                this.U = tzbVar;
                tzbVar.id = dsbVar.id;
                tzbVar.access_hash = dsbVar.access_hash;
                int i = dsbVar.dc_id;
                this.S = i;
                this.T = i;
                byte[] bArr = new byte[32];
                this.h0 = bArr;
                System.arraycopy(dsbVar.iv, 0, bArr, 0, 32);
                this.g0 = dsbVar.key;
            } else if (dsbVar instanceof rsb) {
                szb szbVar = new szb();
                this.U = szbVar;
                szbVar.id = dsbVar.id;
                szbVar.access_hash = dsbVar.access_hash;
                byte[] bArr2 = dsbVar.file_reference;
                szbVar.file_reference = bArr2;
                szbVar.thumb_size = "";
                if (bArr2 == null) {
                    szbVar.file_reference = new byte[0];
                }
                int i2 = dsbVar.dc_id;
                this.S = i2;
                this.T = i2;
                this.n0 = true;
                int size = dsbVar.attributes.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    if (dsbVar.attributes.get(i3) instanceof psb) {
                        this.B = true;
                        this.J = ((psb) dsbVar.attributes.get(i3)).preload_prefix_size;
                        break;
                    }
                    i3++;
                }
                if (this.j && this.B && this.J <= 0) {
                    this.J = TLObject.FLAG_19;
                }
            }
            this.X0 = "application/x-tgsticker".equals(dsbVar.mime_type) || "application/x-tgwallpattern".equals(dsbVar.mime_type);
            long j = dsbVar.size;
            this.a0 = j;
            if (this.g0 != null && j % 16 != 0) {
                long j2 = 16 - (j % 16);
                this.b0 = j2;
                this.a0 = j + j2;
            }
            String D = sc4.D(dsbVar);
            this.M0 = D;
            if (D == null || (lastIndexOf = D.lastIndexOf(46)) == -1) {
                this.M0 = "";
            } else {
                str = D.substring(lastIndexOf);
                this.M0 = str;
            }
            if ("audio/ogg".equals(dsbVar.mime_type)) {
                this.Y0 = ConnectionsManager.FileTypeAudio;
            } else {
                String str2 = dsbVar.mime_type;
                if ("video/mp4".equals(str2) || (yda.x0 && "video/x-matroska".equals(str2))) {
                    this.Y0 = 33554432;
                } else {
                    this.Y0 = 67108864;
                }
            }
            if (str.length() <= 1) {
                this.M0 = sc4.E(dsbVar.mime_type);
            }
        } catch (Exception e) {
            xc4.g(e, true);
            j(0, true);
        }
    }

    public static void o(long j, long j2, ArrayList arrayList) {
        boolean z;
        if (arrayList == null || j2 < j) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            bc4 bc4Var = (bc4) arrayList.get(i2);
            if (j == bc4Var.b) {
                bc4Var.b = j2;
            } else if (j2 == bc4Var.a) {
                bc4Var.a = j;
            }
            z = true;
        }
        z = false;
        Collections.sort(arrayList, new mz2((byte) 17));
        while (i < arrayList.size() - 1) {
            bc4 bc4Var2 = (bc4) arrayList.get(i);
            int i3 = i + 1;
            bc4 bc4Var3 = (bc4) arrayList.get(i3);
            if (bc4Var2.b == bc4Var3.a) {
                bc4Var2.b = bc4Var3.b;
                arrayList.remove(i3);
                i--;
            }
            i++;
        }
        if (z) {
            return;
        }
        arrayList.add(new bc4(j, j2));
    }

    public final void a(long j, long j2, ArrayList arrayList, boolean z) {
        if (arrayList == null || j2 < j) {
            return;
        }
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            bc4 bc4Var = (bc4) arrayList.get(i);
            long j3 = bc4Var.a;
            long j4 = bc4Var.b;
            if (j > j3) {
                if (j2 < j4) {
                    arrayList.add(0, new bc4(j3, j));
                    bc4Var.a = j2;
                } else if (j < j4) {
                    bc4Var.b = j;
                }
                z2 = true;
                break;
            }
            if (j2 >= j4) {
                arrayList.remove(i);
            } else if (j2 > j3) {
                bc4Var.a = j2;
            }
            z2 = true;
            break;
        }
        if (z) {
            if (!z2) {
                if (i21.a) {
                    xc4.d(this.I0 + " downloaded duplicate file part " + j + " - " + j2);
                    return;
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            if (this.i != null) {
                h1.a(this.i);
            }
            synchronized (this) {
                this.V0 = true;
            }
            kp3 kp3Var = h1;
            yw3 yw3Var = new yw3(this, arrayList2, (byte) 19);
            this.i = yw3Var;
            kp3Var.b(yw3Var);
            i();
        }
    }

    public final void b() {
        if (this.M == null) {
            long j = (this.Z / 131072) << 17;
            this.Z = j;
            this.P = j;
            this.N0.seek(j);
            return;
        }
        ArrayList arrayList = new ArrayList(this.M);
        Collections.sort(arrayList, new mz2((byte) 18));
        this.M.clear();
        this.O.clear();
        this.Z = this.a0;
        bc4 bc4Var = null;
        for (int i = 0; i < arrayList.size(); i++) {
            bc4 bc4Var2 = (bc4) arrayList.get(i);
            long j2 = (bc4Var2.a / 131072) << 17;
            long min = Math.min(this.a0, ((bc4Var2.b + 131071) / 131072) << 17);
            if (min > j2) {
                if (bc4Var != null) {
                    long j3 = bc4Var.b;
                    if (j2 <= j3) {
                        bc4Var.b = Math.max(j3, min);
                    }
                }
                ArrayList arrayList2 = this.M;
                bc4 bc4Var3 = new bc4(j2, min);
                arrayList2.add(bc4Var3);
                bc4Var = bc4Var3;
            }
        }
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            bc4 bc4Var4 = (bc4) this.M.get(i2);
            this.O.add(new bc4(bc4Var4.a, bc4Var4.b));
            this.Z -= bc4Var4.b - bc4Var4.a;
        }
        this.P = this.Z;
        if (this.M == null) {
            return;
        }
        this.N = new ArrayList(this.M);
    }

    public final boolean c(cc4 cc4Var) {
        if (!cc4Var.j) {
            return true;
        }
        if (this.a0 > 0) {
            return false;
        }
        HashMap hashMap = this.p0;
        return hashMap == null || !hashMap.containsKey(Long.valueOf(cc4Var.e));
    }

    public final void d() {
        try {
            RandomAccessFile randomAccessFile = this.N0;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.getChannel().close();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                this.N0.close();
                this.N0 = null;
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        try {
            RandomAccessFile randomAccessFile2 = this.v;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.getChannel().close();
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
                this.v.close();
                this.v = null;
            }
        } catch (Exception e4) {
            xc4.g(e4, true);
        }
        try {
            if (this.P0 != null) {
                synchronized (this) {
                    if (this.V0) {
                        this.W0 = true;
                    } else {
                        try {
                            this.P0.getChannel().close();
                        } catch (Exception e5) {
                            xc4.g(e5, true);
                        }
                        this.P0.close();
                        this.P0 = null;
                    }
                }
            }
        } catch (Exception e6) {
            xc4.g(e6, true);
        }
        try {
            RandomAccessFile randomAccessFile3 = this.O0;
            if (randomAccessFile3 != null) {
                randomAccessFile3.close();
                this.O0 = null;
            }
        } catch (Exception e7) {
            xc4.g(e7, true);
        }
        if (this.F0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            int size = this.F0.size();
            ArrayList arrayList = this.F0;
            if (i >= size) {
                arrayList.clear();
                return;
            }
            cc4 cc4Var = (cc4) arrayList.get(i);
            jud judVar = cc4Var.f;
            if (judVar != null) {
                judVar.disableFree = false;
                judVar.freeResources();
            } else {
                lud ludVar = cc4Var.g;
                if (ludVar != null) {
                    ludVar.disableFree = false;
                    ludVar.freeResources();
                } else {
                    gud gudVar = cc4Var.h;
                    if (gudVar != null) {
                        gudVar.disableFree = false;
                        gudVar.freeResources();
                    }
                }
            }
            i++;
        }
    }

    public final void e(cc4 cc4Var, boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = Long.MAX_VALUE;
        int i = 0;
        while (true) {
            int size = this.D0.size();
            arrayList = this.D0;
            if (i >= size) {
                break;
            }
            cc4 cc4Var2 = (cc4) arrayList.get(i);
            j = Math.min(cc4Var2.e, j);
            if (this.y) {
                this.u.remove(Long.valueOf(cc4Var2.e));
            } else {
                ArrayList arrayList3 = this.O;
                long j2 = cc4Var2.e;
                o(j2, cc4Var2.c + j2, arrayList3);
            }
            if (cc4Var != cc4Var2 && cc4Var2.a != 0) {
                byte b = 1;
                cc4Var2.k = true;
                if (z2) {
                    this.E0.add(cc4Var2);
                    cc4Var2.m = new wb4(this, cc4Var2, b);
                    ConnectionsManager.getInstance(this.Q).cancelRequest(cc4Var2.a, true, new xb4(cc4Var2, (byte) 0));
                } else {
                    ConnectionsManager.getInstance(this.Q).cancelRequest(cc4Var2.a, true);
                    cc4Var2.l = true;
                }
            }
            i++;
        }
        arrayList.clear();
        pm.h3(new tb4(this, (byte) 3));
        int i2 = 0;
        while (true) {
            int size2 = this.F0.size();
            arrayList2 = this.F0;
            if (i2 >= size2) {
                break;
            }
            cc4 cc4Var3 = (cc4) arrayList2.get(i2);
            if (this.y) {
                this.u.remove(Long.valueOf(cc4Var3.e));
            } else {
                ArrayList arrayList4 = this.O;
                long j3 = cc4Var3.e;
                o(j3, cc4Var3.c + j3, arrayList4);
            }
            jud judVar = cc4Var3.f;
            if (judVar != null) {
                judVar.disableFree = false;
                judVar.freeResources();
            } else {
                lud ludVar = cc4Var3.g;
                if (ludVar != null) {
                    ludVar.disableFree = false;
                    ludVar.freeResources();
                } else {
                    gud gudVar = cc4Var3.h;
                    if (gudVar != null) {
                        gudVar.disableFree = false;
                        gudVar.freeResources();
                    }
                }
            }
            j = Math.min(cc4Var3.e, j);
            i2++;
        }
        arrayList2.clear();
        this.k0 = 0;
        if (!z && this.y) {
            this.P = this.x;
        } else if (this.M == null) {
            this.Z = j;
            this.P = j;
        }
    }

    public final long f(long j, long j2, NativeByteBuffer nativeByteBuffer) {
        long j3;
        int limit = nativeByteBuffer.limit();
        long j4 = j;
        while (j4 >= j2 - 16) {
            long j5 = j2 + limit;
            if (j4 >= j5) {
                break;
            }
            long j6 = j5 - 16;
            byte[] bArr = this.H;
            if (j4 >= j6) {
                long j7 = j5 - j4;
                if (j7 > 2147483647L) {
                    zi4.h("!!!");
                    return 0L;
                }
                this.I = (int) j7;
                nativeByteBuffer.position(nativeByteBuffer.limit() - this.I);
                nativeByteBuffer.readBytes(bArr, 0, this.I, false);
                return j5;
            }
            if (this.I != 0) {
                nativeByteBuffer.position(0);
                int i = this.I;
                nativeByteBuffer.readBytes(bArr, i, 16 - i, false);
                this.I = 0;
                j3 = 0;
            } else {
                j3 = 0;
                long j8 = j4 - j2;
                if (j8 > 2147483647L) {
                    zi4.h("!!!");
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

    public final File g() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        File[] fileArr = new File[1];
        Utilities.d.b(new qu2(this, fileArr, countDownLatch, (byte) 26));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        return fileArr[0];
    }

    public final long h(long j, long j2, ArrayList arrayList) {
        long j3;
        if (arrayList != null && this.X != 3 && !arrayList.isEmpty()) {
            int size = arrayList.size();
            bc4 bc4Var = null;
            int i = 0;
            while (true) {
                if (i >= size) {
                    j3 = j2;
                    break;
                }
                bc4 bc4Var2 = (bc4) arrayList.get(i);
                long j4 = bc4Var2.a;
                if (j <= j4 && (bc4Var == null || j4 < bc4Var.a)) {
                    bc4Var = bc4Var2;
                }
                if (j4 <= j && bc4Var2.b > j) {
                    j3 = 0;
                    break;
                }
                i++;
            }
            if (j3 != 0) {
                return bc4Var != null ? Math.min(j2, bc4Var.a - j) : Math.min(j2, Math.max(this.a0 - j, 0L));
            }
        } else {
            if (this.X == 3) {
                return j2;
            }
            long j5 = this.Z;
            if (j5 != 0) {
                return Math.min(j2, Math.max(j5 - j, 0L));
            }
        }
        return 0L;
    }

    public final void i() {
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ec4) this.n.get(i)).a();
            }
        }
    }

    public final void j(int i, boolean z) {
        d();
        this.X = i == 1 ? (byte) 4 : (byte) 2;
        byte b = 0;
        if (this.f0 != null && i21.a) {
            long currentTimeMillis = this.a1 != 0 ? System.currentTimeMillis() - this.a1 : 0L;
            File file = this.I0;
            if (i == 1) {
                xc4.b("cancel downloading file to " + file + " time = " + currentTimeMillis + " dc = " + this.S + " size = " + pm.j0(this.a0, false, false));
            } else {
                xc4.b("failed downloading file to " + file + " reason = " + i + " time = " + currentTimeMillis + " dc = " + this.S + " size = " + pm.j0(this.a0, false, false));
            }
        }
        if (z) {
            Utilities.d.b(new vb4(this, i, b));
            return;
        }
        qc4 qc4Var = this.f0;
        if (qc4Var != null) {
            qc4Var.b(this, i);
        }
        i();
    }

    public final void k(int i, boolean z, boolean z2) {
        if (this.X == 1 || this.X == 5) {
            this.X = (byte) 3;
            i();
            d();
            byte b = 24;
            if (!this.y && !z2) {
                h1.b(new d6a((Object) this, (Object) this.J0, (Object) this.K0, (Object) this.A, (Serializable) this.G0, z, (byte) 9));
                this.J0 = null;
                this.K0 = null;
                this.A = null;
                this.f0.getClass();
                sc4.N.b(new yw3(this, this.b1, b));
                return;
            }
            this.z = true;
            boolean z3 = i21.a;
            File file = this.G0;
            if (i == 1) {
                xc4.b("file already exist " + file);
            } else {
                StringBuilder sb = new StringBuilder("finished preloading file to ");
                sb.append(file);
                sb.append(" loaded ");
                sb.append(this.Z);
                sb.append(" of ");
                sb.append(this.a0);
                sb.append(" prefSize=");
                b50.q(this.J, sb);
            }
            if (this.U0 != null) {
                byte b2 = 26;
                if (this.G0 != null) {
                    fd4 fd4Var = sc4.I(this.Q).d;
                    List singletonList = Collections.singletonList(new e81(this.G0));
                    fd4Var.getClass();
                    fd4Var.i(new yw3(fd4Var, singletonList, b2));
                }
                if (this.K0 != null) {
                    fd4 fd4Var2 = sc4.I(this.Q).d;
                    List singletonList2 = Collections.singletonList(new e81(this.K0));
                    fd4Var2.getClass();
                    fd4Var2.i(new yw3(fd4Var2, singletonList2, b2));
                }
            }
            this.f0.getClass();
            sc4.N.b(new yw3(this, this.b1, b));
            this.f0.c(this, this.I0);
        }
    }

    public final void l(cc4 cc4Var) {
        if (i21.a) {
            xc4.d("invalid cdn response " + this.r + " offset = " + cc4Var.e);
        }
        j(0, false);
        this.G0.delete();
    }

    public final void m() {
        if (this.X != 1) {
            return;
        }
        this.Y = true;
        this.d1 = 0L;
        Utilities.d.b(new tb4(this, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:222:0x032a, code lost:
    
        if (r42.D0.isEmpty() != false) goto L143;
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04a4 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04aa A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0358 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03a3 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03d8 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0427 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0444 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(cc4 cc4Var, bvb bvbVar) {
        long j;
        NativeByteBuffer nativeByteBuffer;
        long j2;
        String str;
        char c;
        boolean z;
        char c2;
        char c3;
        boolean z2;
        boolean z3;
        boolean z4;
        byte[] bArr;
        RandomAccessFile randomAccessFile;
        boolean z5;
        boolean z6;
        long j3;
        byte b = 3;
        boolean z7 = false;
        byte b2 = 1;
        if (this.X == 1 || this.X == 5) {
            int i = cc4Var.a;
            this.D0.remove(cc4Var);
            pm.h3(new vb4(this, i, b));
            Integer num = null;
            if (bvbVar == null) {
                try {
                    if (this.M == null) {
                        j = 0;
                        if (this.Z != cc4Var.e) {
                            this.F0.add(cc4Var);
                            jud judVar = cc4Var.f;
                            if (judVar != null) {
                                judVar.disableFree = true;
                                return false;
                            }
                            lud ludVar = cc4Var.g;
                            if (ludVar != null) {
                                ludVar.disableFree = true;
                                return false;
                            }
                            gud gudVar = cc4Var.h;
                            if (gudVar != null) {
                                gudVar.disableFree = true;
                                return false;
                            }
                        }
                    } else {
                        j = 0;
                    }
                    jud judVar2 = cc4Var.f;
                    if (judVar2 != null) {
                        nativeByteBuffer = judVar2.bytes;
                    } else {
                        lud ludVar2 = cc4Var.g;
                        if (ludVar2 != null) {
                            nativeByteBuffer = ludVar2.bytes;
                        } else {
                            gud gudVar2 = cc4Var.h;
                            nativeByteBuffer = gudVar2 != null ? gudVar2.bytes : null;
                        }
                    }
                    if (nativeByteBuffer == null || nativeByteBuffer.limit() == 0) {
                        if (c(cc4Var)) {
                            k(0, true, false);
                            return false;
                        }
                        l(cc4Var);
                        return false;
                    }
                    int limit = nativeByteBuffer.limit();
                    if (!cc4Var.j) {
                        j2 = -1;
                    } else {
                        if (limit > cc4Var.c) {
                            l(cc4Var);
                            return false;
                        }
                        long j4 = cc4Var.e;
                        j2 = -1;
                        for (long j5 = j4; j5 < limit + j4; j5 += 131072) {
                            HashMap hashMap = this.p0;
                            if (hashMap == null || !hashMap.containsKey(Long.valueOf(j5))) {
                                j3 = j5;
                                break;
                            }
                        }
                        j3 = -1;
                        if (j3 >= j) {
                            this.F0.add(cc4Var);
                            jud judVar3 = cc4Var.f;
                            if (judVar3 != null) {
                                judVar3.disableFree = true;
                            } else {
                                lud ludVar3 = cc4Var.g;
                                if (ludVar3 != null) {
                                    ludVar3.disableFree = true;
                                } else {
                                    gud gudVar3 = cc4Var.h;
                                    if (gudVar3 != null) {
                                        gudVar3.disableFree = true;
                                    }
                                }
                            }
                            if (this.B0) {
                                return true;
                            }
                            this.B0 = true;
                            nne nneVar = new nne();
                            nneVar.file_token = this.w0;
                            nneVar.offset = j3;
                            ConnectionsManager.getInstance(this.Q).sendRequest(nneVar, new ju2(this, j3, b2), null, null, 0, this.S, 1, true);
                            return true;
                        }
                    }
                    char c4 = '\f';
                    if (cc4Var.h != null) {
                        c2 = '\r';
                        long j6 = cc4Var.e / 16;
                        c3 = '\b';
                        byte[] bArr2 = this.u0;
                        str = " offset ";
                        bArr2[15] = (byte) (j6 & 255);
                        bArr2[14] = (byte) ((j6 >> 8) & 255);
                        bArr2[13] = (byte) ((j6 >> 16) & 255);
                        bArr2[12] = (byte) ((j6 >> 24) & 255);
                        Utilities.aesCtrDecryption(nativeByteBuffer.buffer, this.v0, bArr2, 0, nativeByteBuffer.limit());
                        ByteBuffer byteBuffer = nativeByteBuffer.buffer;
                        long j7 = cc4Var.e;
                        byte[] bArr3 = new byte[limit];
                        ByteBuffer duplicate = byteBuffer.duplicate();
                        duplicate.position(0);
                        duplicate.get(bArr3);
                        int i2 = 0;
                        while (i2 < limit) {
                            c = c4;
                            z = z7;
                            byte[] o = Utilities.o(Math.min(131072, limit - i2), bArr3, i2);
                            long j8 = j7;
                            uvb uvbVar = (uvb) this.p0.remove(Long.valueOf(j8 + i2));
                            if (uvbVar == null || !Arrays.equals(o, uvbVar.hash)) {
                                z6 = z;
                                break;
                            }
                            i2 += 131072;
                            c4 = c;
                            z7 = z;
                            j7 = j8;
                        }
                        c = c4;
                        z = z7;
                        z6 = true;
                        if (!z6) {
                            l(cc4Var);
                            return z;
                        }
                    } else {
                        str = " offset ";
                        c = '\f';
                        z = false;
                        c2 = '\r';
                        c3 = '\b';
                    }
                    if (this.y) {
                        this.v.writeLong(cc4Var.e);
                        long j9 = limit;
                        this.v.writeLong(j9);
                        this.w += 16;
                        this.v.getChannel().write(nativeByteBuffer.buffer);
                        boolean z8 = i21.a;
                        xc4.b("save preload file part " + this.A + str + cc4Var.e + " size " + limit);
                        HashMap hashMap2 = this.t;
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap();
                            this.t = hashMap2;
                        }
                        hashMap2.put(Long.valueOf(cc4Var.e), new ac4(this.w, j9));
                        this.x += limit;
                        this.w += limit;
                        if (this.G == 0) {
                            long f = f(this.D, cc4Var.e, nativeByteBuffer);
                            long j10 = this.C;
                            int i3 = this.i0;
                            if (f < j) {
                                f *= j2;
                                long j11 = j10 + i3;
                                this.C = j11;
                                if (j11 < this.a0 / 2) {
                                    long j12 = 1048576 + f;
                                    this.E = j12;
                                    this.F = j12;
                                    this.G = (byte) 1;
                                } else {
                                    this.E = 2097152L;
                                    this.F = 2097152L;
                                    this.G = (byte) 2;
                                }
                                this.C = j2;
                            } else {
                                this.C = j10 + i3;
                            }
                            this.D = f;
                        }
                        this.v.writeLong(this.E);
                        this.v.writeLong(this.C);
                        this.v.writeLong(this.D);
                        this.w += 24;
                        long j13 = this.C;
                        z5 = (j13 == j || (this.G != 0 && this.E < j) || this.x > 2097152 || j13 >= this.a0) ? true : z;
                        if (z5) {
                            this.v.seek(j);
                            this.v.write(1);
                        } else if (this.G != 0) {
                            this.E -= this.i0;
                        }
                        z4 = z;
                    } else {
                        NativeByteBuffer nativeByteBuffer2 = nativeByteBuffer;
                        long j14 = limit;
                        long j15 = this.Z + j14;
                        this.Z = j15;
                        long j16 = this.a0;
                        if (j16 > 0) {
                            if (j15 < j16) {
                                int i4 = this.J;
                                if (i4 > 0 && j15 >= i4) {
                                    if ((!this.j || this.T0 >= 3) ? z : true) {
                                    }
                                }
                                z2 = z;
                                if (this.Z < this.a0) {
                                    z3 = z2;
                                    z4 = true;
                                    boolean z9 = i21.a;
                                    bArr = this.g0;
                                    if (bArr != null) {
                                        Utilities.c(nativeByteBuffer2.buffer, bArr, this.h0, false, true, 0, nativeByteBuffer2.limit());
                                        if (z3 && this.b0 != 0) {
                                            long limit2 = nativeByteBuffer2.limit() - this.b0;
                                            if (limit2 > 2147483647L) {
                                                throw new RuntimeException("Out of limit" + limit2);
                                            }
                                            nativeByteBuffer2.limit((int) limit2);
                                        }
                                    }
                                    if (this.m0) {
                                        long j17 = cc4Var.e / 16;
                                        byte[] bArr4 = this.s0;
                                        bArr4[15] = (byte) (j17 & 255);
                                        bArr4[14] = (byte) ((j17 >> c3) & 255);
                                        bArr4[c2] = (byte) ((j17 >> 16) & 255);
                                        bArr4[c] = (byte) ((j17 >> 24) & 255);
                                        Utilities.aesCtrDecryption(nativeByteBuffer2.buffer, this.r0, bArr4, z ? 1 : 0, nativeByteBuffer2.limit());
                                    }
                                    if (this.M != null) {
                                        this.N0.seek(cc4Var.e);
                                        xc4.b("save file part " + this.r + " offset=" + cc4Var.e + " chunk_size=" + this.i0 + " isCdn=" + this.t0);
                                    }
                                    this.N0.getChannel().write(nativeByteBuffer2.buffer);
                                    ArrayList arrayList = this.M;
                                    long j18 = cc4Var.e;
                                    a(j18, j18 + j14, arrayList, true);
                                    randomAccessFile = this.O0;
                                    if (randomAccessFile != null) {
                                        randomAccessFile.seek(0L);
                                        this.O0.write(this.h0);
                                    }
                                    if (this.a0 > 0 && this.X == 1) {
                                        if (this.M != null) {
                                            this.N = new ArrayList(this.M);
                                        }
                                        this.f0.a(this, this.Z, this.a0);
                                    }
                                    z5 = z3;
                                }
                            }
                            z2 = true;
                            if (this.Z < this.a0) {
                            }
                        } else {
                            int i5 = cc4Var.c;
                            z2 = (limit == i5 && j16 != j15 && j15 % ((long) i5) == 0) ? z : true;
                        }
                        z3 = z2;
                        z4 = z;
                        boolean z92 = i21.a;
                        bArr = this.g0;
                        if (bArr != null) {
                        }
                        if (this.m0) {
                        }
                        if (this.M != null) {
                        }
                        this.N0.getChannel().write(nativeByteBuffer2.buffer);
                        ArrayList arrayList2 = this.M;
                        long j182 = cc4Var.e;
                        a(j182, j182 + j14, arrayList2, true);
                        randomAccessFile = this.O0;
                        if (randomAccessFile != null) {
                        }
                        if (this.a0 > 0) {
                            if (this.M != null) {
                            }
                            this.f0.a(this, this.Z, this.a0);
                        }
                        z5 = z3;
                    }
                    for (int i6 = 0; i6 < this.F0.size(); i6++) {
                        cc4 cc4Var2 = (cc4) this.F0.get(i6);
                        if (this.M != null || this.Z == cc4Var2.e) {
                            this.F0.remove(i6);
                            if (!n(cc4Var2, null)) {
                                jud judVar4 = cc4Var2.f;
                                if (judVar4 != null) {
                                    judVar4.disableFree = false;
                                    judVar4.freeResources();
                                } else {
                                    lud ludVar4 = cc4Var2.g;
                                    if (ludVar4 != null) {
                                        ludVar4.disableFree = false;
                                        ludVar4.freeResources();
                                    } else {
                                        gud gudVar4 = cc4Var2.h;
                                        if (gudVar4 != null) {
                                            gudVar4.disableFree = false;
                                            gudVar4.freeResources();
                                        }
                                    }
                                }
                            }
                            if (!z5) {
                                k(0, true, z4);
                                return false;
                            }
                            if (this.X != 4 && this.X != 5) {
                                s(cc4Var.d);
                                return false;
                            }
                        }
                    }
                    if (!z5) {
                    }
                } catch (Exception e) {
                    xc4.g(e, ((e instanceof FileNotFoundException) || (e instanceof EOFException) || pm.H1(e)) ? false : true);
                    if (pm.H1(e)) {
                        j(-1, false);
                    } else if (pm.I1(e)) {
                        yda.h(this.I0);
                        j(-1, true);
                    } else {
                        j(0, false);
                    }
                }
            } else {
                if (bvbVar.text.contains("LIMIT_INVALID") && !cc4Var.i) {
                    Runnable runnable = cc4Var.m;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ArrayList arrayList3 = this.O;
                    long j19 = cc4Var.e;
                    o(j19, cc4Var.c + j19, arrayList3);
                    if (!this.e) {
                        this.e = true;
                        this.i0 = 32768;
                        this.j0 = 4;
                    }
                    s(cc4Var.d);
                    return false;
                }
                if (cc4Var.j || !bvbVar.text.contains("FILE_MIGRATE_")) {
                    if (bvbVar.text.contains("OFFSET_INVALID")) {
                        if (this.Z % this.i0 != 0 || !c(cc4Var)) {
                            j(0, false);
                            return false;
                        }
                        try {
                            k(0, true, false);
                            return false;
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                            j(0, false);
                            return false;
                        }
                    }
                    if (bvbVar.text.contains("RETRY_LIMIT")) {
                        j(2, false);
                        return false;
                    }
                    if (i21.a) {
                        rzb rzbVar = this.U;
                        if (rzbVar != null) {
                            boolean z10 = rzbVar instanceof wzb;
                            String str2 = bvbVar.text;
                            if (z10) {
                                xc4.d(str2 + " " + this.U + " peer_did = " + pth.m(((wzb) this.U).peer) + " peer_access_hash=" + ((wzb) this.U).peer.access_hash + " photo_id=" + ((wzb) this.U).photo_id + " big=" + ((wzb) this.U).big);
                            } else {
                                xc4.d(str2 + " " + this.U + " id = " + this.U.id + " local_id = " + this.U.local_id + " access_hash = " + this.U.access_hash + " volume_id = " + this.U.volume_id + " secret = " + this.U.secret);
                            }
                        } else if (this.V != null) {
                            xc4.d(bvbVar.text + " " + this.V + " id = " + this.r);
                        }
                    }
                    j(0, false);
                    return false;
                }
                Scanner scanner = new Scanner(bvbVar.text.replace("FILE_MIGRATE_", ""));
                scanner.useDelimiter("");
                try {
                    num = Integer.valueOf(scanner.nextInt());
                } catch (Exception unused) {
                }
                if (num == null) {
                    j(0, false);
                } else {
                    this.S = num.intValue();
                    this.Z = 0L;
                    this.P = 0L;
                    s(cc4Var.d);
                }
            }
            return false;
        }
        boolean z11 = i21.a;
        if (this.X == 3) {
            StringBuilder sb = new StringBuilder("trying to write to finished file ");
            sb.append(this.r);
            sb.append(" offset ");
            sb.append(cc4Var.e);
            sb.append(" ");
            sb.append(this.a0);
            sb.append(" reqToken=");
            sb.append(cc4Var.a);
            sb.append(" (state=");
            xc4.g(new wc4(dja.k(sb, this.X, ")")), true);
            return false;
        }
        return false;
    }

    public final void p(cc4 cc4Var) {
        a9c a9cVar;
        fec fecVar;
        xcd xcdVar;
        if (this.z0) {
            return;
        }
        e(null, false, false);
        this.z0 = true;
        this.A0 = true;
        Object obj = this.o0;
        if (obj instanceof n57) {
            n57 n57Var = (n57) obj;
            if (n57Var.j1() < 0 && (a9cVar = n57Var.k) != null && (fecVar = a9cVar.media) != null && (xcdVar = fecVar.webpage) != null) {
                this.o0 = xcdVar;
                this.j = false;
            }
        }
        if (i21.a) {
            xc4.b("debug_loading: " + this.I0.getName() + " file reference expired ");
        }
        ud4.n(this.Q).u(new Object[]{this.U, this, cc4Var}, this.o0);
    }

    public final void q(boolean z) {
        if (this.y != z) {
            if (!z || this.a0 > 2097152) {
                xc4.d("setIsPreloadVideoOperation " + z + " file=" + this.r);
                if (z || !this.y) {
                    this.y = z;
                    return;
                }
                if (this.X != 3) {
                    if (this.X == 1) {
                        Utilities.d.b(new yb4(this, z, (byte) 2));
                        return;
                    } else {
                        this.y = z;
                        return;
                    }
                }
                this.y = z;
                if (this.i0 != 0 && !this.e && !this.j && !this.q0) {
                    t();
                }
                this.X = (byte) 0;
                this.z = false;
                r();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0388, code lost:
    
        if (r9 != r33.I0.length()) goto L127;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0623 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x089b A[Catch: Exception -> 0x08a1, TRY_LEAVE, TryCatch #15 {Exception -> 0x08a1, blocks: (B:273:0x088a, B:275:0x089b), top: B:272:0x088a }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0433  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        long j;
        String s;
        String str;
        String str2;
        String str3;
        String s2;
        String s3;
        String k;
        String s4;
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
        qc4 qc4Var;
        int i3;
        boolean z3;
        long j3;
        RandomAccessFile randomAccessFile;
        String str8;
        final ec4 ec4Var = this.b;
        final long j4 = this.d;
        final boolean z4 = this.c;
        this.a1 = System.currentTimeMillis();
        u();
        if (this.i0 == 0) {
            if (this.e) {
                if (i21.a) {
                    xc4.b("debug_loading: restart with small chunk");
                }
                this.i0 = 32768;
                this.j0 = 4;
            } else if (this.j) {
                this.i0 = this.o;
                this.j0 = this.q;
            } else if (this.q0) {
                this.i0 = 131072;
                this.j0 = 4;
            } else {
                boolean z5 = this.a0 >= 10485760;
                this.i0 = z5 ? this.o : 32768;
                this.j0 = z5 ? this.q : this.p;
                t();
            }
        }
        final boolean z6 = this.X != 0;
        this.Y = false;
        if (ec4Var != null) {
            Utilities.d.b(new Runnable() { // from class: zb4
                @Override // java.lang.Runnable
                public final void run() {
                    dc4 dc4Var = dc4.this;
                    boolean z7 = z4;
                    long j5 = j4;
                    ec4 ec4Var2 = ec4Var;
                    boolean z8 = z6;
                    if (dc4Var.n == null) {
                        dc4Var.n = new ArrayList();
                    }
                    long j6 = dc4Var.i0;
                    if (z7) {
                        long j7 = (j5 / j6) * j6;
                        if (dc4Var.t0) {
                            j7 = (j7 / 131072) << 17;
                        }
                        cc4 cc4Var = dc4Var.e0;
                        if (cc4Var != null && cc4Var.e != j7) {
                            int i4 = cc4Var.a;
                            dc4Var.D0.remove(cc4Var);
                            pm.h3(new vb4(dc4Var, i4, (byte) 2));
                            long j8 = dc4Var.P;
                            cc4 cc4Var2 = dc4Var.e0;
                            long j9 = cc4Var2.c;
                            dc4Var.P = j8 - j9;
                            ArrayList arrayList2 = dc4Var.O;
                            long j10 = cc4Var2.e;
                            dc4.o(j10, j9 + j10, arrayList2);
                            if (dc4Var.e0.a != 0) {
                                ConnectionsManager.getInstance(dc4Var.Q).cancelRequest(dc4Var.e0.a, true);
                                dc4Var.k0--;
                            }
                            boolean z9 = i21.a;
                            qm8.r(dc4Var.e0.e, new StringBuilder("frame get cancel request at offset "));
                            cc4Var = null;
                            dc4Var.e0 = null;
                        }
                        if (cc4Var == null) {
                            dc4Var.d0 = j7;
                        }
                    } else {
                        dc4Var.c0 = (j5 / j6) * j6;
                    }
                    if (!dc4Var.n.contains(ec4Var2)) {
                        dc4Var.n.add(ec4Var2);
                        xc4.d("FileLoadOperation " + dc4Var.r + " start, adding stream " + ec4Var2);
                    }
                    if (!dc4Var.n.isEmpty()) {
                        Utilities.d.a(dc4Var.c1);
                    }
                    if (z8) {
                        if (dc4Var.t != null) {
                            if (dc4Var.h(dc4Var.c0, 1L, dc4Var.M) == 0 && dc4Var.t.get(Long.valueOf(dc4Var.c0)) != null) {
                                dc4Var.K = true;
                            }
                        }
                        dc4Var.s(-1);
                        dc4Var.K = false;
                    }
                    if (dc4Var.M != null) {
                        dc4Var.i();
                    }
                }
            });
        } else if (z6) {
            Utilities.d.b(new tb4(this, (byte) 6));
        }
        if (z6) {
            return;
        }
        if (this.U == null && this.V == null) {
            boolean z7 = i21.a;
            xc4.b("loadOperation: no location, failing");
            j(0, true);
            return;
        }
        long j5 = this.i0;
        this.c0 = (j4 / j5) * j5;
        this.t0 = false;
        if (this.n0) {
            long j6 = this.a0;
            if (j6 > 0 && j6 > j5) {
                this.M = new ArrayList();
                this.O = new ArrayList();
            }
        }
        if (this.V != null) {
            String a = Utilities.a(this.W.a);
            if (this.m0) {
                s3 = vd4.r(a, ".temp.enc");
                StringBuilder sb = new StringBuilder();
                sb.append(a);
                sb.append(".");
                str8 = b50.k(sb, this.M0, ".enc");
                if (this.g0 != null) {
                    s4 = vd4.r(a, "_64.iv.enc");
                    str5 = str8;
                    j = 0;
                }
                s4 = null;
                str5 = str8;
                j = 0;
            } else {
                String r = vd4.r(a, ".temp");
                String str9 = a + "." + this.M0;
                if (this.g0 != null) {
                    s4 = vd4.r(a, "_64.iv");
                    s3 = r;
                    str8 = str9;
                    str5 = str8;
                    j = 0;
                } else {
                    s3 = r;
                    str8 = str9;
                    s4 = null;
                    str5 = str8;
                    j = 0;
                }
            }
            this.D0 = new ArrayList(this.j0);
            this.E0 = new ArrayList();
            this.F0 = new ArrayList(this.j0 - 1);
            this.X = (byte) 1;
            obj = this.o0;
            if (!(obj instanceof i1d)) {
                file = new File(a.h(), tm6.s(new StringBuilder("remote"), ((i1d) obj).id, ".attheme"));
                this.I0 = file;
            } else if (this.m0) {
                file = new File(this.Q0, str5);
                this.I0 = file;
            } else {
                file = new File(this.Q0, this.s);
                this.I0 = file;
            }
            exists = file.exists();
            this.L0 = exists;
            if (exists) {
                if (!(this.o0 instanceof i1d)) {
                    long j7 = this.a0;
                    if (j7 != j) {
                        if (!this.X0) {
                        }
                    }
                }
                qc4 qc4Var2 = this.f0;
                final String file2 = this.I0.toString();
                final fd4 fd4Var = qc4Var2.e.d;
                fd4Var.getClass();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final boolean[] zArr3 = {false};
                final byte b = 0;
                fd4Var.i(new Runnable() { // from class: bd4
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
                        fd4 fd4Var2 = fd4Var;
                        switch (b2) {
                            case 0:
                                fd4Var2.c();
                                try {
                                    try {
                                        sQLiteCursor = fd4Var2.c.queryFinalized("SELECT flags FROM paths WHERE path = ?", str10);
                                        if (sQLiteCursor.next()) {
                                            zArr4[0] = (sQLiteCursor.intValue(0) & 1) != 0;
                                        }
                                    } finally {
                                    }
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                    break;
                                }
                                sQLiteCursor.dispose();
                                countDownLatch2.countDown();
                                return;
                            default:
                                fd4Var2.c();
                                try {
                                    try {
                                        sQLiteCursor = fd4Var2.c.queryFinalized("SELECT document_id FROM paths WHERE path = ?", str10);
                                        if (sQLiteCursor.next()) {
                                            zArr4[0] = true;
                                        }
                                    } catch (Exception e2) {
                                        xc4.g(e2, true);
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
                    xc4.g(e, true);
                }
                if (!zArr3[0]) {
                    if (i21.a) {
                        xc4.b("debug_loading: delete existing file cause file size mismatch " + this.I0.getName() + " totalSize=" + this.a0 + " existingFileSize=" + this.I0.length());
                    }
                    qc4 qc4Var3 = this.f0;
                    final String file3 = this.I0.toString();
                    final fd4 fd4Var2 = qc4Var3.e.d;
                    fd4Var2.getClass();
                    final CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    final boolean[] zArr4 = {false};
                    final byte b2 = 1;
                    fd4Var2.i(new Runnable() { // from class: bd4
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
                            fd4 fd4Var22 = fd4Var2;
                            switch (b22) {
                                case 0:
                                    fd4Var22.c();
                                    try {
                                        try {
                                            sQLiteCursor = fd4Var22.c.queryFinalized("SELECT flags FROM paths WHERE path = ?", str10);
                                            if (sQLiteCursor.next()) {
                                                zArr42[0] = (sQLiteCursor.intValue(0) & 1) != 0;
                                            }
                                        } finally {
                                        }
                                    } catch (Exception e2) {
                                        xc4.g(e2, true);
                                        break;
                                    }
                                    sQLiteCursor.dispose();
                                    countDownLatch22.countDown();
                                    return;
                                default:
                                    fd4Var22.c();
                                    try {
                                        try {
                                            sQLiteCursor = fd4Var22.c.queryFinalized("SELECT document_id FROM paths WHERE path = ?", str10);
                                            if (sQLiteCursor.next()) {
                                                zArr42[0] = true;
                                            }
                                        } catch (Exception e22) {
                                            xc4.g(e22, true);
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
                        xc4.g(e2, true);
                    }
                    if (!zArr4[0]) {
                        this.I0.delete();
                    }
                    exists = false;
                }
            }
            if (!exists) {
                this.R = true;
                try {
                    k(1, false, false);
                    dz dzVar = this.Z0;
                    if (dzVar != null) {
                        qc4 qc4Var4 = this.f0;
                        File file4 = this.I0;
                        fd4 fd4Var3 = qc4Var4.e.d;
                        long j8 = dzVar.b;
                        int i4 = dzVar.c;
                        byte b3 = dzVar.d;
                        String file5 = file4 != null ? file4.toString() : null;
                        fd4Var3.getClass();
                        fd4Var3.i(new cd4(fd4Var3, j8, i4, b3, file5, 0));
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    xc4.g(e3, false);
                    if (pm.H1(e3)) {
                        LaunchActivity.E(1);
                        i = -1;
                        j(-1, true);
                    } else {
                        i = -1;
                    }
                    if (!pm.I1(e3)) {
                        j(0, true);
                        return;
                    } else {
                        yda.h(this.I0);
                        j(i, true);
                        return;
                    }
                }
            }
            this.G0 = new File(this.R0, str6);
            if (this.X0) {
                this.H0 = new File(this.R0, str6.concat(".gz"));
            }
            if (this.m0) {
                File file6 = new File(a.b.getCacheDir(), str5.concat(".key"));
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file6, "rws");
                    long length = file6.length();
                    byte[] bArr = new byte[32];
                    this.r0 = bArr;
                    this.s0 = new byte[16];
                    if (length <= j || length % 48 != j) {
                        SecureRandom secureRandom = Utilities.b;
                        secureRandom.nextBytes(bArr);
                        secureRandom.nextBytes(this.s0);
                        randomAccessFile2.write(this.r0);
                        randomAccessFile2.write(this.s0);
                        z = true;
                    } else {
                        randomAccessFile2.read(bArr, 0, 32);
                        randomAccessFile2.read(this.s0, 0, 16);
                        z = false;
                    }
                    try {
                        try {
                            randomAccessFile2.getChannel().close();
                        } catch (Exception e4) {
                            xc4.g(e4, true);
                        }
                        randomAccessFile2.close();
                        i2 = 1;
                    } catch (Exception e5) {
                        e = e5;
                        i2 = 1;
                        if (pm.H1(e)) {
                            LaunchActivity.E(1);
                            xc4.g(e, false);
                        } else if (pm.I1(e)) {
                            yda.h(this.I0);
                            xc4.g(e, false);
                        } else {
                            xc4.g(e, true);
                        }
                        zArr = new boolean[i2];
                        zArr[0] = false;
                        if (this.B) {
                        }
                        z2 = z;
                        zArr2 = zArr;
                        str7 = str4;
                        j2 = 2;
                        if (str7 != null) {
                        }
                        if (this.U0 != null) {
                        }
                        if (this.G0.exists()) {
                        }
                        arrayList = this.M;
                        if (arrayList != null) {
                        }
                        if (i21.a) {
                        }
                        if (str2 != null) {
                        }
                        if (!this.y) {
                        }
                        qc4Var = this.f0;
                        if (qc4Var != null) {
                        }
                        RandomAccessFile randomAccessFile3 = new RandomAccessFile(this.G0, "rws");
                        this.N0 = randomAccessFile3;
                        j3 = this.Z;
                        if (j3 != 0) {
                        }
                        z3 = true;
                        i3 = 0;
                        if (this.N0 != null) {
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    z = false;
                }
            } else {
                i2 = 1;
                z = false;
            }
            zArr = new boolean[i2];
            zArr[0] = false;
            if (this.B || s2 == null) {
                z2 = z;
                zArr2 = zArr;
                str7 = str4;
                j2 = 2;
            } else {
                this.A = new File(this.R0, s2);
                try {
                    RandomAccessFile randomAccessFile4 = new RandomAccessFile(this.A, "rws");
                    this.v = randomAccessFile4;
                    long length2 = randomAccessFile4.length();
                    this.w = 1;
                    if (length2 > 1) {
                        zArr[0] = this.v.readByte() != 0;
                        long j9 = 1;
                        while (j9 < length2) {
                            if (length2 - j9 < 8) {
                                break;
                            }
                            long readLong = this.v.readLong();
                            if (length2 - (j9 + 8) < 8 || readLong < j) {
                                break;
                            }
                            j2 = 2;
                            try {
                                if (readLong <= this.a0) {
                                    long readLong2 = this.v.readLong();
                                    long j10 = j9 + 16;
                                    if (length2 - j10 >= readLong2) {
                                        zArr2 = zArr;
                                        if (readLong2 <= this.i0) {
                                            try {
                                                ac4 ac4Var = new ac4(j10, readLong2);
                                                long j11 = j10 + readLong2;
                                                this.v.seek(j11);
                                                if (length2 - j11 >= 24) {
                                                    long readLong3 = this.v.readLong();
                                                    this.E = readLong3;
                                                    if (readLong3 != j) {
                                                        z2 = z;
                                                        try {
                                                            str7 = str4;
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            str7 = str4;
                                                            xc4.g(e, false);
                                                            if (!this.y) {
                                                                this.A = null;
                                                                try {
                                                                    randomAccessFile = this.v;
                                                                    if (randomAccessFile != null) {
                                                                    }
                                                                } catch (Exception e8) {
                                                                    xc4.g(e8, true);
                                                                }
                                                            }
                                                            if (str7 != null) {
                                                            }
                                                            if (this.U0 != null) {
                                                            }
                                                            if (this.G0.exists()) {
                                                            }
                                                            arrayList = this.M;
                                                            if (arrayList != null) {
                                                            }
                                                            if (i21.a) {
                                                            }
                                                            if (str2 != null) {
                                                            }
                                                            if (!this.y) {
                                                                this.N = new ArrayList(this.M);
                                                            }
                                                            qc4Var = this.f0;
                                                            if (qc4Var != null) {
                                                            }
                                                            RandomAccessFile randomAccessFile32 = new RandomAccessFile(this.G0, "rws");
                                                            this.N0 = randomAccessFile32;
                                                            j3 = this.Z;
                                                            if (j3 != 0) {
                                                            }
                                                            z3 = true;
                                                            i3 = 0;
                                                            if (this.N0 != null) {
                                                            }
                                                        }
                                                        try {
                                                            this.G = this.C > this.a0 / 2 ? (byte) 2 : (byte) 1;
                                                            this.F = readLong3;
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            xc4.g(e, false);
                                                            if (!this.y) {
                                                            }
                                                            if (str7 != null) {
                                                            }
                                                            if (this.U0 != null) {
                                                            }
                                                            if (this.G0.exists()) {
                                                            }
                                                            arrayList = this.M;
                                                            if (arrayList != null) {
                                                            }
                                                            if (i21.a) {
                                                            }
                                                            if (str2 != null) {
                                                            }
                                                            if (!this.y) {
                                                            }
                                                            qc4Var = this.f0;
                                                            if (qc4Var != null) {
                                                            }
                                                            RandomAccessFile randomAccessFile322 = new RandomAccessFile(this.G0, "rws");
                                                            this.N0 = randomAccessFile322;
                                                            j3 = this.Z;
                                                            if (j3 != 0) {
                                                            }
                                                            z3 = true;
                                                            i3 = 0;
                                                            if (this.N0 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        z2 = z;
                                                        str7 = str4;
                                                    }
                                                    this.C = this.v.readLong();
                                                    this.D = this.v.readLong();
                                                    j9 = j11 + 24;
                                                    if (this.t == null) {
                                                        this.t = new HashMap();
                                                    }
                                                    if (this.u == null) {
                                                        this.u = new HashMap();
                                                    }
                                                    this.t.put(Long.valueOf(readLong), ac4Var);
                                                    this.u.put(Long.valueOf(readLong), 1);
                                                    this.x = (int) (this.x + readLong2);
                                                    this.w = (int) (readLong2 + 36 + this.w);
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
                    this.v.seek(this.w);
                } catch (Exception e12) {
                    e = e12;
                    z2 = z;
                    zArr2 = zArr;
                    str7 = str4;
                    j2 = 2;
                }
                if (!this.y && this.t == null) {
                    this.A = null;
                    randomAccessFile = this.v;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.getChannel().close();
                        } catch (Exception e13) {
                            xc4.g(e13, true);
                        }
                        this.v.close();
                        this.v = null;
                    }
                }
            }
            if (str7 != null) {
                this.K0 = new File(this.R0, str7);
                if (!this.G0.exists()) {
                    this.K0.delete();
                }
                try {
                    RandomAccessFile randomAccessFile5 = new RandomAccessFile(this.K0, "rws");
                    this.P0 = randomAccessFile5;
                    long length3 = randomAccessFile5.length();
                    if (length3 % 8 == 4) {
                        int readInt = this.P0.readInt();
                        if (readInt <= (length3 - 4) / j2) {
                            for (int i5 = 0; i5 < readInt; i5++) {
                                long readLong4 = this.P0.readLong();
                                long readLong5 = this.P0.readLong();
                                this.M.add(new bc4(readLong4, readLong5));
                                this.O.add(new bc4(readLong4, readLong5));
                            }
                        }
                    }
                } catch (Exception e14) {
                    Typeface typeface = pm.a;
                    xc4.g(e14, !((e14 instanceof FileNotFoundException) || (e14 instanceof EOFException)));
                }
            }
            if (this.U0 != null) {
                fd4 fd4Var4 = sc4.I(this.Q).d;
                File file7 = this.K0;
                ed4 ed4Var = this.U0;
                fd4Var4.getClass();
                byte b4 = 29;
                if (file7 != null && ed4Var != null) {
                    fd4Var4.i(new qu2(fd4Var4, file7, ed4Var, b4));
                }
                fd4 fd4Var5 = sc4.I(this.Q).d;
                File file8 = this.G0;
                ed4 ed4Var2 = this.U0;
                fd4Var5.getClass();
                if (file8 != null && ed4Var2 != null) {
                    fd4Var5.i(new qu2(fd4Var5, file8, ed4Var2, b4));
                }
            }
            if (this.G0.exists()) {
                ArrayList arrayList2 = this.M;
                if (arrayList2 != null && arrayList2.isEmpty()) {
                    this.M.add(new bc4(0L, this.a0));
                    this.O.add(new bc4(0L, this.a0));
                }
            } else {
                File file9 = this.G0;
                if (z2) {
                    file9.delete();
                } else {
                    long length4 = file9.length();
                    if (str2 == null || length4 % this.i0 == j) {
                        long j12 = j;
                        long length5 = this.G0.length();
                        int i6 = this.i0;
                        long j13 = i6;
                        long j14 = length5 / j13;
                        if ((length5 ^ j13) < j12 && j13 * j14 != length5) {
                            j14--;
                        }
                        long j15 = j14 * i6;
                        this.Z = j15;
                        this.P = j15;
                    } else {
                        this.P = j;
                    }
                    ArrayList arrayList3 = this.M;
                    if (arrayList3 != null && arrayList3.isEmpty()) {
                        this.M.add(new bc4(this.Z, this.a0));
                        this.O.add(new bc4(this.Z, this.a0));
                    }
                }
            }
            arrayList = this.M;
            if (arrayList != null) {
                this.Z = this.a0;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    bc4 bc4Var = (bc4) this.M.get(i7);
                    this.Z -= bc4Var.b - bc4Var.a;
                }
                this.P = this.Z;
            }
            if (i21.a) {
                boolean z8 = this.y;
                File file10 = this.G0;
                if (z8) {
                    xc4.b("start preloading file to temp = " + file10);
                } else {
                    StringBuilder sb2 = new StringBuilder("start loading file to temp = ");
                    sb2.append(file10);
                    sb2.append(" final = ");
                    sb2.append(this.I0);
                    sb2.append(" priority");
                    b50.q(this.T0, sb2);
                }
            }
            if (str2 != null) {
                this.J0 = new File(this.R0, str2);
                try {
                    this.O0 = new RandomAccessFile(this.J0, "rws");
                    if (this.Z != 0 && !z2) {
                        long length6 = this.J0.length();
                        if (length6 <= 0 || length6 % 64 != 0) {
                            this.Z = 0L;
                            this.P = 0L;
                        } else {
                            this.O0.read(this.h0, 0, 64);
                        }
                    }
                } catch (Exception e15) {
                    this.Z = 0L;
                    this.P = 0L;
                    if (pm.H1(e15)) {
                        LaunchActivity.E(1);
                        xc4.g(e15, false);
                    } else if (pm.I1(e15)) {
                        yda.h(this.I0);
                        xc4.g(e15, false);
                    } else {
                        xc4.g(e15, true);
                    }
                }
            }
            if (!this.y && this.Z != 0 && this.a0 > 0 && this.M != null) {
                this.N = new ArrayList(this.M);
            }
            qc4Var = this.f0;
            if (qc4Var != null) {
                long j16 = this.Z;
                long j17 = this.a0;
                if (j16 != j17 && j17 > 0) {
                    qc4Var.a(this, j16, j17);
                }
            }
            try {
                RandomAccessFile randomAccessFile3222 = new RandomAccessFile(this.G0, "rws");
                this.N0 = randomAccessFile3222;
                j3 = this.Z;
                if (j3 != 0) {
                    randomAccessFile3222.seek(j3);
                }
                z3 = true;
                i3 = 0;
            } catch (Exception e16) {
                i3 = 0;
                xc4.g(e16, false);
                z3 = true;
                if (pm.H1(e16)) {
                    LaunchActivity.E(1);
                    j(-1, true);
                    return;
                } else if (pm.I1(e16)) {
                    yda.h(this.I0);
                    xc4.g(e16, false);
                    j(-1, true);
                    return;
                }
            }
            if (this.N0 != null) {
                j(i3, z3);
                return;
            } else {
                this.R = z3;
                Utilities.d.b(new yw3(this, zArr2, (byte) 20));
                return;
            }
        }
        rzb rzbVar = this.U;
        long j18 = rzbVar.volume_id;
        j = 0;
        if (j18 == 0 || rzbVar.local_id == 0) {
            int i8 = this.S;
            if (i8 == 0 || rzbVar.id == 0) {
                j(0, true);
                return;
            }
            if (this.m0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i8);
                sb3.append("_");
                s3 = tm6.s(sb3, this.U.id, ".temp.enc");
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.S);
                sb4.append("_");
                sb4.append(this.U.id);
                k = b50.k(sb4, this.M0, ".enc");
                if (this.g0 != null) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this.S);
                    sb5.append("_");
                    s4 = tm6.s(sb5, this.U.id, "_64.iv.enc");
                    str5 = k;
                }
                str5 = k;
                s2 = null;
                str4 = null;
                str6 = s3;
                str2 = null;
                this.D0 = new ArrayList(this.j0);
                this.E0 = new ArrayList();
                this.F0 = new ArrayList(this.j0 - 1);
                this.X = (byte) 1;
                obj = this.o0;
                if (!(obj instanceof i1d)) {
                }
                exists = file.exists();
                this.L0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i8);
                sb6.append("_");
                s = tm6.s(sb6, this.U.id, ".temp");
                str = this.S + "_" + this.U.id + this.M0;
                if (this.g0 != null) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(this.S);
                    sb7.append("_");
                    str2 = tm6.s(sb7, this.U.id, "_64.iv");
                } else {
                    str2 = null;
                }
                if (this.M != null) {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(this.S);
                    sb8.append("_");
                    str3 = tm6.s(sb8, this.U.id, "_64.pt");
                } else {
                    str3 = null;
                }
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.S);
                sb9.append("_");
                s2 = tm6.s(sb9, this.U.id, "_64.preload");
                str4 = str3;
                str5 = str;
                str6 = s;
                this.D0 = new ArrayList(this.j0);
                this.E0 = new ArrayList();
                this.F0 = new ArrayList(this.j0 - 1);
                this.X = (byte) 1;
                obj = this.o0;
                if (!(obj instanceof i1d)) {
                }
                exists = file.exists();
                this.L0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            }
        } else {
            int i9 = this.S;
            if (i9 == Integer.MIN_VALUE || j18 == -2147483648L || i9 == 0) {
                j(0, true);
                return;
            }
            boolean z9 = this.m0;
            long j19 = rzbVar.volume_id;
            if (z9) {
                StringBuilder sb10 = new StringBuilder();
                sb10.append(j19);
                sb10.append("_");
                s3 = dja.k(sb10, this.U.local_id, ".temp.enc");
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.U.volume_id);
                sb11.append("_");
                sb11.append(this.U.local_id);
                sb11.append(".");
                k = b50.k(sb11, this.M0, ".enc");
                if (this.g0 != null) {
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(this.U.volume_id);
                    sb12.append("_");
                    s4 = dja.k(sb12, this.U.local_id, "_64.iv.enc");
                    str5 = k;
                }
                str5 = k;
                s2 = null;
                str4 = null;
                str6 = s3;
                str2 = null;
                this.D0 = new ArrayList(this.j0);
                this.E0 = new ArrayList();
                this.F0 = new ArrayList(this.j0 - 1);
                this.X = (byte) 1;
                obj = this.o0;
                if (!(obj instanceof i1d)) {
                }
                exists = file.exists();
                this.L0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            } else {
                StringBuilder sb13 = new StringBuilder();
                sb13.append(j19);
                sb13.append("_");
                s = dja.k(sb13, this.U.local_id, ".temp");
                str = this.U.volume_id + "_" + this.U.local_id + "." + this.M0;
                if (this.g0 != null) {
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append(this.U.volume_id);
                    sb14.append("_");
                    str2 = dja.k(sb14, this.U.local_id, "_64.iv");
                } else {
                    str2 = null;
                }
                if (this.M != null) {
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(this.U.volume_id);
                    sb15.append("_");
                    str3 = dja.k(sb15, this.U.local_id, "_64.pt");
                } else {
                    str3 = null;
                }
                StringBuilder sb16 = new StringBuilder();
                sb16.append(this.U.volume_id);
                sb16.append("_");
                s2 = dja.k(sb16, this.U.local_id, "_64.preload");
                str4 = str3;
                str5 = str;
                str6 = s;
                this.D0 = new ArrayList(this.j0);
                this.E0 = new ArrayList();
                this.F0 = new ArrayList(this.j0 - 1);
                this.X = (byte) 1;
                obj = this.o0;
                if (!(obj instanceof i1d)) {
                }
                exists = file.exists();
                this.L0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            }
        }
        s2 = null;
        str4 = null;
        str6 = s3;
        str2 = s4;
        this.D0 = new ArrayList(this.j0);
        this.E0 = new ArrayList();
        this.F0 = new ArrayList(this.j0 - 1);
        this.X = (byte) 1;
        obj = this.o0;
        if (!(obj instanceof i1d)) {
        }
        exists = file.exists();
        this.L0 = exists;
        if (exists) {
        }
        if (!exists) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0102, code lost:
    
        if ("speech_model".equals(r2) != false) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(int i) {
        int i2;
        int max;
        int i3;
        byte b;
        long j;
        int i4;
        long j2;
        long j3;
        TLMethod<?> tLMethod;
        byte b2;
        long j4;
        rzb rzbVar;
        byte b3;
        HashMap hashMap;
        ac4 ac4Var;
        ArrayList arrayList;
        long j5;
        boolean z;
        Pair m;
        Pair m2;
        dc4 dc4Var = this;
        Utilities.d.a(dc4Var.h);
        boolean z2 = i21.a;
        byte b4 = 1;
        if (dc4Var.X == 5) {
            dc4Var.X = (byte) 1;
        }
        if (dc4Var.Y || dc4Var.y0 || dc4Var.X != 1 || dc4Var.z0) {
            return;
        }
        long j6 = 0;
        if (dc4Var.j || dc4Var.d0 != 0 || dc4Var.K || dc4Var.F0.size() + dc4Var.D0.size() < dc4Var.j0) {
            if (dc4Var.y) {
                if (dc4Var.P > 2097152) {
                    return;
                }
                if (dc4Var.G != 0 && dc4Var.D0.size() > 0) {
                    return;
                }
            }
            ?? r10 = 0;
            if (dc4Var.j) {
                max = Math.max(0, dc4Var.j0 - dc4Var.D0.size());
            } else {
                if (dc4Var.d0 != 0 || dc4Var.K || ((dc4Var.y && dc4Var.G == 0) || dc4Var.a0 <= 0)) {
                    i2 = 1;
                    if (!dc4Var.A0) {
                        ud4 n = ud4.n(dc4Var.Q);
                        Object obj = dc4Var.o0;
                        Object[] objArr = {dc4Var.U, dc4Var};
                        Pair p = ud4.p(objArr, obj);
                        if (p != null) {
                            rzb rzbVar2 = (rzb) p.first;
                            String str = (String) p.second;
                            String o = ud4.o(obj);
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
                                rd4 b5 = n.b(str);
                                if (b5 == null || (m2 = n.m(rzbVar2, o, b5.a, objArr)) == null) {
                                    rd4 b6 = n.b(o);
                                    if (b6 != null && (m = n.m(rzbVar2, null, b6.a, objArr)) != null) {
                                        z = ud4.w((byte[]) m.first, (rzb) m.second, rzbVar2, objArr);
                                    }
                                } else {
                                    z = ud4.w((byte[]) m2.first, (rzb) m2.second, rzbVar2, objArr);
                                }
                                if (z) {
                                    xc4.b(dc4Var.r + " before download updated file ref from file ref cache!");
                                }
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    }
                    i3 = 0;
                    dc4 dc4Var2 = dc4Var;
                    while (i3 < i2) {
                        if (!dc4Var2.y) {
                            b = b4;
                            j = j6;
                            ArrayList arrayList2 = dc4Var2.O;
                            if (arrayList2 != null) {
                                long j7 = dc4Var2.d0;
                                if (j7 == j) {
                                    j7 = dc4Var2.c0;
                                }
                                if (dc4Var2.t0) {
                                    j7 = (j7 / 131072) << 17;
                                }
                                int size = arrayList2.size();
                                int i5 = r10;
                                long j8 = Long.MAX_VALUE;
                                long j9 = Long.MAX_VALUE;
                                while (true) {
                                    if (i5 >= size) {
                                        i4 = i2;
                                        j3 = Long.MAX_VALUE;
                                        j7 = j8;
                                        break;
                                    }
                                    bc4 bc4Var = (bc4) dc4Var2.O.get(i5);
                                    if (j7 != j) {
                                        j3 = Long.MAX_VALUE;
                                        long j10 = bc4Var.a;
                                        i4 = i2;
                                        if (j10 <= j7 && bc4Var.b > j7) {
                                            j9 = Long.MAX_VALUE;
                                            break;
                                        } else if (j7 < j10 && j10 < j8) {
                                            j8 = j10;
                                        }
                                    } else {
                                        i4 = i2;
                                    }
                                    j9 = Math.min(j9, bc4Var.a);
                                    i5++;
                                    i2 = i4;
                                }
                                if (j7 != j3) {
                                    j2 = j7;
                                } else {
                                    if (j9 == j3) {
                                        boolean z3 = i21.a;
                                        return;
                                    }
                                    j2 = j9;
                                }
                            } else {
                                i4 = i2;
                                j2 = dc4Var2.P;
                            }
                        } else {
                            if (dc4Var2.G != 0 && dc4Var2.F <= j6) {
                                boolean z4 = i21.a;
                                return;
                            }
                            j2 = dc4Var2.C;
                            if (j2 == -1) {
                                int i6 = (TLObject.FLAG_21 / dc4Var2.i0) + 2;
                                long j11 = j6;
                                while (true) {
                                    if (i6 == 0) {
                                        b = b4;
                                        j = j6;
                                        j2 = j11;
                                        break;
                                    }
                                    if (!dc4Var2.u.containsKey(Long.valueOf(j11))) {
                                        j2 = j11;
                                        b = b4;
                                        j = j6;
                                        break;
                                    }
                                    long j12 = dc4Var2.i0;
                                    j11 += j12;
                                    long j13 = dc4Var2.a0;
                                    if (j11 > j13) {
                                        j2 = j11;
                                        b = b4;
                                        j = j6;
                                        break;
                                    }
                                    byte b7 = b4;
                                    if (dc4Var2.G == 2) {
                                        j5 = j6;
                                        if (j11 == (r4 << 3)) {
                                            j11 = ((j13 - 1048576) / j12) * j12;
                                        }
                                    } else {
                                        j5 = j6;
                                    }
                                    i6--;
                                    b4 = b7;
                                    j6 = j5;
                                }
                                b4 = r10;
                                if (b4 == 0 && dc4Var2.D0.isEmpty()) {
                                    dc4Var2.k(r10, r10, r10);
                                }
                            } else {
                                b = b4;
                                j = j6;
                            }
                            HashMap hashMap2 = dc4Var2.u;
                            if (hashMap2 == null) {
                                hashMap2 = new HashMap();
                                dc4Var2.u = hashMap2;
                            }
                            hashMap2.put(Long.valueOf(j2), Integer.valueOf(b));
                            boolean z5 = i21.a;
                            StringBuilder o2 = qm8.o(j2, "start next preload from ", " size ");
                            o2.append(dc4Var2.a0);
                            o2.append(" for ");
                            o2.append(dc4Var2.A);
                            xc4.b(o2.toString());
                            dc4Var2.F -= dc4Var2.i0;
                            i4 = i2;
                        }
                        int i7 = dc4Var2.J;
                        if (i7 > 0 && j2 >= i7 && dc4Var2.j && dc4Var2.T0 < 3) {
                            boolean z6 = i21.a;
                            return;
                        }
                        long j14 = dc4Var2.a0;
                        if (j14 > j && j2 > j && j2 >= j14) {
                            boolean z7 = i21.a;
                            return;
                        }
                        boolean z8 = dc4Var2.t0;
                        int i8 = dc4Var2.i0;
                        if (z8) {
                            if (i8 > 131072) {
                                long j15 = i8;
                                if (j2 % j15 == j) {
                                    if (dc4Var2.O != null) {
                                        long min = Math.min(j14, j15 + j2);
                                        for (int i9 = 0; i9 < dc4Var2.O.size(); i9++) {
                                            bc4 bc4Var2 = (bc4) dc4Var2.O.get(i9);
                                            if (bc4Var2.a <= j2 && bc4Var2.b >= min) {
                                                i8 = dc4Var2.i0;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            i8 = 131072;
                        }
                        int i10 = i8;
                        if (!dc4Var2.y && (arrayList = dc4Var2.O) != null) {
                            dc4Var2.a(j2, i10 + j2, arrayList, false);
                            boolean z9 = i21.a;
                        }
                        long j16 = dc4Var2.a0;
                        boolean z10 = (j16 <= j || i3 == i4 + (-1) || (j16 > j && ((long) i10) + j2 >= j16)) ? b : 0;
                        int i11 = i == -1 ? ((dc4Var2.k0 & (dc4Var2.g - 1)) << 16) | 2 : i;
                        int i12 = dc4Var2.S0 ? 32 : 0;
                        if (dc4Var2.f) {
                            i12 = j16 < 20480 ? i12 | 393216 : 262144 | i12;
                        }
                        if (dc4Var2.t0) {
                            mne mneVar = new mne();
                            mneVar.file_token = dc4Var2.w0;
                            mneVar.offset = j2;
                            mneVar.limit = i10;
                            i12 |= 1;
                            tLMethod = mneVar;
                        } else if (dc4Var2.V != null) {
                            pne pneVar = new pne();
                            pneVar.location = dc4Var2.V;
                            pneVar.offset = (int) j2;
                            pneVar.limit = i10;
                            tLMethod = pneVar;
                        } else {
                            one oneVar = new one();
                            oneVar.location = dc4Var2.U;
                            oneVar.offset = j2;
                            oneVar.limit = i10;
                            oneVar.cdn_supported = !dc4Var2.y;
                            tLMethod = oneVar;
                        }
                        TLMethod<?> tLMethod2 = tLMethod;
                        dc4Var2.P += i10;
                        cc4 cc4Var = new cc4();
                        dc4Var2.D0.add(cc4Var);
                        cc4Var.e = j2;
                        cc4Var.c = i10;
                        boolean z11 = dc4Var2.t0;
                        cc4Var.j = z11;
                        cc4Var.i = dc4Var2.e;
                        cc4Var.d = i11;
                        if (!z11 && !dc4Var2.y && dc4Var2.B && dc4Var2.v != null && (hashMap = dc4Var2.t) != null && (ac4Var = (ac4) hashMap.get(Long.valueOf(j2))) != null) {
                            cc4Var.f = new jud();
                            try {
                                boolean z12 = i21.a;
                            } catch (Exception unused) {
                            }
                            if (ac4Var.b > 2147483647L) {
                                b2 = 0;
                                throw new RuntimeException("cast long to integer");
                            }
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer((int) ac4Var.b);
                            dc4Var2.v.seek(ac4Var.a);
                            dc4Var2.v.getChannel().read(nativeByteBuffer.buffer);
                            b2 = 0;
                            try {
                                nativeByteBuffer.buffer.position(0);
                                cc4Var.f.bytes = nativeByteBuffer;
                                Utilities.d.b(new wb4(dc4Var2, cc4Var, b2));
                                b3 = b;
                                j4 = j;
                            } catch (Exception unused2) {
                            }
                            i3++;
                            j6 = j4;
                            i2 = i4;
                            r10 = b2;
                            b4 = b3;
                            dc4Var2 = dc4Var2;
                            if (dc4Var2.d0 == j) {
                                boolean z13 = i21.a;
                                qm8.r(dc4Var2.d0, new StringBuilder("frame get offset = "));
                                j4 = j;
                                dc4Var2.d0 = j4;
                                dc4Var2.e0 = cc4Var;
                            } else {
                                j4 = j;
                            }
                            rzbVar = dc4Var2.U;
                            if ((rzbVar instanceof wzb) || ((wzb) rzbVar).photo_id != j4) {
                                cc4Var.i = dc4Var2.e;
                                if (i21.a) {
                                    cc4Var.b = System.currentTimeMillis();
                                }
                                int i13 = i12 | 2048;
                                int i14 = !dc4Var2.t0 ? dc4Var2.x0 : dc4Var2.S;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dc4Var2.Q);
                                Object obj2 = dc4Var2;
                                int i15 = i11;
                                dc4Var2 = obj2;
                                int sendRequestSync = connectionsManager.sendRequestSync(tLMethod2, new pl3(obj2, cc4Var, i14, i15, tLMethod2, (byte) 2), null, null, i13, i14, i15, z10);
                                cc4Var.a = sendRequestSync;
                                if (i21.a) {
                                    StringBuilder sb = new StringBuilder("debug_loading: ");
                                    sb.append(dc4Var2.I0.getName());
                                    sb.append(" dc=");
                                    sb.append(i14);
                                    sb.append(" send reqId ");
                                    sb.append(cc4Var.a);
                                    sb.append(" offset=");
                                    sb.append(cc4Var.e);
                                    sb.append(" conType=");
                                    sb.append(i15);
                                    sb.append(" priority=");
                                    b50.q(dc4Var2.T0, sb);
                                }
                                b3 = b;
                                pm.h3(new vb4(dc4Var2, sendRequestSync, b3));
                                dc4Var2.k0 += b3;
                            } else {
                                dc4Var2.p(cc4Var);
                                b3 = b;
                            }
                            i3++;
                            j6 = j4;
                            i2 = i4;
                            r10 = b2;
                            b4 = b3;
                            dc4Var2 = dc4Var2;
                        }
                        b2 = 0;
                        if (dc4Var2.d0 == j) {
                        }
                        rzbVar = dc4Var2.U;
                        if (rzbVar instanceof wzb) {
                        }
                        cc4Var.i = dc4Var2.e;
                        if (i21.a) {
                        }
                        int i132 = i12 | 2048;
                        int i142 = !dc4Var2.t0 ? dc4Var2.x0 : dc4Var2.S;
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(dc4Var2.Q);
                        Object obj22 = dc4Var2;
                        int i152 = i11;
                        dc4Var2 = obj22;
                        int sendRequestSync2 = connectionsManager2.sendRequestSync(tLMethod2, new pl3(obj22, cc4Var, i142, i152, tLMethod2, (byte) 2), null, null, i132, i142, i152, z10);
                        cc4Var.a = sendRequestSync2;
                        if (i21.a) {
                        }
                        b3 = b;
                        pm.h3(new vb4(dc4Var2, sendRequestSync2, b3));
                        dc4Var2.k0 += b3;
                        i3++;
                        j6 = j4;
                        i2 = i4;
                        r10 = b2;
                        b4 = b3;
                        dc4Var2 = dc4Var2;
                    }
                }
                max = Math.max(0, (dc4Var.j0 - dc4Var.D0.size()) - (dc4Var.f ? dc4Var.F0.size() : 0));
            }
            i2 = max;
            if (!dc4Var.A0) {
            }
            i3 = 0;
            dc4 dc4Var22 = dc4Var;
            while (i3 < i2) {
            }
        }
    }

    public final void t() {
        boolean z = !rd7.w1(this.Q).r4.L0.f && this.a0 > 0 && this.g0 == null && !this.m0 && !this.y && this.J == 0;
        this.f = z;
        if (z) {
            boolean p = yhf.h(this.Q).p();
            this.g = p ? (byte) 8 : (byte) 2;
            this.j0 = ((p ? 16 : 2) << 20) / this.i0;
        }
    }

    public final void u() {
        if ((this.J > 0 || rd7.w1(this.Q).r4.j3.f) && !this.e) {
            this.o = TLObject.FLAG_19;
            this.p = (byte) 8;
            this.q = (byte) 8;
        } else {
            this.o = 131072;
            this.p = (byte) 4;
            this.q = (byte) 4;
        }
        if (this.j) {
            this.o = 131072;
            this.q = (byte) 8;
        }
    }

    public dc4(cy9 cy9Var) {
        this.g = (byte) 2;
        this.h = new tb4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new tb4(this, (byte) 4);
        u();
        tzb tzbVar = new tzb((byte) 1);
        this.U = tzbVar;
        ktc ktcVar = cy9Var.b;
        tzbVar.id = ktcVar.id;
        tzbVar.access_hash = ktcVar.access_hash;
        this.S = ktcVar.dc_id;
        this.a0 = ktcVar.size;
        this.n0 = true;
        this.Y0 = 67108864;
        this.M0 = ".jpg";
    }

    public dc4(int i, k6g k6gVar) {
        this.g = (byte) 2;
        this.h = new tb4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new tb4(this, (byte) 4);
        u();
        this.Q = i;
        this.W = k6gVar;
        this.V = k6gVar.b;
        this.a0 = k6gVar.d;
        int i2 = rd7.w1(i).x3;
        this.S = i2;
        this.T = i2;
        String J = sc4.J(k6gVar.e);
        if (k6gVar.e.startsWith("image/")) {
            this.Y0 = 16777216;
        } else if (k6gVar.e.equals("audio/ogg")) {
            this.Y0 = ConnectionsManager.FileTypeAudio;
        } else if (k6gVar.e.startsWith("video/")) {
            this.Y0 = 33554432;
        } else {
            this.Y0 = 67108864;
        }
        this.n0 = true;
        this.M0 = uo5.x(k6gVar.a, J);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dc4(vo5 vo5Var, Object obj, String str, long j) {
        rzb szbVar;
        this.g = (byte) 2;
        Object[] objArr = 0;
        this.h = new tb4(this, 0 == true ? 1 : 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new tb4(this, (byte) 4);
        u();
        this.o0 = obj;
        this.j = obj instanceof k0d;
        this.U0 = sc4.G(obj);
        this.q0 = vo5Var.p == 2;
        if (vo5Var.c != null) {
            tzb tzbVar = new tzb(objArr == true ? 1 : 0);
            this.U = tzbVar;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = vo5Var.f;
            long j2 = tL_fileLocationToBeDeprecated.volume_id;
            tzbVar.id = j2;
            tzbVar.volume_id = j2;
            tzbVar.local_id = tL_fileLocationToBeDeprecated.local_id;
            tzbVar.access_hash = vo5Var.e;
            byte[] bArr = new byte[32];
            this.h0 = bArr;
            System.arraycopy(vo5Var.d, 0, bArr, 0, 32);
            this.g0 = vo5Var.c;
        } else if (vo5Var.n != null) {
            wzb wzbVar = new wzb();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = vo5Var.f;
            long j3 = tL_fileLocationToBeDeprecated2.volume_id;
            wzbVar.id = j3;
            wzbVar.volume_id = j3;
            wzbVar.local_id = tL_fileLocationToBeDeprecated2.local_id;
            wzbVar.photo_id = vo5Var.s;
            wzbVar.big = vo5Var.m == 0;
            wzbVar.peer = vo5Var.n;
            this.U = wzbVar;
        } else if (vo5Var.o != null) {
            yzb yzbVar = new yzb();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = vo5Var.f;
            long j4 = tL_fileLocationToBeDeprecated3.volume_id;
            yzbVar.id = j4;
            yzbVar.volume_id = j4;
            yzbVar.local_id = tL_fileLocationToBeDeprecated3.local_id;
            yzbVar.thumb_version = vo5Var.q;
            yzbVar.stickerset = vo5Var.o;
            this.U = yzbVar;
        } else if (vo5Var.u != null) {
            if (vo5Var.s != 0) {
                szbVar = new xzb();
                this.U = szbVar;
                szbVar.id = vo5Var.s;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated4 = vo5Var.f;
                szbVar.volume_id = tL_fileLocationToBeDeprecated4.volume_id;
                szbVar.local_id = tL_fileLocationToBeDeprecated4.local_id;
                szbVar.access_hash = vo5Var.e;
                szbVar.file_reference = vo5Var.b;
                szbVar.thumb_size = vo5Var.u;
                if (vo5Var.p == 2) {
                    this.n0 = true;
                }
            } else {
                szbVar = new szb();
                this.U = szbVar;
                szbVar.id = vo5Var.t;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated5 = vo5Var.f;
                szbVar.volume_id = tL_fileLocationToBeDeprecated5.volume_id;
                szbVar.local_id = tL_fileLocationToBeDeprecated5.local_id;
                szbVar.access_hash = vo5Var.e;
                szbVar.file_reference = vo5Var.b;
                szbVar.thumb_size = vo5Var.u;
            }
            if (szbVar.file_reference == null) {
                szbVar.file_reference = new byte[0];
            }
        } else {
            uzb uzbVar = new uzb();
            this.U = uzbVar;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated6 = vo5Var.f;
            uzbVar.volume_id = tL_fileLocationToBeDeprecated6.volume_id;
            uzbVar.local_id = tL_fileLocationToBeDeprecated6.local_id;
            uzbVar.secret = vo5Var.e;
            byte[] bArr2 = vo5Var.b;
            uzbVar.file_reference = bArr2;
            if (bArr2 == null) {
                uzbVar.file_reference = new byte[0];
            }
            this.n0 = true;
        }
        byte b = vo5Var.p;
        this.X0 = b == 1 || b == 3;
        int i = vo5Var.a;
        this.S = i;
        this.T = i;
        this.Y0 = 16777216;
        this.a0 = j;
        this.M0 = str == null ? "jpg" : str;
    }
}
