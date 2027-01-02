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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends cia {
    public static final Object h = new Object();
    public static volatile ShortcutInfoCompatSaverImpl i;
    public final Context a;
    public final cu b = new cu(0);
    public final cu c = new cu(0);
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
        threadPoolExecutor.submit(new qt4((Object) this, (Object) file, false, (byte) 13));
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

    @Override // cia
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            aia aiaVar = (aia) it.next();
            aia aiaVar2 = new aia();
            aiaVar2.a = aiaVar.a;
            aiaVar2.b = aiaVar.b;
            Intent[] intentArr = aiaVar.c;
            aiaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            aiaVar2.d = aiaVar.d;
            aiaVar2.e = aiaVar.e;
            aiaVar2.f = aiaVar.f;
            aiaVar2.g = aiaVar.g;
            aiaVar2.h = aiaVar.h;
            aiaVar2.k = aiaVar.k;
            aiaVar2.l = aiaVar.l;
            aiaVar2.m = aiaVar.m;
            t98[] t98VarArr = aiaVar.i;
            if (t98VarArr != null) {
                aiaVar2.i = (t98[]) Arrays.copyOf(t98VarArr, t98VarArr.length);
            }
            if (aiaVar.j != null) {
                aiaVar2.j = new HashSet(aiaVar.j);
            }
            PersistableBundle persistableBundle = aiaVar.n;
            if (persistableBundle != null) {
                aiaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(aiaVar2.e)) {
                ld6.l("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = aiaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                ld6.l("Shortcut must have an intent");
                return null;
            }
            arrayList.add(aiaVar2);
        }
        ee9 ee9Var = new ee9();
        this.d.submit(new dia(this, arrayList, ee9Var, (byte) 1));
        return ee9Var;
    }

    @Override // cia
    public final List b() {
        return (List) this.d.submit(new rh7(this, (byte) 1)).get();
    }

    @Override // cia
    public final Object c() {
        ee9 ee9Var = new ee9();
        this.d.submit(new azg(this, ee9Var, false, (byte) 11));
        return ee9Var;
    }

    @Override // cia
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        ee9 ee9Var = new ee9();
        this.d.submit(new dia(this, arrayList, ee9Var, (byte) 0));
        return ee9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gia giaVar = (gia) obj;
            if (!TextUtils.isEmpty(giaVar.b)) {
                arrayList2.add(giaVar.b);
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
        gia giaVar = (gia) this.d.submit(new eia(this, str)).get();
        if (giaVar == null) {
            return null;
        }
        String str2 = giaVar.a;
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
        if (TextUtils.isEmpty(giaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new rh7(giaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(ee9 ee9Var) {
        byte b = 12;
        qt4 qt4Var = new qt4((Object) this, (Object) new ArrayList(this.b.values()), false, b);
        ee9 ee9Var2 = new ee9();
        this.e.submit(new azg(ee9Var2, qt4Var, b));
        ee9Var2.b(new azg((Object) ee9Var2, (Object) ee9Var, (byte) 10), this.d);
    }
}
