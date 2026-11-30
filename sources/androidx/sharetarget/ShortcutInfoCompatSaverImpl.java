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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends vma {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final ps b = new ps(0);
    public final ps c = new ps(0);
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
        threadPoolExecutor.submit(new ftd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // vma
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tma tmaVar = (tma) it.next();
            tma tmaVar2 = new tma();
            tmaVar2.a = tmaVar.a;
            tmaVar2.b = tmaVar.b;
            Intent[] intentArr = tmaVar.c;
            tmaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            tmaVar2.d = tmaVar.d;
            tmaVar2.e = tmaVar.e;
            tmaVar2.f = tmaVar.f;
            tmaVar2.g = tmaVar.g;
            tmaVar2.h = tmaVar.h;
            tmaVar2.k = tmaVar.k;
            tmaVar2.l = tmaVar.l;
            tmaVar2.m = tmaVar.m;
            z88[] z88VarArr = tmaVar.i;
            if (z88VarArr != null) {
                tmaVar2.i = (z88[]) Arrays.copyOf(z88VarArr, z88VarArr.length);
            }
            if (tmaVar.j != null) {
                tmaVar2.j = new HashSet(tmaVar.j);
            }
            PersistableBundle persistableBundle = tmaVar.n;
            if (persistableBundle != null) {
                tmaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(tmaVar2.e)) {
                kr5.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = tmaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                kr5.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(tmaVar2);
        }
        cg9 cg9Var = new cg9();
        this.d.submit(new wma(this, arrayList, cg9Var, (byte) 1));
        return cg9Var;
    }

    @Override // vma
    public final List b() {
        return (List) this.d.submit(new bi7(this, (byte) 1)).get();
    }

    @Override // vma
    public final Object c() {
        cg9 cg9Var = new cg9();
        this.d.submit(new ut4(this, cg9Var, false, (byte) 13));
        return cg9Var;
    }

    @Override // vma
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        cg9 cg9Var = new cg9();
        this.d.submit(new wma(this, arrayList, cg9Var, (byte) 0));
        return cg9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zma zmaVar = (zma) obj;
            if (!TextUtils.isEmpty(zmaVar.b)) {
                arrayList2.add(zmaVar.b);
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
        zma zmaVar = (zma) this.d.submit(new xma(this, str)).get();
        if (zmaVar == null) {
            return null;
        }
        String str2 = zmaVar.a;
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
        if (TextUtils.isEmpty(zmaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new bi7(zmaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(cg9 cg9Var) {
        ftd ftdVar = new ftd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        cg9 cg9Var2 = new cg9();
        this.e.submit(new ut4((Object) cg9Var2, (Object) ftdVar, (byte) 14));
        cg9Var2.b(new ut4((Object) cg9Var2, (Object) cg9Var, (byte) 12), this.d);
    }
}
