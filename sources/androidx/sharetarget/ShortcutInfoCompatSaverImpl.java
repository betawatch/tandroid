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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends nva {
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
        threadPoolExecutor.submit(new y4e((Object) this, (Object) file, false, (byte) 10));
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

    @Override // nva
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lva lvaVar = (lva) it.next();
            lva lvaVar2 = new lva();
            lvaVar2.a = lvaVar.a;
            lvaVar2.b = lvaVar.b;
            Intent[] intentArr = lvaVar.c;
            lvaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            lvaVar2.d = lvaVar.d;
            lvaVar2.e = lvaVar.e;
            lvaVar2.f = lvaVar.f;
            lvaVar2.g = lvaVar.g;
            lvaVar2.h = lvaVar.h;
            lvaVar2.k = lvaVar.k;
            lvaVar2.l = lvaVar.l;
            lvaVar2.m = lvaVar.m;
            ih8[] ih8VarArr = lvaVar.i;
            if (ih8VarArr != null) {
                lvaVar2.i = (ih8[]) Arrays.copyOf(ih8VarArr, ih8VarArr.length);
            }
            if (lvaVar.j != null) {
                lvaVar2.j = new HashSet(lvaVar.j);
            }
            PersistableBundle persistableBundle = lvaVar.n;
            if (persistableBundle != null) {
                lvaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(lvaVar2.e)) {
                vi6.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = lvaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                vi6.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(lvaVar2);
        }
        mo9 mo9Var = new mo9();
        this.d.submit(new ova(this, arrayList, mo9Var, (byte) 1));
        return mo9Var;
    }

    @Override // nva
    public final List b() {
        return (List) this.d.submit(new no7(this, (byte) 1)).get();
    }

    @Override // nva
    public final Object c() {
        mo9 mo9Var = new mo9();
        this.d.submit(new dx4(this, mo9Var, false, (byte) 13));
        return mo9Var;
    }

    @Override // nva
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        mo9 mo9Var = new mo9();
        this.d.submit(new ova(this, arrayList, mo9Var, (byte) 0));
        return mo9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            rva rvaVar = (rva) obj;
            if (!TextUtils.isEmpty(rvaVar.b)) {
                arrayList2.add(rvaVar.b);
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
        rva rvaVar = (rva) this.d.submit(new pva(this, str)).get();
        if (rvaVar == null) {
            return null;
        }
        String str2 = rvaVar.a;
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
        if (TextUtils.isEmpty(rvaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new no7(rvaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(mo9 mo9Var) {
        y4e y4eVar = new y4e((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        mo9 mo9Var2 = new mo9();
        this.e.submit(new dx4((Object) mo9Var2, (Object) y4eVar, (byte) 14));
        mo9Var2.b(new dx4((Object) mo9Var2, (Object) mo9Var, (byte) 12), this.d);
    }
}
