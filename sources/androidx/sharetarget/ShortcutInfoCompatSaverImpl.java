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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends uta {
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
        threadPoolExecutor.submit(new n1e((Object) this, (Object) file, false, (byte) 10));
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

    @Override // uta
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sta staVar = (sta) it.next();
            sta staVar2 = new sta();
            staVar2.a = staVar.a;
            staVar2.b = staVar.b;
            Intent[] intentArr = staVar.c;
            staVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            staVar2.d = staVar.d;
            staVar2.e = staVar.e;
            staVar2.f = staVar.f;
            staVar2.g = staVar.g;
            staVar2.h = staVar.h;
            staVar2.k = staVar.k;
            staVar2.l = staVar.l;
            staVar2.m = staVar.m;
            sf8[] sf8VarArr = staVar.i;
            if (sf8VarArr != null) {
                staVar2.i = (sf8[]) Arrays.copyOf(sf8VarArr, sf8VarArr.length);
            }
            if (staVar.j != null) {
                staVar2.j = new HashSet(staVar.j);
            }
            PersistableBundle persistableBundle = staVar.n;
            if (persistableBundle != null) {
                staVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(staVar2.e)) {
                hi6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = staVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                hi6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(staVar2);
        }
        nm9 nm9Var = new nm9();
        this.d.submit(new vta(this, arrayList, nm9Var, (byte) 1));
        return nm9Var;
    }

    @Override // uta
    public final List b() {
        return (List) this.d.submit(new jn7(this, (byte) 1)).get();
    }

    @Override // uta
    public final Object c() {
        nm9 nm9Var = new nm9();
        this.d.submit(new ww4(this, nm9Var, false, (byte) 13));
        return nm9Var;
    }

    @Override // uta
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        nm9 nm9Var = new nm9();
        this.d.submit(new vta(this, arrayList, nm9Var, (byte) 0));
        return nm9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            yta ytaVar = (yta) obj;
            if (!TextUtils.isEmpty(ytaVar.b)) {
                arrayList2.add(ytaVar.b);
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
        yta ytaVar = (yta) this.d.submit(new wta(this, str)).get();
        if (ytaVar == null) {
            return null;
        }
        String str2 = ytaVar.a;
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
        if (TextUtils.isEmpty(ytaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new jn7(ytaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(nm9 nm9Var) {
        n1e n1eVar = new n1e((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        nm9 nm9Var2 = new nm9();
        this.e.submit(new ww4((Object) nm9Var2, (Object) n1eVar, (byte) 14));
        nm9Var2.b(new ww4((Object) nm9Var2, (Object) nm9Var, (byte) 12), this.d);
    }
}
