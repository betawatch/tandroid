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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends ena {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final qt b = new qt(0);
    public final qt c = new qt(0);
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
        threadPoolExecutor.submit(new ttd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // ena
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cna cnaVar = (cna) it.next();
            cna cnaVar2 = new cna();
            cnaVar2.a = cnaVar.a;
            cnaVar2.b = cnaVar.b;
            Intent[] intentArr = cnaVar.c;
            cnaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            cnaVar2.d = cnaVar.d;
            cnaVar2.e = cnaVar.e;
            cnaVar2.f = cnaVar.f;
            cnaVar2.g = cnaVar.g;
            cnaVar2.h = cnaVar.h;
            cnaVar2.k = cnaVar.k;
            cnaVar2.l = cnaVar.l;
            cnaVar2.m = cnaVar.m;
            k98[] k98VarArr = cnaVar.i;
            if (k98VarArr != null) {
                cnaVar2.i = (k98[]) Arrays.copyOf(k98VarArr, k98VarArr.length);
            }
            if (cnaVar.j != null) {
                cnaVar2.j = new HashSet(cnaVar.j);
            }
            PersistableBundle persistableBundle = cnaVar.n;
            if (persistableBundle != null) {
                cnaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(cnaVar2.e)) {
                no5.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = cnaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                no5.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(cnaVar2);
        }
        mg9 mg9Var = new mg9();
        this.d.submit(new fna(this, arrayList, mg9Var, (byte) 1));
        return mg9Var;
    }

    @Override // ena
    public final List b() {
        return (List) this.d.submit(new xi7(this, (byte) 1)).get();
    }

    @Override // ena
    public final Object c() {
        mg9 mg9Var = new mg9();
        this.d.submit(new zt4(this, mg9Var, false, (byte) 13));
        return mg9Var;
    }

    @Override // ena
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        mg9 mg9Var = new mg9();
        this.d.submit(new fna(this, arrayList, mg9Var, (byte) 0));
        return mg9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ina inaVar = (ina) obj;
            if (!TextUtils.isEmpty(inaVar.b)) {
                arrayList2.add(inaVar.b);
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
        ina inaVar = (ina) this.d.submit(new gna(this, str)).get();
        if (inaVar == null) {
            return null;
        }
        String str2 = inaVar.a;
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
        if (TextUtils.isEmpty(inaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new xi7(inaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(mg9 mg9Var) {
        ttd ttdVar = new ttd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        mg9 mg9Var2 = new mg9();
        this.e.submit(new zt4((Object) mg9Var2, (Object) ttdVar, (byte) 14));
        mg9Var2.b(new zt4((Object) mg9Var2, (Object) mg9Var, (byte) 12), this.d);
    }
}
