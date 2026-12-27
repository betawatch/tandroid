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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends w1b {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final pu b = new pu(0);
    public final pu c = new pu(0);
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
        threadPoolExecutor.submit(new y15((Object) this, (Object) file, false, (byte) 13));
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

    @Override // w1b
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u1b u1bVar = (u1b) it.next();
            u1b u1bVar2 = new u1b();
            u1bVar2.a = u1bVar.a;
            u1bVar2.b = u1bVar.b;
            Intent[] intentArr = u1bVar.c;
            u1bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            u1bVar2.d = u1bVar.d;
            u1bVar2.e = u1bVar.e;
            u1bVar2.f = u1bVar.f;
            u1bVar2.g = u1bVar.g;
            u1bVar2.h = u1bVar.h;
            u1bVar2.k = u1bVar.k;
            u1bVar2.l = u1bVar.l;
            u1bVar2.m = u1bVar.m;
            sm8[] sm8VarArr = u1bVar.i;
            if (sm8VarArr != null) {
                u1bVar2.i = (sm8[]) Arrays.copyOf(sm8VarArr, sm8VarArr.length);
            }
            if (u1bVar.j != null) {
                u1bVar2.j = new HashSet(u1bVar.j);
            }
            PersistableBundle persistableBundle = u1bVar.n;
            if (persistableBundle != null) {
                u1bVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(u1bVar2.e)) {
                no6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = u1bVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                no6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(u1bVar2);
        }
        au9 au9Var = new au9();
        this.d.submit(new x1b(this, arrayList, au9Var, (byte) 1));
        return au9Var;
    }

    @Override // w1b
    public final List b() {
        return (List) this.d.submit(new wt7(this, (byte) 1)).get();
    }

    @Override // w1b
    public final Object c() {
        au9 au9Var = new au9();
        this.d.submit(new dwf(this, au9Var, false, (byte) 11));
        return au9Var;
    }

    @Override // w1b
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        au9 au9Var = new au9();
        this.d.submit(new x1b(this, arrayList, au9Var, (byte) 0));
        return au9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            a2b a2bVar = (a2b) obj;
            if (!TextUtils.isEmpty(a2bVar.b)) {
                arrayList2.add(a2bVar.b);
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
        a2b a2bVar = (a2b) this.d.submit(new y1b(this, str)).get();
        if (a2bVar == null) {
            return null;
        }
        String str2 = a2bVar.a;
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
        if (TextUtils.isEmpty(a2bVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new wt7(a2bVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(au9 au9Var) {
        byte b = 12;
        y15 y15Var = new y15((Object) this, (Object) new ArrayList(this.b.values()), false, b);
        au9 au9Var2 = new au9();
        this.e.submit(new dwf(au9Var2, y15Var, b));
        au9Var2.b(new dwf((Object) au9Var2, (Object) au9Var, (byte) 10), this.d);
    }
}
