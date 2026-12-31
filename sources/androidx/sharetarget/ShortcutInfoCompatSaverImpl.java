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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends yma {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final cu b = new cu(0);
    public final cu c = new cu(0);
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
        threadPoolExecutor.submit(new kv4((Object) this, (Object) file, false, (byte) 13));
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

    @Override // yma
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wma wmaVar = (wma) it.next();
            wma wmaVar2 = new wma();
            wmaVar2.a = wmaVar.a;
            wmaVar2.b = wmaVar.b;
            Intent[] intentArr = wmaVar.c;
            wmaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            wmaVar2.d = wmaVar.d;
            wmaVar2.e = wmaVar.e;
            wmaVar2.f = wmaVar.f;
            wmaVar2.g = wmaVar.g;
            wmaVar2.h = wmaVar.h;
            wmaVar2.k = wmaVar.k;
            wmaVar2.l = wmaVar.l;
            wmaVar2.m = wmaVar.m;
            kc8[] kc8VarArr = wmaVar.i;
            if (kc8VarArr != null) {
                wmaVar2.i = (kc8[]) Arrays.copyOf(kc8VarArr, kc8VarArr.length);
            }
            if (wmaVar.j != null) {
                wmaVar2.j = new HashSet(wmaVar.j);
            }
            PersistableBundle persistableBundle = wmaVar.n;
            if (persistableBundle != null) {
                wmaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(wmaVar2.e)) {
                qf6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = wmaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                qf6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(wmaVar2);
        }
        zh9 zh9Var = new zh9();
        this.d.submit(new zma(this, arrayList, zh9Var, (byte) 1));
        return zh9Var;
    }

    @Override // yma
    public final List b() {
        return (List) this.d.submit(new gk7(this, (byte) 1)).get();
    }

    @Override // yma
    public final Object c() {
        zh9 zh9Var = new zh9();
        this.d.submit(new hzg(this, zh9Var, false, (byte) 11));
        return zh9Var;
    }

    @Override // yma
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        zh9 zh9Var = new zh9();
        this.d.submit(new zma(this, arrayList, zh9Var, (byte) 0));
        return zh9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cna cnaVar = (cna) obj;
            if (!TextUtils.isEmpty(cnaVar.b)) {
                arrayList2.add(cnaVar.b);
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
        cna cnaVar = (cna) this.d.submit(new ana(this, str)).get();
        if (cnaVar == null) {
            return null;
        }
        String str2 = cnaVar.a;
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
        if (TextUtils.isEmpty(cnaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new gk7(cnaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(zh9 zh9Var) {
        byte b = 12;
        kv4 kv4Var = new kv4((Object) this, (Object) new ArrayList(this.b.values()), false, b);
        zh9 zh9Var2 = new zh9();
        this.e.submit(new hzg(zh9Var2, kv4Var, b));
        zh9Var2.b(new hzg((Object) zh9Var2, (Object) zh9Var, (byte) 10), this.d);
    }
}
