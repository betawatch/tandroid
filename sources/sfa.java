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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class sfa {
    public final a23 a;
    public final d23 b;
    public final pa3 c;
    public final bj2 d;
    public final os2 e;
    public final up5 f;
    public final p17 g;

    public sfa(a23 a23Var, d23 d23Var, pa3 pa3Var, bj2 bj2Var, os2 os2Var, up5 up5Var, p17 p17Var) {
        this.a = a23Var;
        this.b = d23Var;
        this.c = pa3Var;
        this.d = bj2Var;
        this.e = os2Var;
        this.f = up5Var;
        this.g = p17Var;
    }

    public static r90 a(r90 r90Var, bj2 bj2Var, os2 os2Var, Map map) {
        Map unmodifiableMap;
        q90 a = r90Var.a();
        String b = ((we4) bj2Var.c).b();
        if (b != null) {
            a.e = new ea0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        qk4 qk4Var = (qk4) os2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((s16) ((AtomicMarkableReference) qk4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((s16) ((AtomicMarkableReference) qk4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = s16.b(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(b2)) {
                    hashMap.put(b2, s16.b(1024, (String) entry.getValue()));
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
        List f2 = f(((s16) ((AtomicMarkableReference) ((qk4) os2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            s90 a2 = r90Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static v13 b(r90 r90Var, os2 os2Var) {
        List g = ((gj2) os2Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            ks9 ks9Var = (ks9) g.get(i);
            ks9Var.getClass();
            fa0 fa0Var = new fa0();
            ib0 ib0Var = (ib0) ks9Var;
            String str = ib0Var.e;
            if (str == null) {
                h7d.j("Null variantId");
                return null;
            }
            String str2 = ib0Var.b;
            if (str2 == null) {
                h7d.j("Null rolloutId");
                return null;
            }
            fa0Var.a = new ha0(str2, str);
            String str3 = ib0Var.c;
            if (str3 == null) {
                h7d.j("Null parameterKey");
                return null;
            }
            fa0Var.b = str3;
            fa0Var.c = ib0Var.d;
            fa0Var.d = ib0Var.f;
            fa0Var.e = (byte) (fa0Var.e | 1);
            arrayList.add(fa0Var.a());
        }
        if (arrayList.isEmpty()) {
            return r90Var;
        }
        q90 a = r90Var.a();
        a.f = new ia0(arrayList);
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

    public static sfa d(Context context, up5 up5Var, ag4 ag4Var, qr qrVar, bj2 bj2Var, os2 os2Var, em4 em4Var, hd1 hd1Var, em4 em4Var2, r03 r03Var, p17 p17Var) {
        a23 a23Var = new a23(context, up5Var, qrVar, em4Var, hd1Var);
        d23 d23Var = new d23(ag4Var, hd1Var, r03Var);
        b23 b23Var = pa3.b;
        gbc.b(context);
        return new sfa(a23Var, d23Var, new pa3(new ch9(gbc.a().c(new p61(pa3.c, pa3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new r54("json"), pa3.e), hd1Var.c(), em4Var2)), bj2Var, os2Var, up5Var, p17Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                h7d.j("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                h7d.j("Null value");
                return null;
            }
            arrayList.add(new f90(str, str2));
        }
        Collections.sort(arrayList, new pq7((byte) 25));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo b = dx9.b(it.next());
            if (b.getTimestamp() >= lastModified && predicate.test(b)) {
                return b;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, i74 i74Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = i74Var.b;
        a23 a23Var = this.a;
        Context context = a23Var.a;
        int i = context.getResources().getConfiguration().orientation;
        em4 em4Var = a23Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        hea heaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            heaVar = new hea(th3.getLocalizedMessage(), th3.getClass().getName(), em4Var.o(th3.getStackTrace()), heaVar);
        }
        q90 q90Var = new q90();
        q90Var.b = str;
        q90Var.a = j;
        q90Var.g = (byte) (q90Var.g | 1);
        o13 b = vt8.a.b(context);
        int i2 = ((ba0) b).c;
        Boolean valueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList a = vt8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) heaVar.c;
        String name = thread.getName();
        if (name == null) {
            h7d.j("Null name");
            return;
        }
        List d = a23.d(stackTraceElementArr, 4);
        if (d == null) {
            h7d.j("Null frames");
            return;
        }
        arrayList.add(new y90(name, 4, d));
        if (z) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                Thread key = next.getKey();
                if (key.equals(thread)) {
                    it = it2;
                } else {
                    StackTraceElement[] o = em4Var.o(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        h7d.j("Null name");
                        return;
                    }
                    it = it2;
                    List d2 = a23.d(o, 0);
                    if (d2 == null) {
                        h7d.j("Null frames");
                        return;
                    }
                    arrayList.add(new y90(name2, 0, d2));
                }
                it2 = it;
            }
        }
        List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
        w90 c = a23.c(heaVar, 0);
        x90 e = a23.e();
        List a2 = a23Var.a();
        if (a2 == null) {
            h7d.j("Null binaries");
            return;
        }
        q90Var.c = new t90(new u90(unmodifiableList, c, null, null, e, a2), null, null, valueOf, b, a, i);
        q90Var.d = a23Var.b(i);
        r90 a3 = q90Var.a();
        Map map = i74Var.c;
        bj2 bj2Var = this.d;
        os2 os2Var = this.e;
        v13 b2 = b(a(a3, bj2Var, os2Var, map), os2Var);
        if (z) {
            this.b.e(b2, i74Var.a, equals);
        } else {
            ((f23) this.g.c).a(new rf7((Object) this, (Object) b2, (Object) i74Var, equals, (byte) 14));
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
                b23 b23Var = d23.g;
                String f = d23.f(file);
                b23Var.getClass();
                arrayList.add(new b90(b23.j(f), file.getName(), file));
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
            b90 b90Var = (b90) obj;
            if (str == null || str.equals(b90Var.b)) {
                pa3 pa3Var = this.c;
                a90 a90Var = b90Var.a;
                if (a90Var.f == null || a90Var.g == null) {
                    hl4 b = this.f.b(true);
                    a90 a90Var2 = b90Var.a;
                    String str2 = b.a;
                    z80 a = a90Var2.a();
                    a.e = str2;
                    a90 a2 = a.a();
                    String str3 = b.b;
                    z80 a3 = a2.a();
                    a3.f = str3;
                    b90Var = new b90(a3.a(), b90Var.b, b90Var.c);
                }
                boolean z = str != null;
                ch9 ch9Var = pa3Var.a;
                synchronized (ch9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) ch9Var.i.b).getAndIncrement();
                        if (ch9Var.f.size() < ch9Var.e) {
                            khe kheVar = khe.b;
                            kheVar.h("Enqueueing report: " + b90Var.b);
                            kheVar.h("Queue size: " + ch9Var.f.size());
                            ch9Var.g.execute(new xz1(ch9Var, b90Var, taskCompletionSource, (byte) 1));
                            kheVar.h("Closing task for report: " + b90Var.b);
                            taskCompletionSource.trySetResult(b90Var);
                        } else {
                            ch9Var.a();
                            String str4 = "Dropping report due to queue being full: " + b90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) ch9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(b90Var);
                        }
                    } else {
                        ch9Var.b(b90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new dx9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
