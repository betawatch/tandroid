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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bta {
    public final b53 a;
    public final e53 b;
    public final ud3 c;
    public final bm2 d;
    public final am4 e;
    public final ky5 f;
    public final bb7 g;

    public bta(b53 b53Var, e53 e53Var, ud3 ud3Var, bm2 bm2Var, am4 am4Var, ky5 ky5Var, bb7 bb7Var) {
        this.a = b53Var;
        this.b = e53Var;
        this.c = ud3Var;
        this.d = bm2Var;
        this.e = am4Var;
        this.f = ky5Var;
        this.g = bb7Var;
    }

    public static nb0 a(nb0 nb0Var, bm2 bm2Var, am4 am4Var, Map map) {
        Map unmodifiableMap;
        mb0 a = nb0Var.a();
        String c = ((uk4) bm2Var.c).c();
        if (c != null) {
            a.f = new ac0(c);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        vq4 vq4Var = (vq4) am4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((wa6) ((AtomicMarkableReference) vq4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((wa6) ((AtomicMarkableReference) vq4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b = wa6.b(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(b)) {
                    hashMap.put(b, wa6.b(1024, (String) entry.getValue()));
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
        List f2 = f(((wa6) ((AtomicMarkableReference) ((vq4) am4Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            ob0 a2 = nb0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.d = a2.a();
        }
        return a.a();
    }

    public static w43 b(nb0 nb0Var, am4 am4Var) {
        List i = ((m97) am4Var.f).i();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i.size(); i2++) {
            m4a m4aVar = (m4a) i.get(i2);
            m4aVar.getClass();
            bc0 bc0Var = new bc0();
            ed0 ed0Var = (ed0) m4aVar;
            String str = ed0Var.e;
            if (str == null) {
                uod.j("Null variantId");
                return null;
            }
            String str2 = ed0Var.b;
            if (str2 == null) {
                uod.j("Null rolloutId");
                return null;
            }
            bc0Var.a = new dc0(str2, str);
            String str3 = ed0Var.c;
            if (str3 == null) {
                uod.j("Null parameterKey");
                return null;
            }
            bc0Var.b = str3;
            bc0Var.c = ed0Var.d;
            bc0Var.d = ed0Var.f;
            bc0Var.e = (byte) (bc0Var.e | 1);
            arrayList.add(bc0Var.a());
        }
        if (arrayList.isEmpty()) {
            return nb0Var;
        }
        mb0 a = nb0Var.a();
        a.g = new ec0(arrayList);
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

    public static bta d(Context context, ky5 ky5Var, am4 am4Var, et etVar, bm2 bm2Var, am4 am4Var2, ct4 ct4Var, lf1 lf1Var, aj4 aj4Var, r33 r33Var, bb7 bb7Var) {
        b53 b53Var = new b53(context, ky5Var, etVar, ct4Var, lf1Var);
        e53 e53Var = new e53(am4Var, lf1Var, r33Var);
        c53 c53Var = ud3.b;
        oqc.b(context);
        return new bta(b53Var, e53Var, new ud3(new kt9(oqc.a().c(new t81(ud3.c, ud3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new ra4("json"), ud3.e), lf1Var.c(), aj4Var)), bm2Var, am4Var2, ky5Var, bb7Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                uod.j("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                uod.j("Null value");
                return null;
            }
            arrayList.add(new bb0(str, str2));
        }
        Collections.sort(arrayList, new zfa((byte) 3));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo a = vga.a(it.next());
            if (a.getTimestamp() >= lastModified && predicate.test(a)) {
                return a;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, ic4 ic4Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = ic4Var.b;
        b53 b53Var = this.a;
        Context context = b53Var.a;
        int i = context.getResources().getConfiguration().orientation;
        ct4 ct4Var = b53Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        omd omdVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            omdVar = new omd(th3.getLocalizedMessage(), th3.getClass().getName(), ct4Var.h(th3.getStackTrace()), omdVar, (byte) 18);
        }
        omd omdVar2 = omdVar;
        mb0 mb0Var = new mb0();
        mb0Var.c = str;
        mb0Var.b = j;
        mb0Var.a = (byte) (mb0Var.a | 1);
        p43 b = s59.a.b(context);
        int i2 = ((xb0) b).c;
        Boolean valueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList a = s59.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) omdVar2.d;
        String name = thread.getName();
        if (name == null) {
            uod.j("Null name");
            return;
        }
        List d = b53.d(stackTraceElementArr, 4);
        if (d == null) {
            uod.j("Null frames");
            return;
        }
        arrayList.add(new ub0(name, 4, d));
        if (z) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                Thread key = next.getKey();
                if (key.equals(thread)) {
                    it = it2;
                } else {
                    StackTraceElement[] h = ct4Var.h(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        uod.j("Null name");
                        return;
                    }
                    it = it2;
                    List d2 = b53.d(h, 0);
                    if (d2 == null) {
                        uod.j("Null frames");
                        return;
                    }
                    arrayList.add(new ub0(name2, 0, d2));
                }
                it2 = it;
            }
        }
        List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
        sb0 c = b53.c(omdVar2, 0);
        tb0 e = b53.e();
        List a2 = b53Var.a();
        if (a2 == null) {
            uod.j("Null binaries");
            return;
        }
        mb0Var.d = new pb0(new qb0(unmodifiableList, c, null, null, e, a2), null, null, valueOf, b, a, i);
        mb0Var.e = b53Var.b(i);
        nb0 a3 = mb0Var.a();
        Map map = ic4Var.c;
        bm2 bm2Var = this.d;
        am4 am4Var = this.e;
        w43 b2 = b(a(a3, bm2Var, am4Var, map), am4Var);
        if (z) {
            this.b.e(b2, ic4Var.a, equals);
        } else {
            ((g53) this.g.c).a(new sp7((Object) this, (Object) b2, (Object) ic4Var, equals, (byte) 15));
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
                c53 c53Var = e53.g;
                String f = e53.f(file);
                c53Var.getClass();
                arrayList.add(new xa0(c53.j(f), file.getName(), file));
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
            xa0 xa0Var = (xa0) obj;
            if (str == null || str.equals(xa0Var.b)) {
                ud3 ud3Var = this.c;
                wa0 wa0Var = xa0Var.a;
                if (wa0Var.f == null || wa0Var.g == null) {
                    mr4 b = this.f.b(true);
                    wa0 wa0Var2 = xa0Var.a;
                    String str2 = b.a;
                    va0 a = wa0Var2.a();
                    a.e = str2;
                    wa0 a2 = a.a();
                    String str3 = b.b;
                    va0 a3 = a2.a();
                    a3.f = str3;
                    xa0Var = new xa0(a3.a(), xa0Var.b, xa0Var.c);
                }
                boolean z = str != null;
                kt9 kt9Var = ud3Var.a;
                synchronized (kt9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) kt9Var.i.b).getAndIncrement();
                        if (kt9Var.f.size() < kt9Var.e) {
                            vrf vrfVar = vrf.d;
                            vrfVar.F1("Enqueueing report: " + xa0Var.b);
                            vrfVar.F1("Queue size: " + kt9Var.f.size());
                            kt9Var.g.execute(new x12(kt9Var, xa0Var, taskCompletionSource, (byte) 1));
                            vrfVar.F1("Closing task for report: " + xa0Var.b);
                            taskCompletionSource.trySetResult(xa0Var);
                        } else {
                            kt9Var.a();
                            String str4 = "Dropping report due to queue being full: " + xa0Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) kt9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(xa0Var);
                        }
                    } else {
                        kt9Var.b(xa0Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new vga(this, (byte) 5)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
