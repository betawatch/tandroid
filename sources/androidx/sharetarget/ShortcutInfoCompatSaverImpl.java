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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends ypa {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final bt b = new bt(0);
    public final bt c = new bt(0);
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
        threadPoolExecutor.submit(new cxd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // ypa
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wpa wpaVar = (wpa) it.next();
            wpa wpaVar2 = new wpa();
            wpaVar2.a = wpaVar.a;
            wpaVar2.b = wpaVar.b;
            Intent[] intentArr = wpaVar.c;
            wpaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            wpaVar2.d = wpaVar.d;
            wpaVar2.e = wpaVar.e;
            wpaVar2.f = wpaVar.f;
            wpaVar2.g = wpaVar.g;
            wpaVar2.h = wpaVar.h;
            wpaVar2.k = wpaVar.k;
            wpaVar2.l = wpaVar.l;
            wpaVar2.m = wpaVar.m;
            ac8[] ac8VarArr = wpaVar.i;
            if (ac8VarArr != null) {
                wpaVar2.i = (ac8[]) Arrays.copyOf(ac8VarArr, ac8VarArr.length);
            }
            if (wpaVar.j != null) {
                wpaVar2.j = new HashSet(wpaVar.j);
            }
            PersistableBundle persistableBundle = wpaVar.n;
            if (persistableBundle != null) {
                wpaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(wpaVar2.e)) {
                nf6.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = wpaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                nf6.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(wpaVar2);
        }
        cj9 cj9Var = new cj9();
        this.d.submit(new zpa(this, arrayList, cj9Var, (byte) 1));
        return cj9Var;
    }

    @Override // ypa
    public final List b() {
        return (List) this.d.submit(new xk7(this, (byte) 1)).get();
    }

    @Override // ypa
    public final Object c() {
        cj9 cj9Var = new cj9();
        this.d.submit(new ov4(this, cj9Var, false, (byte) 13));
        return cj9Var;
    }

    @Override // ypa
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        cj9 cj9Var = new cj9();
        this.d.submit(new zpa(this, arrayList, cj9Var, (byte) 0));
        return cj9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dqa dqaVar = (dqa) obj;
            if (!TextUtils.isEmpty(dqaVar.b)) {
                arrayList2.add(dqaVar.b);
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
        dqa dqaVar = (dqa) this.d.submit(new aqa(this, str)).get();
        if (dqaVar == null) {
            return null;
        }
        String str2 = dqaVar.a;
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
        if (TextUtils.isEmpty(dqaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new xk7(dqaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(cj9 cj9Var) {
        cxd cxdVar = new cxd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        cj9 cj9Var2 = new cj9();
        this.e.submit(new ov4((Object) cj9Var2, (Object) cxdVar, (byte) 14));
        cj9Var2.b(new ov4((Object) cj9Var2, (Object) cj9Var, (byte) 12), this.d);
    }
}
