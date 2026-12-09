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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ShortcutInfoCompatSaverImpl extends psa {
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
        threadPoolExecutor.submit(new qzd((Object) this, (Object) file, false, (byte) 10));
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

    @Override // psa
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nsa nsaVar = (nsa) it.next();
            nsa nsaVar2 = new nsa();
            nsaVar2.a = nsaVar.a;
            nsaVar2.b = nsaVar.b;
            Intent[] intentArr = nsaVar.c;
            nsaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            nsaVar2.d = nsaVar.d;
            nsaVar2.e = nsaVar.e;
            nsaVar2.f = nsaVar.f;
            nsaVar2.g = nsaVar.g;
            nsaVar2.h = nsaVar.h;
            nsaVar2.k = nsaVar.k;
            nsaVar2.l = nsaVar.l;
            nsaVar2.m = nsaVar.m;
            ve8[] ve8VarArr = nsaVar.i;
            if (ve8VarArr != null) {
                nsaVar2.i = (ve8[]) Arrays.copyOf(ve8VarArr, ve8VarArr.length);
            }
            if (nsaVar.j != null) {
                nsaVar2.j = new HashSet(nsaVar.j);
            }
            PersistableBundle persistableBundle = nsaVar.n;
            if (persistableBundle != null) {
                nsaVar2.n = persistableBundle;
            }
            if (TextUtils.isEmpty(nsaVar2.e)) {
                jh6.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intentArr2 = nsaVar2.c;
            if (intentArr2 == null || intentArr2.length == 0) {
                jh6.j("Shortcut must have an intent");
                return null;
            }
            arrayList.add(nsaVar2);
        }
        ol9 ol9Var = new ol9();
        this.d.submit(new qsa(this, arrayList, ol9Var, (byte) 1));
        return ol9Var;
    }

    @Override // psa
    public final List b() {
        return (List) this.d.submit(new vm7(this, (byte) 1)).get();
    }

    @Override // psa
    public final Object c() {
        ol9 ol9Var = new ol9();
        this.d.submit(new iw4(this, ol9Var, false, (byte) 13));
        return ol9Var;
    }

    @Override // psa
    public final Object d(List list) {
        ArrayList arrayList = new ArrayList(list);
        ol9 ol9Var = new ol9();
        this.d.submit(new qsa(this, arrayList, ol9Var, (byte) 0));
        return ol9Var;
    }

    public final void e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tsa tsaVar = (tsa) obj;
            if (!TextUtils.isEmpty(tsaVar.b)) {
                arrayList2.add(tsaVar.b);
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
        tsa tsaVar = (tsa) this.d.submit(new rsa(this, str)).get();
        if (tsaVar == null) {
            return null;
        }
        String str2 = tsaVar.a;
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
        if (TextUtils.isEmpty(tsaVar.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new vm7(tsaVar, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.c(bitmap);
        }
        return null;
    }

    public final void h(ol9 ol9Var) {
        qzd qzdVar = new qzd((Object) this, (Object) new ArrayList(this.b.values()), false, (byte) 9);
        ol9 ol9Var2 = new ol9();
        this.e.submit(new iw4((Object) ol9Var2, (Object) qzdVar, (byte) 14));
        ol9Var2.b(new iw4((Object) ol9Var2, (Object) ol9Var, (byte) 12), this.d);
    }
}
