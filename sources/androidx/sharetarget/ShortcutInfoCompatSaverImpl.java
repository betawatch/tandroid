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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends gra {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final ct b = new ct(0);
    public final ct c = new ct(0);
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
        threadPoolExecutor.submit(new syd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // gra
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            era eraVar = (era) it.next();
            era eraVar2 = new era();
            eraVar2.a = eraVar.a;
            eraVar2.b = eraVar.b;
            Intent[] intentArr = eraVar.c;
            eraVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            eraVar2.d = eraVar.d;
            eraVar2.e = eraVar.e;
            eraVar2.f = eraVar.f;
            eraVar2.g = eraVar.g;
            eraVar2.h = eraVar.h;
            eraVar2.k = eraVar.k;
            eraVar2.l = eraVar.l;
            eraVar2.m = eraVar.m;
            jd8[] jd8VarArr = eraVar.i;
            if (jd8VarArr != null) {
                eraVar2.i = (jd8[]) Arrays.copyOf(jd8VarArr, jd8VarArr.length);
            }
            if (eraVar.j != null) {
                eraVar2.j = new HashSet(eraVar.j);
            }
            PersistableBundle persistableBundle = eraVar.n;
            if (persistableBundle != null) {
                eraVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(eraVar2.e)) {
                zf6.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = eraVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                zf6.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(eraVar2);
        }
        jk9 jk9Var = new jk9();
        this.d.submit(new hra(this, arrayList, jk9Var, (byte) 1));
        return jk9Var;
    }

    @Override // gra
    public final List b() {
        return (List) this.d.submit(new jl7(this, (byte) 1)).get();
    }

    @Override // gra
    public final Object c() {
        jk9 jk9Var = new jk9();
        this.d.submit(new yv4(this, jk9Var, false, (byte) 13));
        return jk9Var;
    }

    @Override // gra
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        jk9 jk9Var = new jk9();
        this.d.submit(new hra(this, arrayList, jk9Var, (byte) 0));
        return jk9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            kra kraVar = (kra) obj;
            if (!TextUtils.isEmpty(kraVar.b)) {
                arrayList2.add(kraVar.b);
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
        kra kraVar = (kra) this.d.submit(new ira(this, str)).get();
        if (kraVar == null) {
            return null;
        }
        String str2 = kraVar.a;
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
        if (TextUtils.isEmpty(kraVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new jl7(kraVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(jk9 jk9Var) {
        syd sydVar = new syd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        jk9 jk9Var2 = new jk9();
        this.e.submit(new yv4((Object) jk9Var2, (Object) sydVar, (byte) 14));
        jk9Var2.b(new yv4((Object) jk9Var2, (Object) jk9Var, (byte) 12), this.d);
    }
}
