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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends qta {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final pt b = new pt(0);
    public final pt c = new pt(0);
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
        threadPoolExecutor.submit(new b1e((Object) this, (Object) file, false, (byte) 10));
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

    @Override // qta
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ota otaVar = (ota) it.next();
            ota otaVar2 = new ota();
            otaVar2.a = otaVar.a;
            otaVar2.b = otaVar.b;
            Intent[] intentArr = otaVar.c;
            otaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            otaVar2.d = otaVar.d;
            otaVar2.e = otaVar.e;
            otaVar2.f = otaVar.f;
            otaVar2.g = otaVar.g;
            otaVar2.h = otaVar.h;
            otaVar2.k = otaVar.k;
            otaVar2.l = otaVar.l;
            otaVar2.m = otaVar.m;
            of8[] of8VarArr = otaVar.i;
            if (of8VarArr != null) {
                otaVar2.i = (of8[]) Arrays.copyOf(of8VarArr, of8VarArr.length);
            }
            if (otaVar.j != null) {
                otaVar2.j = new HashSet(otaVar.j);
            }
            PersistableBundle persistableBundle = otaVar.n;
            if (persistableBundle != null) {
                otaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(otaVar2.e)) {
                ei6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = otaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                ei6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(otaVar2);
        }
        jm9 jm9Var = new jm9();
        this.d.submit(new rta(this, arrayList, jm9Var, (byte) 1));
        return jm9Var;
    }

    @Override // qta
    public final List b() {
        return (List) this.d.submit(new fn7(this, (byte) 1)).get();
    }

    @Override // qta
    public final Object c() {
        jm9 jm9Var = new jm9();
        this.d.submit(new tw4(this, jm9Var, false, (byte) 13));
        return jm9Var;
    }

    @Override // qta
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        jm9 jm9Var = new jm9();
        this.d.submit(new rta(this, arrayList, jm9Var, (byte) 0));
        return jm9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            uta utaVar = (uta) obj;
            if (!TextUtils.isEmpty(utaVar.b)) {
                arrayList2.add(utaVar.b);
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
        uta utaVar = (uta) this.d.submit(new sta(this, str)).get();
        if (utaVar == null) {
            return null;
        }
        String str2 = utaVar.a;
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
        if (TextUtils.isEmpty(utaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new fn7(utaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(jm9 jm9Var) {
        b1e b1eVar = new b1e((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        jm9 jm9Var2 = new jm9();
        this.e.submit(new tw4((Object) jm9Var2, (Object) b1eVar, (byte) 14));
        jm9Var2.b(new tw4((Object) jm9Var2, (Object) jm9Var, (byte) 12), this.d);
    }
}
