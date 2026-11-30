// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class bp8 implements AutoCloseable {
    public long e;
    public boolean f;
    public mk2 h;
    public Throwable n;
    public volatile Set r;
    public final Object a = new Object();
    public final LinkedHashMap c = new LinkedHashMap(16, 0.75f, true);
    public final HashMap d = new HashMap();
    public final ExecutorService b = Executors.newSingleThreadExecutor(new x20((byte) 4));

    public bp8(h22 h22Var, h22 h22Var2) {
    }

    public static String b(String str) {
        String lowerCase;
        if (str == null) {
            return "";
        }
        lowerCase = str.trim().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase) {
            case "c#":
                return "csharp";
            case "fc":
                return "func";
            case "c++":
                return "cpp";
            case "fif":
                return "fift";
            case "tl-b":
                return "tlb";
            default:
                return lowerCase;
        }
    }

    public final boolean a() {
        synchronized (this.a) {
            if (this.f) {
                return false;
            }
            if (this.h != null) {
                return true;
            }
            if (this.n == null) {
                try {
                    try {
                        mk2 a = h22.a();
                        try {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Collections.addAll(linkedHashSet, a.a.a());
                            if (linkedHashSet.contains("func")) {
                                linkedHashSet.add("fc");
                            }
                            if (linkedHashSet.contains("fift")) {
                                linkedHashSet.add("fif");
                            }
                            if (linkedHashSet.contains("tlb")) {
                                linkedHashSet.add("tl-b");
                            }
                            this.r = DesugarCollections.unmodifiableSet(linkedHashSet);
                            this.h = a;
                            return true;
                        } catch (Error | RuntimeException e) {
                            a.close();
                            throw e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        this.n = e;
                        try {
                            yc4.g(e, true);
                        } catch (LinkageError | RuntimeException unused) {
                        }
                        return false;
                    }
                } catch (LinkageError e3) {
                    e = e3;
                    this.n = e;
                    yc4.g(e, true);
                    return false;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                    this.n = e;
                    yc4.g(e, true);
                    return false;
                }
            }
            return false;
        }
    }

    public final void c(zo8 zo8Var, rn4 rn4Var) {
        xo8 xo8Var = new xo8(zo8Var, rn4Var);
        long j = xo8Var.b;
        if (j > 8388608) {
            return;
        }
        LinkedHashMap linkedHashMap = this.c;
        linkedHashMap.put(zo8Var, xo8Var);
        this.e += j;
        while (true) {
            if (linkedHashMap.size() <= 256 && this.e <= 8388608) {
                return;
            }
            Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
            this.e -= ((xo8) entry.getValue()).b;
            linkedHashMap.remove(entry.getKey());
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            if (this.f) {
                return;
            }
            this.f = true;
            Iterator it = this.d.values().iterator();
            while (true) {
                int i = 0;
                if (!it.hasNext()) {
                    this.d.clear();
                    this.c.clear();
                    this.e = 0L;
                    this.b.execute(new wo8(this, (byte) 0));
                    this.b.shutdown();
                    return;
                }
                ArrayList arrayList = (ArrayList) it.next();
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ap8) obj).a = null;
                }
            }
        }
    }

    public final ap8 d(String str, String str2, yo8 yo8Var) {
        if (str == null) {
            throw null;
        }
        zo8 zo8Var = new zo8(str, b(str2));
        ap8 ap8Var = new ap8();
        ap8Var.a = yo8Var;
        synchronized (this.a) {
            if (this.f) {
                throw new IllegalStateException("Service is closed");
            }
            ArrayList arrayList = (ArrayList) this.d.get(zo8Var);
            if (arrayList != null) {
                arrayList.add(ap8Var);
                return ap8Var;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(ap8Var);
            this.d.put(zo8Var, arrayList2);
            this.b.execute(new b48(this, zo8Var, (byte) 26));
            return ap8Var;
        }
    }
}
