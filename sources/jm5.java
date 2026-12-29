// default package

import android.content.Context;
import android.os.Build;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jm5 {
    public static final eu8 b = new eu8("fire-global");
    public static final eu8 c = new eu8("fire-count");
    public static final eu8 d = new eu8("last-used-date");
    public final e26 a;

    public jm5(Context context, String str) {
        this.a = new e26(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        return Build.VERSION.SDK_INT >= 26 ? DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE) : new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static eu8 d(nr7 nr7Var, String str) {
        for (Map.Entry entry : nr7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((eu8) entry.getKey()).a;
                        str2.getClass();
                        return new eu8(str2);
                    }
                }
            }
        }
        return null;
    }

    public static void f(nr7 nr7Var, String str) {
        eu8 d2 = d(nr7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) jth.a(nr7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (!hashSet.isEmpty()) {
            nr7Var.d(d2, hashSet);
        } else {
            nr7Var.b();
            nr7Var.a.remove(d2);
        }
    }

    public final synchronized void a() {
        this.a.a(new kz2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) rwg.a(new v93(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new yb0(((eu8) entry.getKey()).a, new ArrayList(hashSet)));
                }
            }
        }
        j(System.currentTimeMillis());
        return arrayList;
    }

    public final synchronized void e() {
        this.a.a(new z1(this, c(System.currentTimeMillis())));
    }

    public final synchronized boolean g(long j) {
        return h(b, j);
    }

    public final synchronized boolean h(eu8 eu8Var, long j) {
        if (c(((Long) this.a.b(eu8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                eu8 eu8Var = new eu8(str);
                this.a.a(new i33(this, c2, str, eu8Var, (byte) 2));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void j(final long j) {
        this.a.a(new xw4() { // from class: im5
            @Override // xw4
            public final Object invoke(Object obj) {
                ((nr7) obj).c(jm5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
