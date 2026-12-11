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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends hsa {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final ot b = new ot(0);
    public final ot c = new ot(0);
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
        threadPoolExecutor.submit(new jzd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // hsa
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fsa fsaVar = (fsa) it.next();
            fsa fsaVar2 = new fsa();
            fsaVar2.a = fsaVar.a;
            fsaVar2.b = fsaVar.b;
            Intent[] intentArr = fsaVar.c;
            fsaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            fsaVar2.d = fsaVar.d;
            fsaVar2.e = fsaVar.e;
            fsaVar2.f = fsaVar.f;
            fsaVar2.g = fsaVar.g;
            fsaVar2.h = fsaVar.h;
            fsaVar2.k = fsaVar.k;
            fsaVar2.l = fsaVar.l;
            fsaVar2.m = fsaVar.m;
            me8[] me8VarArr = fsaVar.i;
            if (me8VarArr != null) {
                fsaVar2.i = (me8[]) Arrays.copyOf(me8VarArr, me8VarArr.length);
            }
            if (fsaVar.j != null) {
                fsaVar2.j = new HashSet(fsaVar.j);
            }
            PersistableBundle persistableBundle = fsaVar.n;
            if (persistableBundle != null) {
                fsaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(fsaVar2.e)) {
                ih6.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = fsaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                ih6.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(fsaVar2);
        }
        gl9 gl9Var = new gl9();
        this.d.submit(new isa(this, arrayList, gl9Var, (byte) 1));
        return gl9Var;
    }

    @Override // hsa
    public final List b() {
        return (List) this.d.submit(new im7(this, (byte) 1)).get();
    }

    @Override // hsa
    public final Object c() {
        gl9 gl9Var = new gl9();
        this.d.submit(new gw4(this, gl9Var, false, (byte) 13));
        return gl9Var;
    }

    @Override // hsa
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        gl9 gl9Var = new gl9();
        this.d.submit(new isa(this, arrayList, gl9Var, (byte) 0));
        return gl9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            lsa lsaVar = (lsa) obj;
            if (!TextUtils.isEmpty(lsaVar.b)) {
                arrayList2.add(lsaVar.b);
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
        lsa lsaVar = (lsa) this.d.submit(new jsa(this, str)).get();
        if (lsaVar == null) {
            return null;
        }
        String str2 = lsaVar.a;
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
        if (TextUtils.isEmpty(lsaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new im7(lsaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(gl9 gl9Var) {
        jzd jzdVar = new jzd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        gl9 gl9Var2 = new gl9();
        this.e.submit(new gw4((Object) gl9Var2, (Object) jzdVar, (byte) 14));
        gl9Var2.b(new gw4((Object) gl9Var2, (Object) gl9Var, (byte) 12), this.d);
    }
}
