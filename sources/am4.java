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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class am4 implements le9 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public am4(Set set, ru ruVar, String str, String str2, v3b v3bVar) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(set);
        this.b = unmodifiableSet;
        ru ruVar2 = ruVar == null ? Collections.EMPTY_MAP : ruVar;
        this.d = ruVar2;
        this.a = str;
        this.e = str2;
        this.f = v3bVar == null ? v3b.a : v3bVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = ruVar2.values().iterator();
        if (it.hasNext()) {
            throw yz6.j(it);
        }
        this.c = DesugarCollections.unmodifiableSet(hashSet);
    }

    public static synchronized void c(File file) {
        synchronized (am4.class) {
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

    @Override // me9
    public final Object get() {
        return new s2b((yta) ((le9) this.a).get(), (vsa) ((le9) this.b).get(), (usa) ((le9) this.c).get(), (ncc) ((le9) this.d).get(), (tc3) ((le9) this.e).get(), (p59) ((le9) this.f).get(), (k23) ((up4) this.h).b);
    }

    public am4(String str, am4 am4Var, bb7 bb7Var) {
        this.d = new vq4(this, false);
        this.e = new vq4(this, true);
        this.f = new m97((byte) 2);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new mt7(am4Var);
        this.c = bb7Var;
    }
}
