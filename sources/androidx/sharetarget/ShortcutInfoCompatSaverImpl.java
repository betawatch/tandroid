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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends tta {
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
        threadPoolExecutor.submit(new l1e((Object) this, (Object) file, false, (byte) 10));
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

    @Override // tta
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rta rtaVar = (rta) it.next();
            rta rtaVar2 = new rta();
            rtaVar2.a = rtaVar.a;
            rtaVar2.b = rtaVar.b;
            Intent[] intentArr = rtaVar.c;
            rtaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            rtaVar2.d = rtaVar.d;
            rtaVar2.e = rtaVar.e;
            rtaVar2.f = rtaVar.f;
            rtaVar2.g = rtaVar.g;
            rtaVar2.h = rtaVar.h;
            rtaVar2.k = rtaVar.k;
            rtaVar2.l = rtaVar.l;
            rtaVar2.m = rtaVar.m;
            rf8[] rf8VarArr = rtaVar.i;
            if (rf8VarArr != null) {
                rtaVar2.i = (rf8[]) Arrays.copyOf(rf8VarArr, rf8VarArr.length);
            }
            if (rtaVar.j != null) {
                rtaVar2.j = new HashSet(rtaVar.j);
            }
            PersistableBundle persistableBundle = rtaVar.n;
            if (persistableBundle != null) {
                rtaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(rtaVar2.e)) {
                gi6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = rtaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                gi6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(rtaVar2);
        }
        mm9 mm9Var = new mm9();
        this.d.submit(new uta(this, arrayList, mm9Var, (byte) 1));
        return mm9Var;
    }

    @Override // tta
    public final List b() {
        return (List) this.d.submit(new in7(this, (byte) 1)).get();
    }

    @Override // tta
    public final Object c() {
        mm9 mm9Var = new mm9();
        this.d.submit(new vw4(this, mm9Var, false, (byte) 13));
        return mm9Var;
    }

    @Override // tta
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        mm9 mm9Var = new mm9();
        this.d.submit(new uta(this, arrayList, mm9Var, (byte) 0));
        return mm9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xta xtaVar = (xta) obj;
            if (!TextUtils.isEmpty(xtaVar.b)) {
                arrayList2.add(xtaVar.b);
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
        xta xtaVar = (xta) this.d.submit(new vta(this, str)).get();
        if (xtaVar == null) {
            return null;
        }
        String str2 = xtaVar.a;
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
        if (TextUtils.isEmpty(xtaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new in7(xtaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(mm9 mm9Var) {
        l1e l1eVar = new l1e((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        mm9 mm9Var2 = new mm9();
        this.e.submit(new vw4((Object) mm9Var2, (Object) l1eVar, (byte) 14));
        mm9Var2.b(new vw4((Object) mm9Var2, (Object) mm9Var, (byte) 12), this.d);
    }
}
