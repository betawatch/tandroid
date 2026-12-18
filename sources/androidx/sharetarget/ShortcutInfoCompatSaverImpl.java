package androidx.sharetarget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends p1b {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final rt b = new rt(0);
    public final rt c = new rt(0);
    public final ThreadPoolExecutor d;
    public final ThreadPoolExecutor e;
    public final File f;
    public final File g;

    public ShortcutInfoCompatSaverImpl(Context context, ThreadPoolExecutor threadPoolExecutor, ThreadPoolExecutor threadPoolExecutor2) {
        this.a = context.getApplicationContext();
        this.d = threadPoolExecutor;
        this.e = threadPoolExecutor2;
        File file = new File(context.getFilesDir(), "ShortcutInfoCompatSaver_share_targets");
        this.g = new File(file, "ShortcutInfoCompatSaver_share_targets_bitmaps");
        this.f = new File(file, "targets.xml");
        threadPoolExecutor.submit(new a15((Object) this, (Object) file, false, (byte) 13));
    }

    public static void f(File file) {
        if ((!file.exists() || file.isDirectory() || file.delete()) && !file.exists()) {
            file.mkdirs();
        }
    }

    public static ShortcutInfoCompatSaverImpl getInstance(Context context) {
        if (i == null) {
            synchronized (h) {
                if (i == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    i = new ShortcutInfoCompatSaverImpl(context, new ThreadPoolExecutor(0, 1, 20L, timeUnit, new LinkedBlockingQueue()), new ThreadPoolExecutor(0, 1, 20L, timeUnit, new LinkedBlockingQueue()));
                }
            }
        }
        return i;
    }

    @Override // p1b
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n1b n1bVar = (n1b) it.next();
            n1b n1bVar2 = new n1b();
            n1bVar2.a = n1bVar.a;
            n1bVar2.b = n1bVar.b;
            Intent[] intentArr = n1bVar.c;
            n1bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            n1bVar2.d = n1bVar.d;
            n1bVar2.e = n1bVar.e;
            n1bVar2.f = n1bVar.f;
            n1bVar2.g = n1bVar.g;
            n1bVar2.h = n1bVar.h;
            n1bVar2.k = n1bVar.k;
            n1bVar2.l = n1bVar.l;
            n1bVar2.m = n1bVar.m;
            km8[] km8VarArr = n1bVar.i;
            if (km8VarArr != null) {
                n1bVar2.i = (km8[]) Arrays.copyOf(km8VarArr, km8VarArr.length);
            }
            if (n1bVar.j != null) {
                n1bVar2.j = new HashSet(n1bVar.j);
            }
            PersistableBundle persistableBundle = n1bVar.n;
            if (persistableBundle != null) {
                n1bVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(n1bVar2.e)) {
                nn6.k("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = n1bVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                nn6.k("Shortcut must have an intent");
                return null;
            }
            arrayList.add(n1bVar2);
        }
        nt9 nt9Var = new nt9();
        this.d.submit(new q1b(this, arrayList, nt9Var, (byte) 1));
        return nt9Var;
    }

    @Override // p1b
    public final List b() {
        return (List) this.d.submit(new ct7(this, (byte) 1)).get();
    }

    @Override // p1b
    public final Object c() {
        nt9 nt9Var = new nt9();
        this.d.submit(new vbe(this, nt9Var, false, (byte) 11));
        return nt9Var;
    }

    @Override // p1b
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        nt9 nt9Var = new nt9();
        this.d.submit(new q1b(this, arrayList, nt9Var, (byte) 0));
        return nt9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            t1b t1bVar = (t1b) obj;
            if (!TextUtils.isEmpty(t1bVar.b)) {
                arrayList2.add(t1bVar.b);
            }
        }
        for (File file : this.g.listFiles()) {
            if (!arrayList2.contains(file.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    public final IconCompat g(String str) {
        int i2;
        Context context = this.a;
        t1b t1bVar = (t1b) this.d.submit(new r1b(this, str)).get();
        if (t1bVar == null) {
            return null;
        }
        String str2 = t1bVar.a;
        if (!TextUtils.isEmpty(str2)) {
            try {
                i2 = context.getResources().getIdentifier(str2, null, null);
            } catch (Exception unused) {
                i2 = 0;
            }
            if (i2 != 0) {
                return IconCompat.d(context, i2);
            }
        }
        if (TextUtils.isEmpty(t1bVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new ct7(t1bVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(nt9 nt9Var) {
        byte b = 12;
        a15 a15Var = new a15((Object) this, (Object) new ArrayList(this.b.values()), false, b);
        nt9 nt9Var2 = new nt9();
        this.e.submit(new vbe(nt9Var2, a15Var, b));
        nt9Var2.b(new vbe((Object) nt9Var2, (Object) nt9Var, (byte) 10), this.d);
    }
}
