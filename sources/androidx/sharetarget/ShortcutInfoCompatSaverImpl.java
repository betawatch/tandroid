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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends tra {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final ht b = new ht(0);
    public final ht c = new ht(0);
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
        threadPoolExecutor.submit(new xyd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // tra
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rra rraVar = (rra) it.next();
            rra rraVar2 = new rra();
            rraVar2.a = rraVar.a;
            rraVar2.b = rraVar.b;
            Intent[] intentArr = rraVar.c;
            rraVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            rraVar2.d = rraVar.d;
            rraVar2.e = rraVar.e;
            rraVar2.f = rraVar.f;
            rraVar2.g = rraVar.g;
            rraVar2.h = rraVar.h;
            rraVar2.k = rraVar.k;
            rraVar2.l = rraVar.l;
            rraVar2.m = rraVar.m;
            qd8[] qd8VarArr = rraVar.i;
            if (qd8VarArr != null) {
                rraVar2.i = (qd8[]) Arrays.copyOf(qd8VarArr, qd8VarArr.length);
            }
            if (rraVar.j != null) {
                rraVar2.j = new HashSet(rraVar.j);
            }
            PersistableBundle persistableBundle = rraVar.n;
            if (persistableBundle != null) {
                rraVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(rraVar2.e)) {
                eg6.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = rraVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                eg6.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(rraVar2);
        }
        uk9 uk9Var = new uk9();
        this.d.submit(new ura(this, arrayList, uk9Var, (byte) 1));
        return uk9Var;
    }

    @Override // tra
    public final List b() {
        return (List) this.d.submit(new pl7(this, (byte) 1)).get();
    }

    @Override // tra
    public final Object c() {
        uk9 uk9Var = new uk9();
        this.d.submit(new dw4(this, uk9Var, false, (byte) 13));
        return uk9Var;
    }

    @Override // tra
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        uk9 uk9Var = new uk9();
        this.d.submit(new ura(this, arrayList, uk9Var, (byte) 0));
        return uk9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xra xraVar = (xra) obj;
            if (!TextUtils.isEmpty(xraVar.b)) {
                arrayList2.add(xraVar.b);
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
        xra xraVar = (xra) this.d.submit(new vra(this, str)).get();
        if (xraVar == null) {
            return null;
        }
        String str2 = xraVar.a;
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
        if (TextUtils.isEmpty(xraVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new pl7(xraVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(uk9 uk9Var) {
        xyd xydVar = new xyd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        uk9 uk9Var2 = new uk9();
        this.e.submit(new dw4((Object) uk9Var2, (Object) xydVar, (byte) 14));
        uk9Var2.b(new dw4((Object) uk9Var2, (Object) uk9Var, (byte) 12), this.d);
    }
}
