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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends jpa {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final os b = new os(0);
    public final os c = new os(0);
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
        threadPoolExecutor.submit(new dwd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // jpa
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hpa hpaVar = (hpa) it.next();
            hpa hpaVar2 = new hpa();
            hpaVar2.a = hpaVar.a;
            hpaVar2.b = hpaVar.b;
            Intent[] intentArr = hpaVar.c;
            hpaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            hpaVar2.d = hpaVar.d;
            hpaVar2.e = hpaVar.e;
            hpaVar2.f = hpaVar.f;
            hpaVar2.g = hpaVar.g;
            hpaVar2.h = hpaVar.h;
            hpaVar2.k = hpaVar.k;
            hpaVar2.l = hpaVar.l;
            hpaVar2.m = hpaVar.m;
            kb8[] kb8VarArr = hpaVar.i;
            if (kb8VarArr != null) {
                hpaVar2.i = (kb8[]) Arrays.copyOf(kb8VarArr, kb8VarArr.length);
            }
            if (hpaVar.j != null) {
                hpaVar2.j = new HashSet(hpaVar.j);
            }
            PersistableBundle persistableBundle = hpaVar.n;
            if (persistableBundle != null) {
                hpaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(hpaVar2.e)) {
                ue6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = hpaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                ue6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(hpaVar2);
        }
        ni9 ni9Var = new ni9();
        this.d.submit(new kpa(this, arrayList, ni9Var, (byte) 1));
        return ni9Var;
    }

    @Override // jpa
    public final List b() {
        return (List) this.d.submit(new fk7(this, (byte) 1)).get();
    }

    @Override // jpa
    public final Object c() {
        ni9 ni9Var = new ni9();
        this.d.submit(new wu4(this, ni9Var, false, (byte) 13));
        return ni9Var;
    }

    @Override // jpa
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        ni9 ni9Var = new ni9();
        this.d.submit(new kpa(this, arrayList, ni9Var, (byte) 0));
        return ni9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            npa npaVar = (npa) obj;
            if (!TextUtils.isEmpty(npaVar.b)) {
                arrayList2.add(npaVar.b);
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
        npa npaVar = (npa) this.d.submit(new lpa(this, str)).get();
        if (npaVar == null) {
            return null;
        }
        String str2 = npaVar.a;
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
        if (TextUtils.isEmpty(npaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new fk7(npaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(ni9 ni9Var) {
        dwd dwdVar = new dwd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        ni9 ni9Var2 = new ni9();
        this.e.submit(new wu4((Object) ni9Var2, (Object) dwdVar, (byte) 14));
        ni9Var2.b(new wu4((Object) ni9Var2, (Object) ni9Var, (byte) 12), this.d);
    }
}
