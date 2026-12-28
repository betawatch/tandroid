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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends xra {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final bu b = new bu(0);
    public final bu c = new bu(0);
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
        threadPoolExecutor.submit(new zx4((Object) this, (Object) file, false, (byte) 13));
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

    @Override // xra
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vra vraVar = (vra) it.next();
            vra vraVar2 = new vra();
            vraVar2.a = vraVar.a;
            vraVar2.b = vraVar.b;
            Intent[] intentArr = vraVar.c;
            vraVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            vraVar2.d = vraVar.d;
            vraVar2.e = vraVar.e;
            vraVar2.f = vraVar.f;
            vraVar2.g = vraVar.g;
            vraVar2.h = vraVar.h;
            vraVar2.k = vraVar.k;
            vraVar2.l = vraVar.l;
            vraVar2.m = vraVar.m;
            of8[] of8VarArr = vraVar.i;
            if (of8VarArr != null) {
                vraVar2.i = (of8[]) Arrays.copyOf(of8VarArr, of8VarArr.length);
            }
            if (vraVar.j != null) {
                vraVar2.j = new HashSet(vraVar.j);
            }
            PersistableBundle persistableBundle = vraVar.n;
            if (persistableBundle != null) {
                vraVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(vraVar2.e)) {
                ji6.l("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = vraVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                ji6.l("Shortcut must have an intent");
                return null;
            }
            arrayList.add(vraVar2);
        }
        tl9 tl9Var = new tl9();
        this.d.submit(new yra(this, arrayList, tl9Var, (byte) 1));
        return tl9Var;
    }

    @Override // xra
    public final List b() {
        return (List) this.d.submit(new hn7(this, (byte) 1)).get();
    }

    @Override // xra
    public final Object c() {
        tl9 tl9Var = new tl9();
        this.d.submit(new zng(this, tl9Var, false, (byte) 11));
        return tl9Var;
    }

    @Override // xra
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        tl9 tl9Var = new tl9();
        this.d.submit(new yra(this, arrayList, tl9Var, (byte) 0));
        return tl9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bsa bsaVar = (bsa) obj;
            if (!TextUtils.isEmpty(bsaVar.b)) {
                arrayList2.add(bsaVar.b);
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
        bsa bsaVar = (bsa) this.d.submit(new zra(this, str)).get();
        if (bsaVar == null) {
            return null;
        }
        String str2 = bsaVar.a;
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
        if (TextUtils.isEmpty(bsaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new hn7(bsaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(tl9 tl9Var) {
        byte b = 12;
        zx4 zx4Var = new zx4((Object) this, (Object) new ArrayList(this.b.values()), false, b);
        tl9 tl9Var2 = new tl9();
        this.e.submit(new zng(tl9Var2, zx4Var, b));
        tl9Var2.b(new zng((Object) tl9Var2, (Object) tl9Var, (byte) 10), this.d);
    }
}
