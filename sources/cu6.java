// default package

import android.net.Uri;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cu6 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f = new du6();
    public Object g = new gu6();
    public Object h = Collections.EMPTY_LIST;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public cu6() {
        sn4 sn4Var = xp5.b;
        this.i = da9.e;
        this.l = new iu6();
        this.m = mu6.d;
        this.a = -9223372036854775807L;
    }

    public static /* bridge */ /* synthetic */ void b(cu6 cu6Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) cu6Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) cu6Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) cu6Var.d).get(i)).intValue(), i);
        }
    }

    public final pu6 a() {
        ku6 ku6Var;
        gu6 gu6Var = (gu6) this.g;
        d7i.q(gu6Var.b == null || gu6Var.a != null);
        Uri uri = (Uri) this.e;
        if (uri != null) {
            String str = (String) this.c;
            gu6 gu6Var2 = (gu6) this.g;
            ku6Var = new ku6(uri, str, gu6Var2.a != null ? new hu6(gu6Var2) : null, (bu6) this.j, (List) this.h, (String) this.d, (xp5) this.i, this.a);
        } else {
            ku6Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        du6 du6Var = (du6) this.f;
        du6Var.getClass();
        fu6 fu6Var = new fu6(du6Var);
        iu6 iu6Var = (iu6) this.l;
        iu6Var.getClass();
        ju6 ju6Var = new ju6(iu6Var);
        xu6 xu6Var = (xu6) this.k;
        if (xu6Var == null) {
            xu6Var = xu6.M;
        }
        return new pu6(str3, fu6Var, ku6Var, ju6Var, xu6Var, (mu6) this.m);
    }

    public final void c() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((boi) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((v99) this.i).removeCallbacks((ox3) this.j);
        ((ArrayDeque) this.h).clear();
        BasePendingResult basePendingResult = (BasePendingResult) this.l;
        if (basePendingResult != null) {
            basePendingResult.c();
            this.l = null;
        }
        BasePendingResult basePendingResult2 = (BasePendingResult) this.k;
        if (basePendingResult2 != null) {
            basePendingResult2.c();
            this.k = null;
        }
        g();
        f();
    }

    public final void d() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        c7i.e("Must be called from the main thread.");
        if (this.a == 0 || (basePendingResult = (BasePendingResult) this.l) != null) {
            return;
        }
        if (basePendingResult != null) {
            basePendingResult.c();
            this.l = null;
        }
        BasePendingResult basePendingResult3 = (BasePendingResult) this.k;
        if (basePendingResult3 != null) {
            basePendingResult3.c();
            this.k = null;
        }
        pa9 pa9Var = (pa9) this.c;
        pa9Var.getClass();
        c7i.e("Must be called from the main thread.");
        if (pa9Var.w()) {
            mjg mjgVar = new mjg(pa9Var);
            pa9.x(mjgVar);
            basePendingResult2 = mjgVar;
        } else {
            basePendingResult2 = pa9.t();
        }
        this.l = basePendingResult2;
        basePendingResult2.i(new mii(this, (byte) 0));
    }

    public final long e() {
        q17 e = ((pa9) this.c).e();
        if (e == null) {
            return 0L;
        }
        MediaInfo mediaInfo = e.a;
        int i = mediaInfo == null ? -1 : mediaInfo.b;
        int i2 = e.e;
        int i3 = e.f;
        int i4 = e.x;
        if (i2 == 1) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        return 0L;
                    }
                } else if (i != 2) {
                    return 0L;
                }
            }
            if (i4 == 0) {
                return 0L;
            }
        }
        return e.b;
    }

    public final void f() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void g() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void h() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void i() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }
}
