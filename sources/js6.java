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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class js6 {
    public static final js6[] l = new js6[4];
    public final int a;
    public final File b;
    public int c;
    public kdc d;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final LinkedHashSet g = new LinkedHashSet();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public boolean j;
    public int k;

    public js6(int i) {
        this.a = i;
        Context context = a.b;
        File externalFilesDir = context.getExternalFilesDir("maps");
        externalFilesDir = externalFilesDir == null ? new File(context.getFilesDir(), "maps") : externalFilesDir;
        externalFilesDir.mkdirs();
        this.b = externalFilesDir;
    }

    public static js6 d(int i) {
        js6 js6Var;
        js6[] js6VarArr = l;
        js6 js6Var2 = js6VarArr[i];
        if (js6Var2 != null) {
            return js6Var2;
        }
        synchronized (js6.class) {
            js6Var = js6VarArr[i];
            if (js6Var == null) {
                js6Var = new js6(i);
                js6VarArr[i] = js6Var;
            }
        }
        return js6Var;
    }

    public final TLObject a(TLMethod tLMethod) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        synchronized (this) {
            this.k++;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new oe5(atomicReference, atomicReference2, countDownLatch, (byte) 13), 2);
        try {
            if (!countDownLatch.await(60L, TimeUnit.SECONDS)) {
                throw new IOException("TIMEOUT");
            }
            if (atomicReference2.get() == null) {
                return (TLObject) atomicReference.get();
            }
            ej6.n(((TLRPC.TL_error) atomicReference2.get()).text);
            return null;
        } catch (InterruptedException unused) {
            ej6.n("interrupted");
            return null;
        }
    }

    public final void b() {
        int i;
        synchronized (this) {
            i = this.c;
        }
        s1e s1eVar = new s1e();
        s1eVar.version = i;
        TLObject a = a(s1eVar);
        if (!(a instanceof kdc)) {
            ej6.n("BAD_MAP_INDEX");
            return;
        }
        synchronized (this) {
            if (this.c != i) {
                return;
            }
            kdc kdcVar = (kdc) a;
            this.d = kdcVar;
            TLRPC.Document[] documentArr = {kdcVar.index, kdcVar.style, kdcVar.glyphs};
            for (int i2 = 0; i2 < 3; i2++) {
                TLRPC.Document document = documentArr[i2];
                ds6 ds6Var = (ds6) this.f.get(Long.valueOf(document.id));
                if (ds6Var != null) {
                    ds6Var.k(document);
                }
            }
            k();
        }
    }

    public final synchronized ds6 c(TLRPC.Document document, cs6 cs6Var) {
        ds6 ds6Var;
        ds6Var = (ds6) this.f.get(Long.valueOf(document.id));
        if (ds6Var == null) {
            ds6Var = new ds6(this.a, this.b, document, cs6Var);
            this.f.put(Long.valueOf(document.id), ds6Var);
        } else {
            ds6Var.k(document);
        }
        return ds6Var;
    }

    public final ds6 e(long j) {
        TLRPC.Document document;
        synchronized (this) {
            document = (TLRPC.Document) this.e.get(Long.valueOf(j));
        }
        if (document == null) {
            document = i(j);
        }
        return c(document, new k12((Object) this, j, (byte) 9));
    }

    public final synchronized int f() {
        return this.k;
    }

    public final void g() {
        SerializedData serializedData;
        kdc kdcVar;
        HashMap hashMap = this.e;
        File file = new File(this.b, mob.k(new StringBuilder("release_"), this.c, ".dat"));
        if (!file.exists()) {
            return;
        }
        try {
            serializedData = new SerializedData(file);
            try {
                if (serializedData.readInt32(true) == 1296126001) {
                    int readInt32 = serializedData.readInt32(true);
                    if (1567563288 != readInt32) {
                        int i = kdc.a;
                        kdcVar = null;
                    } else {
                        kdcVar = new kdc();
                    }
                    this.d = (kdc) TLObject.TLdeserialize("mapIndex", kdcVar, (InputSerializedData) serializedData, readInt32, true);
                    int readInt322 = serializedData.readInt32(true);
                    for (int i2 = 0; i2 < readInt322; i2++) {
                        long readInt64 = serializedData.readInt64(true);
                        TLRPC.Document TLdeserialize = TLRPC.Document.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        if (TLdeserialize != null) {
                            hashMap.put(Long.valueOf(readInt64), TLdeserialize);
                        }
                    }
                }
                serializedData.cleanup();
            } catch (Throwable th) {
                th = th;
                try {
                    ug4.g(th, true);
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
        int f = mk7.w1(this.a).r4.A.f();
        if (f == 0) {
            ej6.n("MAP_UNAVAILABLE");
            return 0;
        }
        synchronized (this) {
            if (this.c != f) {
                this.c = f;
                this.d = null;
                this.e.clear();
                Iterator it = this.f.values().iterator();
                while (it.hasNext()) {
                    ((ds6) it.next()).b();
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

    public final TLRPC.Document i(long j) {
        TLRPC.Document document;
        synchronized (this) {
            TLRPC.Document document2 = (TLRPC.Document) this.e.get(Long.valueOf(j));
            if (document2 != null) {
                return document2;
            }
            CountDownLatch countDownLatch = (CountDownLatch) this.h.get(Long.valueOf(j));
            if (countDownLatch == null) {
                countDownLatch = new CountDownLatch(1);
                this.h.put(Long.valueOf(j), countDownLatch);
                this.g.add(Long.valueOf(j));
                if (!this.j) {
                    this.j = true;
                    wr6.b().postRunnable(new is6(this, (byte) 0), 15L);
                }
            }
            try {
                countDownLatch.await(90L, TimeUnit.SECONDS);
                synchronized (this) {
                    document = (TLRPC.Document) this.e.get(Long.valueOf(j));
                    if (document == null) {
                        String str = (String) this.i.remove(Long.valueOf(j));
                        if (str == null) {
                            str = "MAP_PACK_TIMEOUT";
                        }
                        throw new IOException(str);
                    }
                }
                return document;
            } catch (InterruptedException unused) {
                ej6.n("interrupted");
                return null;
            }
        }
    }

    public final synchronized kdc j() {
        kdc kdcVar;
        kdcVar = this.d;
        if (kdcVar == null) {
            throw new IOException("MAP_INDEX_NOT_LOADED");
        }
        return kdcVar;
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
            ((TLRPC.Document) entry.getValue()).serializeToStream(serializedData);
        }
        byte[] byteArray = serializedData.toByteArray();
        serializedData.cleanup();
        wr6.a().postRunnable(new dn6((Object) new File(this.b, mob.k(new StringBuilder("release_"), this.c, ".dat")), (Object) byteArray, (byte) 14));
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
                wr6.b().postRunnable(new is6(this, (byte) 1), 15L);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        t1e t1eVar = new t1e();
        t1eVar.roots = new ArrayList<>();
        t1eVar.version = i2;
        t1eVar.roots.addAll(arrayList);
        String str = null;
        try {
            a = a(t1eVar);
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
                        TLRPC.Document document = (TLRPC.Document) vector.objects.get(i);
                        if (document instanceof TLRPC.TL_document) {
                            this.e.put(l2, document);
                            ds6 ds6Var = (ds6) this.f.get(Long.valueOf(document.id));
                            if (ds6Var != null) {
                                ds6Var.k(document);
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
