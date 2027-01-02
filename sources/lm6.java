// default package

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lm6 {
    public static final lm6[] l = new lm6[4];
    public final int a;
    public final File b;
    public int c;
    public k8c d;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final LinkedHashSet g = new LinkedHashSet();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public boolean j;
    public int k;

    public lm6(int i) {
        this.a = i;
        Context context = a.b;
        File externalFilesDir = context.getExternalFilesDir("maps");
        externalFilesDir = externalFilesDir == null ? new File(context.getFilesDir(), "maps") : externalFilesDir;
        externalFilesDir.mkdirs();
        this.b = externalFilesDir;
    }

    public static lm6 d(int i) {
        lm6 lm6Var;
        lm6[] lm6VarArr = l;
        lm6 lm6Var2 = lm6VarArr[i];
        if (lm6Var2 != null) {
            return lm6Var2;
        }
        synchronized (lm6.class) {
            lm6Var = lm6VarArr[i];
            if (lm6Var == null) {
                lm6Var = new lm6(i);
                lm6VarArr[i] = lm6Var;
            }
        }
        return lm6Var;
    }

    public final TLObject a(TLMethod tLMethod) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        synchronized (this) {
            this.k++;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new y95(atomicReference, atomicReference2, countDownLatch, (byte) 13), 2);
        try {
            if (!countDownLatch.await(60L, TimeUnit.SECONDS)) {
                throw new IOException("TIMEOUT");
            }
            if (atomicReference2.get() == null) {
                return (TLObject) atomicReference.get();
            }
            ld6.o(((bvb) atomicReference2.get()).text);
            return null;
        } catch (InterruptedException unused) {
            ld6.o("interrupted");
            return null;
        }
    }

    public final void b() {
        int i;
        synchronized (this) {
            i = this.c;
        }
        yae yaeVar = new yae();
        yaeVar.version = i;
        TLObject a = a(yaeVar);
        if (!(a instanceof k8c)) {
            ld6.o("BAD_MAP_INDEX");
            return;
        }
        synchronized (this) {
            if (this.c != i) {
                return;
            }
            k8c k8cVar = (k8c) a;
            this.d = k8cVar;
            dsb[] dsbVarArr = {k8cVar.index, k8cVar.style, k8cVar.glyphs};
            for (int i2 = 0; i2 < 3; i2++) {
                dsb dsbVar = dsbVarArr[i2];
                fm6 fm6Var = (fm6) this.f.get(Long.valueOf(dsbVar.id));
                if (fm6Var != null) {
                    fm6Var.k(dsbVar);
                }
            }
            k();
        }
    }

    public final synchronized fm6 c(dsb dsbVar, em6 em6Var) {
        fm6 fm6Var;
        fm6Var = (fm6) this.f.get(Long.valueOf(dsbVar.id));
        if (fm6Var == null) {
            fm6Var = new fm6(this.a, this.b, dsbVar, em6Var);
            this.f.put(Long.valueOf(dsbVar.id), fm6Var);
        } else {
            fm6Var.k(dsbVar);
        }
        return fm6Var;
    }

    public final fm6 e(long j) {
        dsb dsbVar;
        synchronized (this) {
            dsbVar = (dsb) this.e.get(Long.valueOf(j));
        }
        if (dsbVar == null) {
            dsbVar = i(j);
        }
        return c(dsbVar, new tz1((Object) this, j, (byte) 9));
    }

    public final synchronized int f() {
        return this.k;
    }

    public final void g() {
        SerializedData serializedData;
        k8c k8cVar;
        HashMap hashMap = this.e;
        File file = new File(this.b, dja.k(new StringBuilder("release_"), this.c, ".dat"));
        if (!file.exists()) {
            return;
        }
        try {
            serializedData = new SerializedData(file);
            try {
                if (serializedData.readInt32(true) == 1296126001) {
                    int readInt32 = serializedData.readInt32(true);
                    if (1567563288 != readInt32) {
                        int i = k8c.a;
                        k8cVar = null;
                    } else {
                        k8cVar = new k8c();
                    }
                    this.d = (k8c) TLObject.TLdeserialize("mapIndex", k8cVar, (InputSerializedData) serializedData, readInt32, true);
                    int readInt322 = serializedData.readInt32(true);
                    for (int i2 = 0; i2 < readInt322; i2++) {
                        long readInt64 = serializedData.readInt64(true);
                        dsb TLdeserialize = dsb.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        if (TLdeserialize != null) {
                            hashMap.put(Long.valueOf(readInt64), TLdeserialize);
                        }
                    }
                }
                serializedData.cleanup();
            } catch (Throwable th) {
                th = th;
                try {
                    xc4.g(th, true);
                    this.d = null;
                    hashMap.clear();
                } finally {
                    if (serializedData != null) {
                        serializedData.cleanup();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            serializedData = null;
        }
    }

    public final int h() {
        int f = rd7.w1(this.a).r4.A.f();
        if (f == 0) {
            ld6.o("MAP_UNAVAILABLE");
            return 0;
        }
        synchronized (this) {
            if (this.c != f) {
                this.c = f;
                this.d = null;
                this.e.clear();
                Iterator it = this.f.values().iterator();
                while (it.hasNext()) {
                    ((fm6) it.next()).b();
                }
                this.f.clear();
                g();
            }
            if (this.d != null) {
                return this.c;
            }
            b();
            return this.c;
        }
    }

    public final dsb i(long j) {
        dsb dsbVar;
        synchronized (this) {
            dsb dsbVar2 = (dsb) this.e.get(Long.valueOf(j));
            if (dsbVar2 != null) {
                return dsbVar2;
            }
            CountDownLatch countDownLatch = (CountDownLatch) this.h.get(Long.valueOf(j));
            if (countDownLatch == null) {
                countDownLatch = new CountDownLatch(1);
                this.h.put(Long.valueOf(j), countDownLatch);
                this.g.add(Long.valueOf(j));
                if (!this.j) {
                    this.j = true;
                    yl6.b().postRunnable(new km6(this, (byte) 0), 15L);
                }
            }
            try {
                countDownLatch.await(90L, TimeUnit.SECONDS);
                synchronized (this) {
                    dsbVar = (dsb) this.e.get(Long.valueOf(j));
                    if (dsbVar == null) {
                        String str = (String) this.i.remove(Long.valueOf(j));
                        if (str == null) {
                            str = "MAP_PACK_TIMEOUT";
                        }
                        throw new IOException(str);
                    }
                }
                return dsbVar;
            } catch (InterruptedException unused) {
                ld6.o("interrupted");
                return null;
            }
        }
    }

    public final synchronized k8c j() {
        k8c k8cVar;
        k8cVar = this.d;
        if (k8cVar == null) {
            throw new IOException("MAP_INDEX_NOT_LOADED");
        }
        return k8cVar;
    }

    public final void k() {
        if (this.d == null) {
            return;
        }
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(1296126001);
        this.d.serializeToStream(serializedData);
        HashMap hashMap = this.e;
        serializedData.writeInt32(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            serializedData.writeInt64(((Long) entry.getKey()).longValue());
            ((dsb) entry.getValue()).serializeToStream(serializedData);
        }
        byte[] byteArray = serializedData.toByteArray();
        serializedData.cleanup();
        yl6.a().postRunnable(new hh6((Object) new File(this.b, dja.k(new StringBuilder("release_"), this.c, ".dat")), (Object) byteArray, (byte) 14));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0087 A[EXC_TOP_SPLITTER, LOOP:1: B:25:0x0087->B:41:0x00e1, LOOP_START, PHI: r1
      0x0087: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:24:0x0086, B:41:0x00e1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        int i;
        int i2;
        String message;
        Vector vector;
        TLObject a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            this.j = false;
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                arrayList.add((Long) it.next());
                if (arrayList.size() == 100) {
                    break;
                }
            }
            this.g.removeAll(arrayList);
            i2 = this.c;
            if (!this.g.isEmpty()) {
                this.j = true;
                yl6.b().postRunnable(new km6(this, (byte) 1), 15L);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        zae zaeVar = new zae();
        zaeVar.roots = new ArrayList<>();
        zaeVar.version = i2;
        zaeVar.roots.addAll(arrayList);
        String str = null;
        try {
            a = a(zaeVar);
        } catch (IOException e) {
            message = e.getMessage();
        }
        if (!(a instanceof Vector) || ((Vector) a).objects.size() != arrayList.size()) {
            message = "BAD_MAP_PACKS";
            str = message;
            vector = null;
            synchronized (this) {
                for (i = 0; i < arrayList.size(); i++) {
                    Long l2 = (Long) arrayList.get(i);
                    l2.getClass();
                    if (vector == null || this.c != i2) {
                        this.i.put(l2, str != null ? str : "MAP_VERSION_CHANGED");
                    } else {
                        dsb dsbVar = (dsb) vector.objects.get(i);
                        if (dsbVar instanceof rsb) {
                            this.e.put(l2, dsbVar);
                            fm6 fm6Var = (fm6) this.f.get(Long.valueOf(dsbVar.id));
                            if (fm6Var != null) {
                                fm6Var.k(dsbVar);
                            }
                        } else {
                            this.i.put(l2, "MAP_PACK_EMPTY");
                        }
                    }
                    CountDownLatch countDownLatch = (CountDownLatch) this.h.remove(l2);
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
                if (vector != null) {
                    k();
                }
            }
            return;
        }
        vector = (Vector) a;
        synchronized (this) {
        }
    }
}
