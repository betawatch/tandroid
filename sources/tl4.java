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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tl4 implements ie9 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public tl4(Set set, pu puVar, String str, String str2, n3b n3bVar) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(set);
        this.b = unmodifiableSet;
        pu puVar2 = puVar == null ? Collections.EMPTY_MAP : puVar;
        this.d = puVar2;
        this.a = str;
        this.e = str2;
        this.f = n3bVar == null ? n3b.a : n3bVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = puVar2.values().iterator();
        if (it.hasNext()) {
            throw qz6.k(it);
        }
        this.c = DesugarCollections.unmodifiableSet(hashSet);
    }

    public static synchronized void c(File file) {
        synchronized (tl4.class) {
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

    @Override // je9
    public final Object get() {
        return new k2b((rta) ((ie9) this.a).get(), (nsa) ((ie9) this.b).get(), (msa) ((ie9) this.c).get(), (rvd) ((ie9) this.d).get(), (lc3) ((ie9) this.e).get(), (k59) ((ie9) this.f).get(), (c23) ((zo4) this.h).b);
    }

    public tl4(String str, tl4 tl4Var, ta7 ta7Var) {
        this.d = new mq4(this, false);
        this.e = new mq4(this, true);
        this.f = new ys4((byte) 3);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new it7(tl4Var);
        this.c = ta7Var;
    }
}
