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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kw6 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f = new lw6();
    public Object g = new ow6();
    public Object h = Collections.EMPTY_LIST;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public kw6() {
        mp4 mp4Var = vr5.b;
        this.i = wd9.e;
        this.l = new qw6();
        this.m = tw6.d;
        this.a = -9223372036854775807L;
    }

    public static /* bridge */ /* synthetic */ void b(kw6 kw6Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) kw6Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) kw6Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) kw6Var.d).get(i)).intValue(), i);
        }
    }

    public final ww6 a() {
        sw6 sw6Var;
        ow6 ow6Var = (ow6) this.g;
        a7i.q(ow6Var.b == null || ow6Var.a != null);
        Uri uri = (Uri) this.e;
        if (uri != null) {
            String str = (String) this.c;
            ow6 ow6Var2 = (ow6) this.g;
            sw6Var = new sw6(uri, str, ow6Var2.a != null ? new pw6(ow6Var2) : null, (jw6) this.j, (List) this.h, (String) this.d, (vr5) this.i, this.a);
        } else {
            sw6Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        lw6 lw6Var = (lw6) this.f;
        lw6Var.getClass();
        nw6 nw6Var = new nw6(lw6Var);
        qw6 qw6Var = (qw6) this.l;
        qw6Var.getClass();
        rw6 rw6Var = new rw6(qw6Var);
        ex6 ex6Var = (ex6) this.k;
        if (ex6Var == null) {
            ex6Var = ex6.M;
        }
        return new ww6(str3, nw6Var, sw6Var, rw6Var, ex6Var, (tw6) this.m);
    }

    public final void c() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((ioi) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((od9) this.i).removeCallbacks((bz3) this.j);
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
        z6i.e("Must be called from the main thread.");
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
        ie9 ie9Var = (ie9) this.c;
        ie9Var.getClass();
        z6i.e("Must be called from the main thread.");
        if (ie9Var.w()) {
            sjg sjgVar = new sjg(ie9Var);
            ie9.x(sjgVar);
            basePendingResult2 = sjgVar;
        } else {
            basePendingResult2 = ie9.t();
        }
        this.l = basePendingResult2;
        basePendingResult2.i(new sii(this, (byte) 0));
    }

    public final long e() {
        y37 e = ((ie9) this.c).e();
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
