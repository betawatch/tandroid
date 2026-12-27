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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends v2b {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final pu b = new pu(0);
    public final pu c = new pu(0);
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
        threadPoolExecutor.submit(new z15((Object) this, (Object) file, false, (byte) 13));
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

    @Override // v2b
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t2b t2bVar = (t2b) it.next();
            t2b t2bVar2 = new t2b();
            t2bVar2.a = t2bVar.a;
            t2bVar2.b = t2bVar.b;
            Intent[] intentArr = t2bVar.c;
            t2bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            t2bVar2.d = t2bVar.d;
            t2bVar2.e = t2bVar.e;
            t2bVar2.f = t2bVar.f;
            t2bVar2.g = t2bVar.g;
            t2bVar2.h = t2bVar.h;
            t2bVar2.k = t2bVar.k;
            t2bVar2.l = t2bVar.l;
            t2bVar2.m = t2bVar.m;
            sn8[] sn8VarArr = t2bVar.i;
            if (sn8VarArr != null) {
                t2bVar2.i = (sn8[]) Arrays.copyOf(sn8VarArr, sn8VarArr.length);
            }
            if (t2bVar.j != null) {
                t2bVar2.j = new HashSet(t2bVar.j);
            }
            PersistableBundle persistableBundle = t2bVar.n;
            if (persistableBundle != null) {
                t2bVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(t2bVar2.e)) {
                po6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = t2bVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                po6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(t2bVar2);
        }
        zu9 zu9Var = new zu9();
        this.d.submit(new w2b(this, arrayList, zu9Var, (byte) 1));
        return zu9Var;
    }

    @Override // v2b
    public final List b() {
        return (List) this.d.submit(new ku7(this, (byte) 1)).get();
    }

    @Override // v2b
    public final Object c() {
        zu9 zu9Var = new zu9();
        this.d.submit(new sxf(this, zu9Var, false, (byte) 11));
        return zu9Var;
    }

    @Override // v2b
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        zu9 zu9Var = new zu9();
        this.d.submit(new w2b(this, arrayList, zu9Var, (byte) 0));
        return zu9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z2b z2bVar = (z2b) obj;
            if (!TextUtils.isEmpty(z2bVar.b)) {
                arrayList2.add(z2bVar.b);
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
        z2b z2bVar = (z2b) this.d.submit(new x2b(this, str)).get();
        if (z2bVar == null) {
            return null;
        }
        String str2 = z2bVar.a;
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
        if (TextUtils.isEmpty(z2bVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new ku7(z2bVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(zu9 zu9Var) {
        byte b = 12;
        z15 z15Var = new z15((Object) this, (Object) new ArrayList(this.b.values()), false, b);
        zu9 zu9Var2 = new zu9();
        this.e.submit(new sxf(zu9Var2, z15Var, b));
        zu9Var2.b(new sxf((Object) zu9Var2, (Object) zu9Var, (byte) 10), this.d);
    }
}
