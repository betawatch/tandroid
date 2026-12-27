// default package

import android.util.Log;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sl4 implements id9 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public sl4(Set set, pu puVar, String str, String str2, o2b o2bVar) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(set);
        this.b = unmodifiableSet;
        pu puVar2 = puVar == null ? Collections.EMPTY_MAP : puVar;
        this.d = puVar2;
        this.a = str;
        this.e = str2;
        this.f = o2bVar == null ? o2b.a : o2bVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = puVar2.values().iterator();
        if (it.hasNext()) {
            throw cz6.k(it);
        }
        this.c = DesugarCollections.unmodifiableSet(hashSet);
    }

    public static synchronized void c(File file) {
        synchronized (sl4.class) {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        }
    }

    public static boolean d(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                d(file2);
            }
        }
        return file.delete();
    }

    public static List e(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    public final void a(String str) {
        File file = new File((File) this.b, str);
        if (file.exists() && d(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public final File b(String str, String str2) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    @Override // jd9
    public final Object get() {
        return new l1b((rsa) ((id9) this.a).get(), (ora) ((id9) this.b).get(), (nra) ((id9) this.c).get(), (eud) ((id9) this.d).get(), (kc3) ((id9) this.e).get(), (l49) ((id9) this.f).get(), (b23) ((yo4) this.h).b);
    }

    public sl4(String str, sl4 sl4Var, fa7 fa7Var) {
        this.d = new lq4(this, false);
        this.e = new lq4(this, true);
        this.f = new xs4((byte) 3);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new us7(sl4Var);
        this.c = fa7Var;
    }
}
