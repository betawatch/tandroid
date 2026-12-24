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
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_map;
import org.telegram.tlgen.TLMethod_messages_getMapIndex;
import org.telegram.tlgen.TLMethod_messages_getMapPacks;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fs6 {
    public static final fs6[] l = new fs6[4];
    public final int a;
    public final File b;
    public int c;
    public TL_map.mapIndex d;
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final LinkedHashSet g = new LinkedHashSet();
    public final HashMap h = new HashMap();
    public final HashMap i = new HashMap();
    public boolean j;
    public int k;

    public fs6(int i) {
        this.a = i;
        Context context = a.b;
        File externalFilesDir = context.getExternalFilesDir("maps");
        externalFilesDir = externalFilesDir == null ? new File(context.getFilesDir(), "maps") : externalFilesDir;
        externalFilesDir.mkdirs();
        this.b = externalFilesDir;
    }

    public static fs6 d(int i) {
        fs6 fs6Var;
        fs6[] fs6VarArr = l;
        fs6 fs6Var2 = fs6VarArr[i];
        if (fs6Var2 != null) {
            return fs6Var2;
        }
        synchronized (fs6.class) {
            fs6Var = fs6VarArr[i];
            if (fs6Var == null) {
                fs6Var = new fs6(i);
                fs6VarArr[i] = fs6Var;
            }
        }
        return fs6Var;
    }

    public final TLObject a(TLMethod tLMethod) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        synchronized (this) {
            this.k++;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new jd5(atomicReference, atomicReference2, countDownLatch, (byte) 13), 2);
        try {
            if (!countDownLatch.await(60L, TimeUnit.SECONDS)) {
                throw new IOException("TIMEOUT");
            }
            if (atomicReference2.get() == null) {
                return (TLObject) atomicReference.get();
            }
            vi6.l(((TLRPC.TL_error) atomicReference2.get()).text);
            return null;
        } catch (InterruptedException unused) {
            vi6.l("interrupted");
            return null;
        }
    }

    public final void b() {
        int i;
        synchronized (this) {
            i = this.c;
        }
        TLMethod_messages_getMapIndex tLMethod_messages_getMapIndex = new TLMethod_messages_getMapIndex();
        tLMethod_messages_getMapIndex.version = i;
        TLObject a = a(tLMethod_messages_getMapIndex);
        if (!(a instanceof TL_map.mapIndex)) {
            vi6.l("BAD_MAP_INDEX");
            return;
        }
        synchronized (this) {
            if (this.c != i) {
                return;
            }
            TL_map.mapIndex mapindex = (TL_map.mapIndex) a;
            this.d = mapindex;
            TLRPC.Document[] documentArr = {mapindex.index, mapindex.style, mapindex.glyphs};
            for (int i2 = 0; i2 < 3; i2++) {
                TLRPC.Document document = documentArr[i2];
                zr6 zr6Var = (zr6) this.f.get(Long.valueOf(document.id));
                if (zr6Var != null) {
                    zr6Var.k(document);
                }
            }
            k();
        }
    }

    public final synchronized zr6 c(TLRPC.Document document, yr6 yr6Var) {
        zr6 zr6Var;
        zr6Var = (zr6) this.f.get(Long.valueOf(document.id));
        if (zr6Var == null) {
            zr6Var = new zr6(this.a, this.b, document, yr6Var);
            this.f.put(Long.valueOf(document.id), zr6Var);
        } else {
            zr6Var.k(document);
        }
        return zr6Var;
    }

    public final zr6 e(long j) {
        TLRPC.Document document;
        synchronized (this) {
            document = (TLRPC.Document) this.e.get(Long.valueOf(j));
        }
        if (document == null) {
            document = i(j);
        }
        return c(document, new f12((Object) this, j, (byte) 9));
    }

    public final synchronized int f() {
        return this.k;
    }

    public final void g() {
        SerializedData serializedData;
        HashMap hashMap = this.e;
        File file = new File(this.b, nu9.l(new StringBuilder("release_"), this.c, ".dat"));
        if (!file.exists()) {
            return;
        }
        try {
            serializedData = new SerializedData(file);
            try {
                if (serializedData.readInt32(true) == 1296126001) {
                    this.d = TL_map.mapIndex.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    int readInt32 = serializedData.readInt32(true);
                    for (int i = 0; i < readInt32; i++) {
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
                    zf4.g(th, true);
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
        int f = pk7.u1(this.a).n4.z.f();
        if (f == 0) {
            vi6.l("MAP_UNAVAILABLE");
            return 0;
        }
        synchronized (this) {
            if (this.c != f) {
                this.c = f;
                this.d = null;
                this.e.clear();
                Iterator it = this.f.values().iterator();
                while (it.hasNext()) {
                    ((zr6) it.next()).b();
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
                    sr6.b().postRunnable(new es6(this, (byte) 0), 15L);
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
                vi6.l("interrupted");
                return null;
            }
        }
    }

    public final synchronized TL_map.mapIndex j() {
        TL_map.mapIndex mapindex;
        mapindex = this.d;
        if (mapindex == null) {
            throw new IOException("MAP_INDEX_NOT_LOADED");
        }
        return mapindex;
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
        sr6.a().postRunnable(new xo6((Object) new File(this.b, nu9.l(new StringBuilder("release_"), this.c, ".dat")), (Object) byteArray, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0080 A[EXC_TOP_SPLITTER, LOOP:1: B:25:0x0080->B:41:0x00da, LOOP_START, PHI: r1
      0x0080: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:24:0x007f, B:41:0x00da] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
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
                sr6.b().postRunnable(new es6(this, (byte) 1), 15L);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        TLMethod_messages_getMapPacks tLMethod_messages_getMapPacks = new TLMethod_messages_getMapPacks();
        tLMethod_messages_getMapPacks.version = i2;
        tLMethod_messages_getMapPacks.roots.addAll(arrayList);
        String str = null;
        try {
            a = a(tLMethod_messages_getMapPacks);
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
                            zr6 zr6Var = (zr6) this.f.get(Long.valueOf(document.id));
                            if (zr6Var != null) {
                                zr6Var.k(document);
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
