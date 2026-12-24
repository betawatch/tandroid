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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends d3b {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final ru b = new ru(0);
    public final ru c = new ru(0);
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
        threadPoolExecutor.submit(new f25((Object) this, (Object) file, false, (byte) 13));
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

    @Override // d3b
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b3b b3bVar = (b3b) it.next();
            b3b b3bVar2 = new b3b();
            b3bVar2.a = b3bVar.a;
            b3bVar2.b = b3bVar.b;
            Intent[] intentArr = b3bVar.c;
            b3bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            b3bVar2.d = b3bVar.d;
            b3bVar2.e = b3bVar.e;
            b3bVar2.f = b3bVar.f;
            b3bVar2.g = b3bVar.g;
            b3bVar2.h = b3bVar.h;
            b3bVar2.k = b3bVar.k;
            b3bVar2.l = b3bVar.l;
            b3bVar2.m = b3bVar.m;
            wn8[] wn8VarArr = b3bVar.i;
            if (wn8VarArr != null) {
                b3bVar2.i = (wn8[]) Arrays.copyOf(wn8VarArr, wn8VarArr.length);
            }
            if (b3bVar.j != null) {
                b3bVar2.j = new HashSet(b3bVar.j);
            }
            PersistableBundle persistableBundle = b3bVar.n;
            if (persistableBundle != null) {
                b3bVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(b3bVar2.e)) {
                wo6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = b3bVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                wo6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(b3bVar2);
        }
        ev9 ev9Var = new ev9();
        this.d.submit(new e3b(this, arrayList, ev9Var, (byte) 1));
        return ev9Var;
    }

    @Override // d3b
    public final List b() {
        return (List) this.d.submit(new ou7(this, (byte) 1)).get();
    }

    @Override // d3b
    public final Object c() {
        ev9 ev9Var = new ev9();
        this.d.submit(new mee(this, ev9Var, false, (byte) 11));
        return ev9Var;
    }

    @Override // d3b
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        ev9 ev9Var = new ev9();
        this.d.submit(new e3b(this, arrayList, ev9Var, (byte) 0));
        return ev9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            h3b h3bVar = (h3b) obj;
            if (!TextUtils.isEmpty(h3bVar.b)) {
                arrayList2.add(h3bVar.b);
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
        h3b h3bVar = (h3b) this.d.submit(new f3b(this, str)).get();
        if (h3bVar == null) {
            return null;
        }
        String str2 = h3bVar.a;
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
        if (TextUtils.isEmpty(h3bVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new ou7(h3bVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(ev9 ev9Var) {
        byte b = 12;
        f25 f25Var = new f25((Object) this, (Object) new ArrayList(this.b.values()), false, b);
        ev9 ev9Var2 = new ev9();
        this.e.submit(new mee(ev9Var2, f25Var, b));
        ev9Var2.b(new mee((Object) ev9Var2, (Object) ev9Var, (byte) 10), this.d);
    }
}
