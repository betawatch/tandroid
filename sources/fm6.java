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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fm6 {
    public static final lp3 q = yl6.a();
    public static final AtomicLong r = new AtomicLong();
    public final int a;
    public final em6 b;
    public final long c;
    public final int d;
    public final File e;
    public final File f;
    public volatile dsb g;
    public RandomAccessFile h;
    public final BitSet i;
    public boolean k;
    public int l;
    public byte[] m;
    public byte[] n;
    public byte[] o;
    public final HashMap j = new HashMap();
    public final HashMap p = new HashMap();

    public fm6(int i, File file, dsb dsbVar, em6 em6Var) {
        BitSet bitSet;
        this.a = i;
        this.g = dsbVar;
        this.b = em6Var;
        long j = dsbVar.size;
        this.c = j;
        this.d = (int) ((32767 + j) / 32768);
        File file2 = new File(file, tm6.s(new StringBuilder(), dsbVar.id, ".bin"));
        this.e = file2;
        File file3 = new File(file, tm6.s(new StringBuilder(), dsbVar.id, ".mask32"));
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
                xc4.g(e, true);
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
                uvb uvbVar = (uvb) obj;
                this.p.put(Long.valueOf(uvbVar.offset), uvbVar.hash);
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
            dm6[] dm6VarArr = new dm6[(i2 - i) + 1];
            synchronized (this) {
                i3 = 0;
                for (int i5 = i; i5 <= i2; i5++) {
                    if (!this.i.get(i5)) {
                        dm6 dm6Var = (dm6) this.j.get(Integer.valueOf(i5));
                        if (dm6Var == null) {
                            dm6Var = new dm6(i5);
                            this.j.put(Integer.valueOf(i5), dm6Var);
                            if (this.k) {
                                l(dm6Var);
                            }
                            h(dm6Var);
                        }
                        dm6VarArr[i3] = dm6Var;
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
                    if (!dm6VarArr[i6].f.await(60L, TimeUnit.SECONDS)) {
                        str = "TIMEOUT";
                        synchronized (this) {
                            dm6 dm6Var2 = dm6VarArr[i6];
                            dm6Var2.e = false;
                            j(dm6Var2);
                        }
                    }
                    if (dm6VarArr[i6].g != null && str == null) {
                        str = dm6VarArr[i6].g;
                    }
                } catch (InterruptedException unused) {
                    ld6.o("interrupted");
                    return;
                }
            }
            if (str != null) {
                if (i4 + 1 >= 4) {
                    ld6.o(str);
                    return;
                }
                if (ud4.r(str)) {
                    k(this.b.e(this.g));
                } else if (str.startsWith("FLOOD_WAIT_") || str.startsWith("FLOOD_PREMIUM_WAIT_")) {
                    if (Utilities.A(str).intValue() > 30) {
                        ld6.o(str);
                        return;
                    } else {
                        try {
                            Thread.sleep(Math.max(1, r2) * 1000);
                        } catch (InterruptedException unused2) {
                            ld6.o("interrupted");
                            return;
                        }
                    }
                } else if (!"TIMEOUT".equals(str) && !str.startsWith("RETRY")) {
                    ld6.o(str);
                    return;
                }
            }
            i4++;
        }
    }

    public final void d(dm6 dm6Var, String str) {
        dm6Var.g = str;
        dm6Var.e = false;
        j(dm6Var);
        dm6Var.f.countDown();
    }

    public final void e(dm6 dm6Var, TLObject tLObject, TLObject tLObject2, bvb bvbVar) {
        byte[] bArr;
        synchronized (this) {
            if (dm6Var.e) {
                if (bvbVar != null) {
                    if ((tLObject instanceof mne) && "FILE_TOKEN_INVALID".equals(bvbVar.text)) {
                        this.k = false;
                        h(dm6Var);
                        return;
                    }
                    String str = bvbVar.text;
                    if (str == null) {
                        str = "ERROR_" + bvbVar.code;
                    }
                    d(dm6Var, str);
                    return;
                }
                if (tLObject2 instanceof kud) {
                    kud kudVar = (kud) tLObject2;
                    byte[] bArr2 = kudVar.encryption_key;
                    if (bArr2 == null || bArr2.length != 32 || (bArr = kudVar.encryption_iv) == null || bArr.length != 16) {
                        d(dm6Var, "BAD_CDN_REDIRECT");
                        return;
                    }
                    this.k = true;
                    this.l = kudVar.dc_id;
                    this.m = kudVar.file_token;
                    this.n = bArr2;
                    this.o = bArr;
                    this.p.clear();
                    a(kudVar.file_hashes);
                    l(dm6Var);
                    h(dm6Var);
                } else if (tLObject2 instanceof hud) {
                    qne qneVar = new qne();
                    qneVar.file_token = this.m;
                    qneVar.request_token = ((hud) tLObject2).request_token;
                    ConnectionsManager.getInstance(this.a).sendRequest(qneVar, new fx3(this, dm6Var, (byte) 25), null, null, 0, this.g.dc_id, 1, true);
                } else if (tLObject2 instanceof jud) {
                    NativeByteBuffer nativeByteBuffer = ((jud) tLObject2).bytes;
                    byte[] bArr3 = new byte[nativeByteBuffer.limit()];
                    nativeByteBuffer.buffer.position(0);
                    nativeByteBuffer.buffer.get(bArr3);
                    q.postRunnable(new cm6(this, dm6Var, bArr3, (byte) 1));
                } else if (tLObject2 instanceof gud) {
                    NativeByteBuffer nativeByteBuffer2 = ((gud) tLObject2).bytes;
                    byte[] bArr4 = new byte[nativeByteBuffer2.limit()];
                    nativeByteBuffer2.buffer.position(0);
                    nativeByteBuffer2.buffer.get(bArr4);
                    q.postRunnable(new cm6(this, dm6Var, bArr4, (byte) 2));
                } else {
                    d(dm6Var, "UNEXPECTED_RESPONSE");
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

    public final void h(dm6 dm6Var) {
        long j = dm6Var.c;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a);
        if (this.k) {
            mne mneVar = new mne();
            mneVar.file_token = this.m;
            mneVar.offset = j;
            mneVar.limit = dm6Var.d;
            connectionsManager.sendRequest(mneVar, new y95(this, dm6Var, mneVar, (byte) 11), null, null, 1, this.l, 2, true);
            return;
        }
        szb szbVar = new szb();
        szbVar.id = this.g.id;
        szbVar.access_hash = this.g.access_hash;
        szbVar.file_reference = this.g.file_reference != null ? this.g.file_reference : new byte[0];
        szbVar.thumb_size = "";
        one oneVar = new one();
        oneVar.location = szbVar;
        oneVar.offset = j;
        oneVar.limit = dm6Var.d;
        oneVar.cdn_supported = true;
        connectionsManager.sendRequest(oneVar, new y95(this, dm6Var, oneVar, (byte) 12), null, null, 0, this.g.dc_id, 2, true);
    }

    public final void i(dm6 dm6Var, byte[] bArr, boolean z) {
        byte[] bArr2;
        long j = dm6Var.c;
        int min = (int) Math.min(dm6Var.d, this.c - j);
        if (bArr.length != min) {
            d(dm6Var, "SHORT_BLOCK_" + bArr.length + "_" + min);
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
                long j2 = dm6Var.c;
                nne nneVar = new nne();
                nneVar.file_token = this.m;
                nneVar.offset = j2;
                ConnectionsManager.getInstance(this.a).sendRequest(nneVar, new iu0((Object) this, j2, (Object) dm6Var, (Object) bArr, (byte) 3), null, null, 0, this.g.dc_id, 1, true);
                return;
            }
            try {
                bArr2 = MessageDigest.getInstance("SHA-256").digest(bArr);
            } catch (Exception unused) {
                bArr2 = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr2)) {
                xc4.d("map: cdn hash mismatch doc=" + this.g.id + " offset=" + j);
                this.k = false;
                d(dm6Var, "RETRY_CDN_HASH");
                return;
            }
        }
        m(dm6Var, bArr);
    }

    public final void j(dm6 dm6Var) {
        for (int i = dm6Var.a; i <= dm6Var.b; i++) {
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap = this.j;
            if (hashMap.get(valueOf) == dm6Var) {
                hashMap.remove(Integer.valueOf(i));
            }
        }
    }

    public final void k(dsb dsbVar) {
        if (dsbVar == null || dsbVar.id != this.g.id) {
            return;
        }
        this.g = dsbVar;
    }

    public final void l(dm6 dm6Var) {
        int i = (dm6Var.a / 4) << 2;
        int min = Math.min(this.d - 1, i + 3);
        dm6Var.a = i;
        dm6Var.b = min;
        dm6Var.c = i << 15;
        dm6Var.d = 131072;
        while (i <= min) {
            if (!this.i.get(i)) {
                Integer valueOf = Integer.valueOf(i);
                HashMap hashMap = this.j;
                if (!hashMap.containsKey(valueOf)) {
                    hashMap.put(Integer.valueOf(i), dm6Var);
                }
            }
            i++;
        }
    }

    public final void m(dm6 dm6Var, byte[] bArr) {
        BitSet bitSet = this.i;
        try {
            RandomAccessFile f = f();
            f.seek(dm6Var.c);
            f.write(bArr);
            bitSet.set(dm6Var.a, dm6Var.b + 1);
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f, "rw");
            try {
                byte[] byteArray = bitSet.toByteArray();
                randomAccessFile.setLength(0L);
                randomAccessFile.write(byteArray);
                randomAccessFile.close();
                r.addAndGet(bArr.length);
                d(dm6Var, null);
            } finally {
            }
        } catch (IOException e) {
            xc4.g(e, true);
            d(dm6Var, "IO");
        }
    }
}
