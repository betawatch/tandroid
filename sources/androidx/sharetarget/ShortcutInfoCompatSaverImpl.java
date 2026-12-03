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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends zpa {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final bt b = new bt(0);
    public final bt c = new bt(0);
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
        threadPoolExecutor.submit(new dxd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // zpa
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xpa xpaVar = (xpa) it.next();
            xpa xpaVar2 = new xpa();
            xpaVar2.a = xpaVar.a;
            xpaVar2.b = xpaVar.b;
            Intent[] intentArr = xpaVar.c;
            xpaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            xpaVar2.d = xpaVar.d;
            xpaVar2.e = xpaVar.e;
            xpaVar2.f = xpaVar.f;
            xpaVar2.g = xpaVar.g;
            xpaVar2.h = xpaVar.h;
            xpaVar2.k = xpaVar.k;
            xpaVar2.l = xpaVar.l;
            xpaVar2.m = xpaVar.m;
            bc8[] bc8VarArr = xpaVar.i;
            if (bc8VarArr != null) {
                xpaVar2.i = (bc8[]) Arrays.copyOf(bc8VarArr, bc8VarArr.length);
            }
            if (xpaVar.j != null) {
                xpaVar2.j = new HashSet(xpaVar.j);
            }
            PersistableBundle persistableBundle = xpaVar.n;
            if (persistableBundle != null) {
                xpaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(xpaVar2.e)) {
                of6.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = xpaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                of6.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(xpaVar2);
        }
        dj9 dj9Var = new dj9();
        this.d.submit(new aqa(this, arrayList, dj9Var, (byte) 1));
        return dj9Var;
    }

    @Override // zpa
    public final List b() {
        return (List) this.d.submit(new yk7(this, (byte) 1)).get();
    }

    @Override // zpa
    public final Object c() {
        dj9 dj9Var = new dj9();
        this.d.submit(new pv4(this, dj9Var, false, (byte) 13));
        return dj9Var;
    }

    @Override // zpa
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        dj9 dj9Var = new dj9();
        this.d.submit(new aqa(this, arrayList, dj9Var, (byte) 0));
        return dj9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            eqa eqaVar = (eqa) obj;
            if (!TextUtils.isEmpty(eqaVar.b)) {
                arrayList2.add(eqaVar.b);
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
        eqa eqaVar = (eqa) this.d.submit(new bqa(this, str)).get();
        if (eqaVar == null) {
            return null;
        }
        String str2 = eqaVar.a;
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
        if (TextUtils.isEmpty(eqaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new yk7(eqaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(dj9 dj9Var) {
        dxd dxdVar = new dxd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        dj9 dj9Var2 = new dj9();
        this.e.submit(new pv4((Object) dj9Var2, (Object) dxdVar, (byte) 14));
        dj9Var2.b(new pv4((Object) dj9Var2, (Object) dj9Var, (byte) 12), this.d);
    }
}
