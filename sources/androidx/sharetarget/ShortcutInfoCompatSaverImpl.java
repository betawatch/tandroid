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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends kpa {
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
        threadPoolExecutor.submit(new ewd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // kpa
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ipa ipaVar = (ipa) it.next();
            ipa ipaVar2 = new ipa();
            ipaVar2.a = ipaVar.a;
            ipaVar2.b = ipaVar.b;
            Intent[] intentArr = ipaVar.c;
            ipaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            ipaVar2.d = ipaVar.d;
            ipaVar2.e = ipaVar.e;
            ipaVar2.f = ipaVar.f;
            ipaVar2.g = ipaVar.g;
            ipaVar2.h = ipaVar.h;
            ipaVar2.k = ipaVar.k;
            ipaVar2.l = ipaVar.l;
            ipaVar2.m = ipaVar.m;
            lb8[] lb8VarArr = ipaVar.i;
            if (lb8VarArr != null) {
                ipaVar2.i = (lb8[]) Arrays.copyOf(lb8VarArr, lb8VarArr.length);
            }
            if (ipaVar.j != null) {
                ipaVar2.j = new HashSet(ipaVar.j);
            }
            PersistableBundle persistableBundle = ipaVar.n;
            if (persistableBundle != null) {
                ipaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(ipaVar2.e)) {
                te6.i("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = ipaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                te6.i("Shortcut must have an intent");
                return null;
            }
            arrayList.add(ipaVar2);
        }
        ni9 ni9Var = new ni9();
        this.d.submit(new lpa(this, arrayList, ni9Var, (byte) 1));
        return ni9Var;
    }

    @Override // kpa
    public final List b() {
        return (List) this.d.submit(new fk7(this, (byte) 1)).get();
    }

    @Override // kpa
    public final Object c() {
        ni9 ni9Var = new ni9();
        this.d.submit(new vu4(this, ni9Var, false, (byte) 13));
        return ni9Var;
    }

    @Override // kpa
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        ni9 ni9Var = new ni9();
        this.d.submit(new lpa(this, arrayList, ni9Var, (byte) 0));
        return ni9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            opa opaVar = (opa) obj;
            if (!TextUtils.isEmpty(opaVar.b)) {
                arrayList2.add(opaVar.b);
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
        opa opaVar = (opa) this.d.submit(new mpa(this, str)).get();
        if (opaVar == null) {
            return null;
        }
        String str2 = opaVar.a;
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
        if (TextUtils.isEmpty(opaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new fk7(opaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(ni9 ni9Var) {
        ewd ewdVar = new ewd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        ni9 ni9Var2 = new ni9();
        this.e.submit(new vu4((Object) ni9Var2, (Object) ewdVar, (byte) 14));
        ni9Var2.b(new vu4((Object) ni9Var2, (Object) ni9Var, (byte) 12), this.d);
    }
}
