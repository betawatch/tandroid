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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ee4 implements my8 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public ee4(Set set, cu cuVar, String str, String str2, uia uiaVar) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(set);
        this.b = unmodifiableSet;
        cu cuVar2 = cuVar == null ? Collections.EMPTY_MAP : cuVar;
        this.d = cuVar2;
        this.a = str;
        this.e = str2;
        this.f = uiaVar == null ? uia.a : uiaVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = cuVar2.values().iterator();
        if (it.hasNext()) {
            throw tm6.m(it);
        }
        this.c = DesugarCollections.unmodifiableSet(hashSet);
    }

    public static synchronized void c(File file) {
        synchronized (ee4.class) {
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

    @Override // ny8
    public final Object get() {
        return new qha((faa) ((my8) this.a).get(), (e9a) ((my8) this.b).get(), (d9a) ((my8) this.c).get(), (uye) ((my8) this.d).get(), (w63) ((my8) this.e).get(), (kq8) ((my8) this.f).get(), (uw2) ((v9) this.h).a);
    }

    public ee4(String str, ee4 ee4Var, yy6 yy6Var) {
        this.d = new mi4(this, false);
        this.e = new mi4(this, true);
        this.f = new ql7((byte) 1);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new pg7(ee4Var);
        this.c = yy6Var;
    }
}
