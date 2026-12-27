// default package

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Predicate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ura {
    public final s43 a;
    public final v43 b;
    public final ld3 c;
    public final rl2 d;
    public final sl4 e;
    public final zx5 f;
    public final fa7 g;

    public ura(s43 s43Var, v43 v43Var, ld3 ld3Var, rl2 rl2Var, sl4 sl4Var, zx5 zx5Var, fa7 fa7Var) {
        this.a = s43Var;
        this.b = v43Var;
        this.c = ld3Var;
        this.d = rl2Var;
        this.e = sl4Var;
        this.f = zx5Var;
        this.g = fa7Var;
    }

    public static lb0 a(lb0 lb0Var, rl2 rl2Var, sl4 sl4Var, Map map) {
        Map unmodifiableMap;
        kb0 a = lb0Var.a();
        String c = ((mk4) rl2Var.c).c();
        if (c != null) {
            a.f = new yb0(c);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        lq4 lq4Var = (lq4) sl4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((ma6) ((AtomicMarkableReference) lq4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((ma6) ((AtomicMarkableReference) lq4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b = ma6.b(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(b)) {
                    hashMap.put(b, ma6.b(1024, (String) entry.getValue()));
                } else {
                    i++;
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((ma6) ((AtomicMarkableReference) ((lq4) sl4Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            mb0 a2 = lb0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.d = a2.a();
        }
        return a.a();
    }

    public static n43 b(lb0 lb0Var, sl4 sl4Var) {
        List i = ((xs4) sl4Var.f).i();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i.size(); i2++) {
            g3a g3aVar = (g3a) i.get(i2);
            g3aVar.getClass();
            zb0 zb0Var = new zb0();
            cd0 cd0Var = (cd0) g3aVar;
            String str = cd0Var.e;
            if (str == null) {
                j9f.i("Null variantId");
                return null;
            }
            String str2 = cd0Var.b;
            if (str2 == null) {
                j9f.i("Null rolloutId");
                return null;
            }
            zb0Var.a = new bc0(str2, str);
            String str3 = cd0Var.c;
            if (str3 == null) {
                j9f.i("Null parameterKey");
                return null;
            }
            zb0Var.b = str3;
            zb0Var.c = cd0Var.d;
            zb0Var.d = cd0Var.f;
            zb0Var.e = (byte) (zb0Var.e | 1);
            arrayList.add(zb0Var.a());
        }
        if (arrayList.isEmpty()) {
            return lb0Var;
        }
        kb0 a = lb0Var.a();
        a.g = new cc0(arrayList);
        return a.a();
    }

    public static String c(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[TLObject.FLAG_13];
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read == -1) {
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return byteArrayOutputStream2;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static ura d(Context context, zx5 zx5Var, sl4 sl4Var, ct ctVar, rl2 rl2Var, sl4 sl4Var2, ts4 ts4Var, ef1 ef1Var, si4 si4Var, i33 i33Var, fa7 fa7Var) {
        s43 s43Var = new s43(context, zx5Var, ctVar, ts4Var, ef1Var);
        v43 v43Var = new v43(sl4Var, ef1Var, i33Var);
        t43 t43Var = ld3.b;
        g8e.b(context);
        return new ura(s43Var, v43Var, new ld3(new es9(g8e.a().c(new m81(ld3.c, ld3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new ka4("json"), ld3.e), ef1Var.c(), si4Var)), rl2Var, sl4Var2, zx5Var, fa7Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                j9f.i("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                j9f.i("Null value");
                return null;
            }
            arrayList.add(new za0(str, str2));
        }
        Collections.sort(arrayList, new sea((byte) 3));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo a = pfa.a(it.next());
            if (a.getTimestamp() >= lastModified && predicate.test(a)) {
                return a;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, ac4 ac4Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = ac4Var.b;
        s43 s43Var = this.a;
        Context context = s43Var.a;
        int i = context.getResources().getConfiguration().orientation;
        ts4 ts4Var = s43Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        jqa jqaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            jqaVar = new jqa(th3.getLocalizedMessage(), th3.getClass().getName(), ts4Var.o(th3.getStackTrace()), jqaVar, false, (byte) 19);
        }
        jqa jqaVar2 = jqaVar;
        kb0 kb0Var = new kb0();
        kb0Var.c = str;
        kb0Var.b = j;
        kb0Var.a = (byte) (kb0Var.a | 1);
        g43 b = o49.a.b(context);
        int i2 = ((vb0) b).c;
        Boolean valueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList a = o49.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) jqaVar2.d;
        String name = thread.getName();
        if (name == null) {
            j9f.i("Null name");
            return;
        }
        List d = s43.d(stackTraceElementArr, 4);
        if (d == null) {
            j9f.i("Null frames");
            return;
        }
        arrayList.add(new sb0(name, 4, d));
        if (z) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                Thread key = next.getKey();
                if (key.equals(thread)) {
                    it = it2;
                } else {
                    StackTraceElement[] o = ts4Var.o(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        j9f.i("Null name");
                        return;
                    }
                    it = it2;
                    List d2 = s43.d(o, 0);
                    if (d2 == null) {
                        j9f.i("Null frames");
                        return;
                    }
                    arrayList.add(new sb0(name2, 0, d2));
                }
                it2 = it;
            }
        }
        List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
        qb0 c = s43.c(jqaVar2, 0);
        rb0 e = s43.e();
        List a2 = s43Var.a();
        if (a2 == null) {
            j9f.i("Null binaries");
            return;
        }
        kb0Var.d = new nb0(new ob0(unmodifiableList, c, null, null, e, a2), null, null, valueOf, b, a, i);
        kb0Var.e = s43Var.b(i);
        lb0 a3 = kb0Var.a();
        Map map = ac4Var.c;
        rl2 rl2Var = this.d;
        sl4 sl4Var = this.e;
        n43 b2 = b(a(a3, rl2Var, sl4Var, map), sl4Var);
        if (z) {
            this.b.e(b2, ac4Var.a, equals);
        } else {
            ((x43) this.g.c).a(new zo7((Object) this, (Object) b2, (Object) ac4Var, equals, (byte) 15));
        }
    }

    public final Task h(Executor executor, String str) {
        TaskCompletionSource taskCompletionSource;
        ArrayList c = this.b.c();
        ArrayList arrayList = new ArrayList();
        int size = c.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            File file = (File) c.get(i);
            try {
                t43 t43Var = v43.g;
                String f = v43.f(file);
                t43Var.getClass();
                arrayList.add(new va0(t43.j(f), file.getName(), file));
            } catch (IOException e) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e);
                file.delete();
            }
            i = i2;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            va0 va0Var = (va0) obj;
            if (str == null || str.equals(va0Var.b)) {
                ld3 ld3Var = this.c;
                ua0 ua0Var = va0Var.a;
                if (ua0Var.f == null || ua0Var.g == null) {
                    cr4 b = this.f.b(true);
                    ua0 ua0Var2 = va0Var.a;
                    String str2 = b.a;
                    ta0 a = ua0Var2.a();
                    a.e = str2;
                    ua0 a2 = a.a();
                    String str3 = b.b;
                    ta0 a3 = a2.a();
                    a3.f = str3;
                    va0Var = new va0(a3.a(), va0Var.b, va0Var.c);
                }
                boolean z = str != null;
                es9 es9Var = ld3Var.a;
                synchronized (es9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) es9Var.i.b).getAndIncrement();
                        if (es9Var.f.size() < es9Var.e) {
                            m9h m9hVar = m9h.d;
                            m9hVar.C1("Enqueueing report: " + va0Var.b);
                            m9hVar.C1("Queue size: " + es9Var.f.size());
                            es9Var.g.execute(new p12(es9Var, va0Var, taskCompletionSource, (byte) 1));
                            m9hVar.C1("Closing task for report: " + va0Var.b);
                            taskCompletionSource.trySetResult(va0Var);
                        } else {
                            es9Var.a();
                            String str4 = "Dropping report due to queue being full: " + va0Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) es9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(va0Var);
                        }
                    } else {
                        es9Var.b(va0Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new pfa(this, (byte) 5)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
