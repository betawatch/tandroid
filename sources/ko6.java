// default package

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ko6 {
    public static final uq3 q = do6.a();
    public static final AtomicLong r = new AtomicLong();
    public final int a;
    public final jo6 b;
    public final long c;
    public final int d;
    public final File e;
    public final File f;
    public volatile TLRPC.Document g;
    public RandomAccessFile h;
    public final BitSet i;
    public boolean k;
    public int l;
    public byte[] m;
    public byte[] n;
    public byte[] o;
    public final HashMap j = new HashMap();
    public final HashMap p = new HashMap();

    public ko6(int i, File file, TLRPC.Document document, jo6 jo6Var) {
        BitSet bitSet;
        this.a = i;
        this.g = document;
        this.b = jo6Var;
        long j = document.size;
        this.c = j;
        this.d = (int) ((32767 + j) / 32768);
        File file2 = new File(file, zo6.r(new StringBuilder(), document.id, ".bin"));
        this.e = file2;
        File file3 = new File(file, zo6.r(new StringBuilder(), document.id, ".mask32"));
        this.f = file3;
        if (file2.exists() && file2.length() == j && file3.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "r");
                try {
                    byte[] bArr = new byte[(int) randomAccessFile.length()];
                    randomAccessFile.readFully(bArr);
                    bitSet = BitSet.valueOf(bArr);
                    randomAccessFile.close();
                } finally {
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            this.i = bitSet;
        }
        bitSet = new BitSet(this.d);
        this.i = bitSet;
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cyb cybVar = (cyb) obj;
                this.p.put(Long.valueOf(cybVar.offset), cybVar.hash);
            }
        }
    }

    public final synchronized void b() {
        RandomAccessFile randomAccessFile = this.h;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
            this.h = null;
        }
    }

    public final void c(int i, int i2) {
        int i3;
        int i4 = 0;
        while (true) {
            io6[] io6VarArr = new io6[(i2 - i) + 1];
            synchronized (this) {
                i3 = 0;
                for (int i5 = i; i5 <= i2; i5++) {
                    if (!this.i.get(i5)) {
                        io6 io6Var = (io6) this.j.get(Integer.valueOf(i5));
                        if (io6Var == null) {
                            io6Var = new io6(i5);
                            this.j.put(Integer.valueOf(i5), io6Var);
                            if (this.k) {
                                l(io6Var);
                            }
                            h(io6Var);
                        }
                        io6VarArr[i3] = io6Var;
                        i3++;
                    }
                }
            }
            if (i3 == 0) {
                return;
            }
            String str = null;
            for (int i6 = 0; i6 < i3; i6++) {
                try {
                    if (!io6VarArr[i6].f.await(60L, TimeUnit.SECONDS)) {
                        str = "TIMEOUT";
                        synchronized (this) {
                            io6 io6Var2 = io6VarArr[i6];
                            io6Var2.e = false;
                            j(io6Var2);
                        }
                    }
                    if (io6VarArr[i6].g != null && str == null) {
                        str = io6VarArr[i6].g;
                    }
                } catch (InterruptedException unused) {
                    qf6.o("interrupted");
                    return;
                }
            }
            if (str != null) {
                if (i4 + 1 >= 4) {
                    qf6.o(str);
                    return;
                }
                if (nf4.r(str)) {
                    k(this.b.d(this.g));
                } else if (str.startsWith("FLOOD_WAIT_") || str.startsWith("FLOOD_PREMIUM_WAIT_")) {
                    if (Utilities.A(str).intValue() > 30) {
                        qf6.o(str);
                        return;
                    } else {
                        try {
                            Thread.sleep(Math.max(1, r2) * 1000);
                        } catch (InterruptedException unused2) {
                            qf6.o("interrupted");
                            return;
                        }
                    }
                } else if (!"TIMEOUT".equals(str) && !str.startsWith("RETRY")) {
                    qf6.o(str);
                    return;
                }
            }
            i4++;
        }
    }

    public final void d(io6 io6Var, String str) {
        io6Var.g = str;
        io6Var.e = false;
        j(io6Var);
        io6Var.f.countDown();
    }

    public final void e(io6 io6Var, TLObject tLObject, TLObject tLObject2, jxb jxbVar) {
        byte[] bArr;
        synchronized (this) {
            if (io6Var.e) {
                if (jxbVar != null) {
                    if ((tLObject instanceof ene) && "FILE_TOKEN_INVALID".equals(jxbVar.text)) {
                        this.k = false;
                        h(io6Var);
                        return;
                    }
                    String str = jxbVar.text;
                    if (str == null) {
                        str = "ERROR_" + jxbVar.code;
                    }
                    d(io6Var, str);
                    return;
                }
                if (tLObject2 instanceof fud) {
                    fud fudVar = (fud) tLObject2;
                    byte[] bArr2 = fudVar.encryption_key;
                    if (bArr2 == null || bArr2.length != 32 || (bArr = fudVar.encryption_iv) == null || bArr.length != 16) {
                        d(io6Var, "BAD_CDN_REDIRECT");
                        return;
                    }
                    this.k = true;
                    this.l = fudVar.dc_id;
                    this.m = fudVar.file_token;
                    this.n = bArr2;
                    this.o = bArr;
                    this.p.clear();
                    a(fudVar.file_hashes);
                    l(io6Var);
                    h(io6Var);
                } else if (tLObject2 instanceof cud) {
                    ine ineVar = new ine();
                    ineVar.file_token = this.m;
                    ineVar.request_token = ((cud) tLObject2).request_token;
                    ConnectionsManager.getInstance(this.a).sendRequest(ineVar, new sy3(this, io6Var, (byte) 25), null, null, 0, this.g.dc_id, 1, true);
                } else if (tLObject2 instanceof eud) {
                    NativeByteBuffer nativeByteBuffer = ((eud) tLObject2).bytes;
                    byte[] bArr3 = new byte[nativeByteBuffer.limit()];
                    nativeByteBuffer.buffer.position(0);
                    nativeByteBuffer.buffer.get(bArr3);
                    q.postRunnable(new ho6(this, io6Var, bArr3, (byte) 1));
                } else if (tLObject2 instanceof bud) {
                    NativeByteBuffer nativeByteBuffer2 = ((bud) tLObject2).bytes;
                    byte[] bArr4 = new byte[nativeByteBuffer2.limit()];
                    nativeByteBuffer2.buffer.position(0);
                    nativeByteBuffer2.buffer.get(bArr4);
                    q.postRunnable(new ho6(this, io6Var, bArr4, (byte) 2));
                } else {
                    d(io6Var, "UNEXPECTED_RESPONSE");
                }
            }
        }
    }

    public final RandomAccessFile f() {
        if (this.h == null) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.e, "rw");
            this.h = randomAccessFile;
            long length = randomAccessFile.length();
            long j = this.c;
            if (length != j) {
                this.h.setLength(j);
            }
        }
        return this.h;
    }

    public final byte[] g(int i, long j) {
        if (j >= 0 && i >= 0) {
            long j2 = i + j;
            if (j2 <= this.c) {
                byte[] bArr = new byte[i];
                if (i == 0) {
                    return bArr;
                }
                c((int) (j / 32768), (int) ((j2 - 1) / 32768));
                synchronized (this) {
                    RandomAccessFile f = f();
                    f.seek(j);
                    f.readFully(bArr);
                }
                return bArr;
            }
        }
        throw new IOException("range " + j + "+" + i + " out of " + this.c);
    }

    public final void h(io6 io6Var) {
        long j = io6Var.c;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a);
        if (this.k) {
            ene eneVar = new ene();
            eneVar.file_token = this.m;
            eneVar.offset = j;
            eneVar.limit = io6Var.d;
            connectionsManager.sendRequest(eneVar, new ub5(this, io6Var, eneVar, (byte) 11), null, null, 1, this.l, 2, true);
            return;
        }
        m1c m1cVar = new m1c();
        m1cVar.id = this.g.id;
        m1cVar.access_hash = this.g.access_hash;
        m1cVar.file_reference = this.g.file_reference != null ? this.g.file_reference : new byte[0];
        m1cVar.thumb_size = "";
        gne gneVar = new gne();
        gneVar.location = m1cVar;
        gneVar.offset = j;
        gneVar.limit = io6Var.d;
        gneVar.cdn_supported = true;
        connectionsManager.sendRequest(gneVar, new ub5(this, io6Var, gneVar, (byte) 12), null, null, 0, this.g.dc_id, 2, true);
    }

    public final void i(io6 io6Var, byte[] bArr, boolean z) {
        byte[] bArr2;
        long j = io6Var.c;
        int min = (int) Math.min(io6Var.d, this.c - j);
        if (bArr.length != min) {
            d(io6Var, "SHORT_BLOCK_" + bArr.length + "_" + min);
            return;
        }
        if (z) {
            byte[] copyOf = Arrays.copyOf(this.o, 16);
            copyOf[15] = (byte) (j / 16);
            copyOf[14] = (byte) (r8 >> 8);
            copyOf[13] = (byte) (r8 >> 16);
            copyOf[12] = (byte) (r8 >> 24);
            Utilities.aesCtrDecryptionByteArray(bArr, this.n, copyOf, 0, bArr.length, 0);
            byte[] bArr3 = (byte[]) this.p.get(Long.valueOf(j));
            if (bArr3 == null) {
                long j2 = io6Var.c;
                fne fneVar = new fne();
                fneVar.file_token = this.m;
                fneVar.offset = j2;
                ConnectionsManager.getInstance(this.a).sendRequest(fneVar, new lu0((Object) this, j2, (Object) io6Var, (Object) bArr, (byte) 3), null, null, 0, this.g.dc_id, 1, true);
                return;
            }
            try {
                bArr2 = MessageDigest.getInstance("SHA-256").digest(bArr);
            } catch (Exception unused) {
                bArr2 = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr2)) {
                qe4.d("map: cdn hash mismatch doc=" + this.g.id + " offset=" + j);
                this.k = false;
                d(io6Var, "RETRY_CDN_HASH");
                return;
            }
        }
        m(io6Var, bArr);
    }

    public final void j(io6 io6Var) {
        for (int i = io6Var.a; i <= io6Var.b; i++) {
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap = this.j;
            if (hashMap.get(valueOf) == io6Var) {
                hashMap.remove(Integer.valueOf(i));
            }
        }
    }

    public final void k(TLRPC.Document document) {
        if (document == null || document.id != this.g.id) {
            return;
        }
        this.g = document;
    }

    public final void l(io6 io6Var) {
        int i = (io6Var.a / 4) << 2;
        int min = Math.min(this.d - 1, i + 3);
        io6Var.a = i;
        io6Var.b = min;
        io6Var.c = i << 15;
        io6Var.d = 131072;
        while (i <= min) {
            if (!this.i.get(i)) {
                Integer valueOf = Integer.valueOf(i);
                HashMap hashMap = this.j;
                if (!hashMap.containsKey(valueOf)) {
                    hashMap.put(Integer.valueOf(i), io6Var);
                }
            }
            i++;
        }
    }

    public final void m(io6 io6Var, byte[] bArr) {
        BitSet bitSet = this.i;
        try {
            RandomAccessFile f = f();
            f.seek(io6Var.c);
            f.write(bArr);
            bitSet.set(io6Var.a, io6Var.b + 1);
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f, "rw");
            try {
                byte[] byteArray = bitSet.toByteArray();
                randomAccessFile.setLength(0L);
                randomAccessFile.write(byteArray);
                randomAccessFile.close();
                r.addAndGet(bArr.length);
                d(io6Var, null);
            } finally {
            }
        } catch (IOException e) {
            qe4.g(e, true);
            d(io6Var, "IO");
        }
    }
}
