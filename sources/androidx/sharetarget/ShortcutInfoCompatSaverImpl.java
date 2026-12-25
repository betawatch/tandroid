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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends d2b {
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
        threadPoolExecutor.submit(new d25((Object) this, (Object) file, false, (byte) 13));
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

    @Override // d2b
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b2b b2bVar = (b2b) it.next();
            b2b b2bVar2 = new b2b();
            b2bVar2.a = b2bVar.a;
            b2bVar2.b = b2bVar.b;
            Intent[] intentArr = b2bVar.c;
            b2bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            b2bVar2.d = b2bVar.d;
            b2bVar2.e = b2bVar.e;
            b2bVar2.f = b2bVar.f;
            b2bVar2.g = b2bVar.g;
            b2bVar2.h = b2bVar.h;
            b2bVar2.k = b2bVar.k;
            b2bVar2.l = b2bVar.l;
            b2bVar2.m = b2bVar.m;
            wm8[] wm8VarArr = b2bVar.i;
            if (wm8VarArr != null) {
                b2bVar2.i = (wm8[]) Arrays.copyOf(wm8VarArr, wm8VarArr.length);
            }
            if (b2bVar.j != null) {
                b2bVar2.j = new HashSet(b2bVar.j);
            }
            PersistableBundle persistableBundle = b2bVar.n;
            if (persistableBundle != null) {
                b2bVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(b2bVar2.e)) {
                to6.k("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = b2bVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                to6.k("Shortcut must have an intent");
                return null;
            }
            arrayList.add(b2bVar2);
        }
        eu9 eu9Var = new eu9();
        this.d.submit(new e2b(this, arrayList, eu9Var, (byte) 1));
        return eu9Var;
    }

    @Override // d2b
    public final List b() {
        return (List) this.d.submit(new au7(this, (byte) 1)).get();
    }

    @Override // d2b
    public final Object c() {
        eu9 eu9Var = new eu9();
        this.d.submit(new dde(this, eu9Var, false, (byte) 11));
        return eu9Var;
    }

    @Override // d2b
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        eu9 eu9Var = new eu9();
        this.d.submit(new e2b(this, arrayList, eu9Var, (byte) 0));
        return eu9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            h2b h2bVar = (h2b) obj;
            if (!TextUtils.isEmpty(h2bVar.b)) {
                arrayList2.add(h2bVar.b);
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
        h2b h2bVar = (h2b) this.d.submit(new f2b(this, str)).get();
        if (h2bVar == null) {
            return null;
        }
        String str2 = h2bVar.a;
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
        if (TextUtils.isEmpty(h2bVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new au7(h2bVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(eu9 eu9Var) {
        byte b = 12;
        d25 d25Var = new d25((Object) this, (Object) new ArrayList(this.b.values()), false, b);
        eu9 eu9Var2 = new eu9();
        this.e.submit(new dde(eu9Var2, d25Var, b));
        eu9Var2.b(new dde((Object) eu9Var2, (Object) eu9Var, (byte) 10), this.d);
    }
}
