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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends wta {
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
        threadPoolExecutor.submit(new p1e((Object) this, (Object) file, false, (byte) 10));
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

    @Override // wta
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uta utaVar = (uta) it.next();
            uta utaVar2 = new uta();
            utaVar2.a = utaVar.a;
            utaVar2.b = utaVar.b;
            Intent[] intentArr = utaVar.c;
            utaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            utaVar2.d = utaVar.d;
            utaVar2.e = utaVar.e;
            utaVar2.f = utaVar.f;
            utaVar2.g = utaVar.g;
            utaVar2.h = utaVar.h;
            utaVar2.k = utaVar.k;
            utaVar2.l = utaVar.l;
            utaVar2.m = utaVar.m;
            uf8[] uf8VarArr = utaVar.i;
            if (uf8VarArr != null) {
                utaVar2.i = (uf8[]) Arrays.copyOf(uf8VarArr, uf8VarArr.length);
            }
            if (utaVar.j != null) {
                utaVar2.j = new HashSet(utaVar.j);
            }
            PersistableBundle persistableBundle = utaVar.n;
            if (persistableBundle != null) {
                utaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(utaVar2.e)) {
                ji6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = utaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                ji6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(utaVar2);
        }
        pm9 pm9Var = new pm9();
        this.d.submit(new xta(this, arrayList, pm9Var, (byte) 1));
        return pm9Var;
    }

    @Override // wta
    public final List b() {
        return (List) this.d.submit(new ln7(this, (byte) 1)).get();
    }

    @Override // wta
    public final Object c() {
        pm9 pm9Var = new pm9();
        this.d.submit(new yw4(this, pm9Var, false, (byte) 13));
        return pm9Var;
    }

    @Override // wta
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        pm9 pm9Var = new pm9();
        this.d.submit(new xta(this, arrayList, pm9Var, (byte) 0));
        return pm9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            aua auaVar = (aua) obj;
            if (!TextUtils.isEmpty(auaVar.b)) {
                arrayList2.add(auaVar.b);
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
        aua auaVar = (aua) this.d.submit(new yta(this, str)).get();
        if (auaVar == null) {
            return null;
        }
        String str2 = auaVar.a;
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
        if (TextUtils.isEmpty(auaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new ln7(auaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(pm9 pm9Var) {
        p1e p1eVar = new p1e((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        pm9 pm9Var2 = new pm9();
        this.e.submit(new yw4((Object) pm9Var2, (Object) p1eVar, (byte) 14));
        pm9Var2.b(new yw4((Object) pm9Var2, (Object) pm9Var, (byte) 12), this.d);
    }
}
