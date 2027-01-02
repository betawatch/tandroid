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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k9a {
    public final kz2 a;
    public final nz2 b;
    public final x73 c;
    public final yg2 d;
    public final ee4 e;
    public final jn5 f;
    public final yy6 g;

    public k9a(kz2 kz2Var, nz2 nz2Var, x73 x73Var, yg2 yg2Var, ee4 ee4Var, jn5 jn5Var, yy6 yy6Var) {
        this.a = kz2Var;
        this.b = nz2Var;
        this.c = x73Var;
        this.d = yg2Var;
        this.e = ee4Var;
        this.f = jn5Var;
        this.g = yy6Var;
    }

    public static pa0 a(pa0 pa0Var, yg2 yg2Var, ee4 ee4Var, Map map) {
        Map unmodifiableMap;
        oa0 a = pa0Var.a();
        String c = ((yc4) yg2Var.c).c();
        if (c != null) {
            a.f = new cb0(c);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        mi4 mi4Var = (mi4) ee4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((fz5) ((AtomicMarkableReference) mi4Var.c).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((fz5) ((AtomicMarkableReference) mi4Var.c).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b = fz5.b(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(b)) {
                    hashMap.put(b, fz5.b(1024, (String) entry.getValue()));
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
        List f2 = f(((fz5) ((AtomicMarkableReference) ((mi4) ee4Var.e).c).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            qa0 a2 = pa0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.d = a2.a();
        }
        return a.a();
    }

    public static fz2 b(pa0 pa0Var, ee4 ee4Var) {
        List b = ((ql7) ee4Var.f).b();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b.size(); i++) {
            lm9 lm9Var = (lm9) b.get(i);
            lm9Var.getClass();
            db0 db0Var = new db0();
            gc0 gc0Var = (gc0) lm9Var;
            String str = gc0Var.e;
            if (str == null) {
                tag.j("Null variantId");
                return null;
            }
            String str2 = gc0Var.b;
            if (str2 == null) {
                tag.j("Null rolloutId");
                return null;
            }
            db0Var.a = new fb0(str2, str);
            String str3 = gc0Var.c;
            if (str3 == null) {
                tag.j("Null parameterKey");
                return null;
            }
            db0Var.b = str3;
            db0Var.c = gc0Var.d;
            db0Var.d = gc0Var.f;
            db0Var.e = (byte) (db0Var.e | 1);
            arrayList.add(db0Var.a());
        }
        if (arrayList.isEmpty()) {
            return pa0Var;
        }
        oa0 a = pa0Var.a();
        a.g = new gb0(arrayList);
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

    public static k9a d(Context context, jn5 jn5Var, ee4 ee4Var, rs rsVar, yg2 yg2Var, ee4 ee4Var2, nf3 nf3Var, e09 e09Var, cu3 cu3Var, by2 by2Var, yy6 yy6Var) {
        kz2 kz2Var = new kz2(context, jn5Var, rsVar, nf3Var, e09Var);
        nz2 nz2Var = new nz2(ee4Var, e09Var, by2Var);
        lz2 lz2Var = x73.b;
        pcf.b(context);
        return new k9a(kz2Var, nz2Var, new x73(new mc9(pcf.a().c(new s61(x73.c, x73.d)).a("FIREBASE_CRASHLYTICS_REPORT", new g34("json"), x73.e), e09Var.c(), cu3Var)), yg2Var, ee4Var2, jn5Var, yy6Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                tag.j("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                tag.j("Null value");
                return null;
            }
            arrayList.add(new da0(str, str2));
        }
        Collections.sort(arrayList, new et9((byte) 7));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo d = d7a.d(it.next());
            if (d.getTimestamp() >= lastModified && predicate.test(d)) {
                return d;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, u44 u44Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = u44Var.b;
        kz2 kz2Var = this.a;
        Context context = kz2Var.a;
        int i = context.getResources().getConfiguration().orientation;
        nf3 nf3Var = kz2Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        f8a f8aVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            f8aVar = new f8a(th3.getLocalizedMessage(), th3.getClass().getName(), nf3Var.x(th3.getStackTrace()), f8aVar, false);
        }
        f8a f8aVar2 = f8aVar;
        oa0 oa0Var = new oa0();
        oa0Var.c = str;
        oa0Var.b = j;
        oa0Var.a = (byte) (oa0Var.a | 1);
        yy2 b = nq8.a.b(context);
        int i2 = ((za0) b).c;
        Boolean valueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList a = nq8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) f8aVar2.c;
        String name = thread.getName();
        if (name == null) {
            tag.j("Null name");
            return;
        }
        List d = kz2.d(stackTraceElementArr, 4);
        if (d == null) {
            tag.j("Null frames");
            return;
        }
        arrayList.add(new wa0(name, 4, d));
        if (z) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                Thread key = next.getKey();
                if (key.equals(thread)) {
                    it = it2;
                } else {
                    StackTraceElement[] x = nf3Var.x(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        tag.j("Null name");
                        return;
                    }
                    it = it2;
                    List d2 = kz2.d(x, 0);
                    if (d2 == null) {
                        tag.j("Null frames");
                        return;
                    }
                    arrayList.add(new wa0(name2, 0, d2));
                }
                it2 = it;
            }
        }
        List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
        ua0 c = kz2.c(f8aVar2, 0);
        va0 e = kz2.e();
        List a2 = kz2Var.a();
        if (a2 == null) {
            tag.j("Null binaries");
            return;
        }
        oa0Var.d = new ra0(new sa0(unmodifiableList, c, null, null, e, a2), null, null, valueOf, b, a, i);
        oa0Var.e = kz2Var.b(i);
        pa0 a3 = oa0Var.a();
        Map map = u44Var.c;
        yg2 yg2Var = this.d;
        ee4 ee4Var = this.e;
        fz2 b2 = b(a(a3, yg2Var, ee4Var, map), ee4Var);
        if (z) {
            this.b.e(b2, u44Var.a, equals);
        } else {
            ((pz2) this.g.c).a(new uc7((Object) this, (Object) b2, (Object) u44Var, equals, (byte) 15));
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
                lz2 lz2Var = nz2.g;
                String f = nz2.f(file);
                lz2Var.getClass();
                arrayList.add(new z90(lz2.j(f), file.getName(), file));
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
            z90 z90Var = (z90) obj;
            if (str == null || str.equals(z90Var.b)) {
                x73 x73Var = this.c;
                y90 y90Var = z90Var.a;
                if (y90Var.f == null || y90Var.g == null) {
                    cj4 b = this.f.b(true);
                    y90 y90Var2 = z90Var.a;
                    String str2 = b.a;
                    x90 a = y90Var2.a();
                    a.e = str2;
                    y90 a2 = a.a();
                    String str3 = b.b;
                    x90 a3 = a2.a();
                    a3.f = str3;
                    z90Var = new z90(a3.a(), z90Var.b, z90Var.c);
                }
                boolean z = str != null;
                mc9 mc9Var = x73Var.a;
                synchronized (mc9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) mc9Var.i.b).getAndIncrement();
                        if (mc9Var.f.size() < mc9Var.e) {
                            kci kciVar = kci.d;
                            kciVar.g("Enqueueing report: " + z90Var.b);
                            kciVar.g("Queue size: " + mc9Var.f.size());
                            mc9Var.g.execute(new gy1(mc9Var, z90Var, taskCompletionSource, (byte) 1));
                            kciVar.g("Closing task for report: " + z90Var.b);
                            taskCompletionSource.trySetResult(z90Var);
                        } else {
                            mc9Var.a();
                            String str4 = "Dropping report due to queue being full: " + z90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) mc9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(z90Var);
                        }
                    } else {
                        mc9Var.b(z90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new d7a(this, (byte) 4)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
