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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends coa {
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
        threadPoolExecutor.submit(new avd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // coa
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            aoa aoaVar = (aoa) it.next();
            aoa aoaVar2 = new aoa();
            aoaVar2.a = aoaVar.a;
            aoaVar2.b = aoaVar.b;
            Intent[] intentArr = aoaVar.c;
            aoaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            aoaVar2.d = aoaVar.d;
            aoaVar2.e = aoaVar.e;
            aoaVar2.f = aoaVar.f;
            aoaVar2.g = aoaVar.g;
            aoaVar2.h = aoaVar.h;
            aoaVar2.k = aoaVar.k;
            aoaVar2.l = aoaVar.l;
            aoaVar2.m = aoaVar.m;
            ga8[] ga8VarArr = aoaVar.i;
            if (ga8VarArr != null) {
                aoaVar2.i = (ga8[]) Arrays.copyOf(ga8VarArr, ga8VarArr.length);
            }
            if (aoaVar.j != null) {
                aoaVar2.j = new HashSet(aoaVar.j);
            }
            PersistableBundle persistableBundle = aoaVar.n;
            if (persistableBundle != null) {
                aoaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(aoaVar2.e)) {
                wd6.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = aoaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                wd6.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(aoaVar2);
        }
        jh9 jh9Var = new jh9();
        this.d.submit(new doa(this, arrayList, jh9Var, (byte) 1));
        return jh9Var;
    }

    @Override // coa
    public final List b() {
        return (List) this.d.submit(new ej7(this, (byte) 1)).get();
    }

    @Override // coa
    public final Object c() {
        jh9 jh9Var = new jh9();
        this.d.submit(new zt4(this, jh9Var, false, (byte) 13));
        return jh9Var;
    }

    @Override // coa
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        jh9 jh9Var = new jh9();
        this.d.submit(new doa(this, arrayList, jh9Var, (byte) 0));
        return jh9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            goa goaVar = (goa) obj;
            if (!TextUtils.isEmpty(goaVar.b)) {
                arrayList2.add(goaVar.b);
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
        goa goaVar = (goa) this.d.submit(new eoa(this, str)).get();
        if (goaVar == null) {
            return null;
        }
        String str2 = goaVar.a;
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
        if (TextUtils.isEmpty(goaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new ej7(goaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(jh9 jh9Var) {
        avd avdVar = new avd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        jh9 jh9Var2 = new jh9();
        this.e.submit(new zt4((Object) jh9Var2, (Object) avdVar, (byte) 14));
        jh9Var2.b(new zt4((Object) jh9Var2, (Object) jh9Var, (byte) 12), this.d);
    }
}
