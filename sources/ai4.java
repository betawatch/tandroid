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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ai4 implements l59 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public ai4(Set set, bu buVar, String str, String str2, psa psaVar) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(set);
        this.b = unmodifiableSet;
        bu buVar2 = buVar == null ? Collections.EMPTY_MAP : buVar;
        this.d = buVar2;
        this.a = str;
        this.e = str2;
        this.f = psaVar == null ? psa.a : psaVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = buVar2.values().iterator();
        if (it.hasNext()) {
            throw ss6.l(it);
        }
        this.c = DesugarCollections.unmodifiableSet(hashSet);
    }

    public static synchronized void c(File file) {
        synchronized (ai4.class) {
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

    @Override // m59
    public final Object get() {
        return new mra((hja) ((l59) this.a).get(), (fia) ((l59) this.b).get(), (eia) ((l59) this.c).get(), (tme) ((l59) this.d).get(), (o93) ((l59) this.e).get(), (ww8) ((l59) this.f).get(), (hz2) ((yd3) this.h).b);
    }

    public ai4(String str, ai4 ai4Var, w37 w37Var) {
        this.d = new sm4(this, false);
        this.e = new sm4(this, true);
        this.f = new kj2((byte) 3);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new fm7(ai4Var);
        this.c = w37Var;
    }
}
