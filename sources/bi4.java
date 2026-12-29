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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bi4 implements d79 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public bi4(Set set, bu buVar, String str, String str2, iua iuaVar) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(set);
        this.b = unmodifiableSet;
        bu buVar2 = buVar == null ? Collections.EMPTY_MAP : buVar;
        this.d = buVar2;
        this.a = str;
        this.e = str2;
        this.f = iuaVar == null ? iua.a : iuaVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = buVar2.values().iterator();
        if (it.hasNext()) {
            throw zt6.l(it);
        }
        this.c = DesugarCollections.unmodifiableSet(hashSet);
    }

    public static synchronized void c(File file) {
        synchronized (bi4.class) {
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

    @Override // e79
    public final Object get() {
        return new fta((cla) ((d79) this.a).get(), (zja) ((d79) this.b).get(), (yja) ((d79) this.c).get(), (upe) ((d79) this.d).get(), (p93) ((d79) this.e).get(), (ny8) ((d79) this.f).get(), (jz2) ((zd3) this.h).b);
    }

    public bi4(String str, bi4 bi4Var, d57 d57Var) {
        this.d = new tm4(this, false);
        this.e = new tm4(this, true);
        this.f = new lj2((byte) 3);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new kn7(bi4Var);
        this.c = d57Var;
    }
}
