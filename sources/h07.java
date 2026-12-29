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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h07 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f = new i07();
    public Object g = new l07();
    public Object h = Collections.EMPTY_LIST;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public h07() {
        yr4 yr4Var = fv5.b;
        this.i = gj9.e;
        this.l = new n07();
        this.m = q07.d;
        this.a = -9223372036854775807L;
    }

    public static /* bridge */ /* synthetic */ void b(h07 h07Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) h07Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) h07Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) h07Var.d).get(i)).intValue(), i);
        }
    }

    public final u07 a() {
        p07 p07Var;
        l07 l07Var = (l07) this.g;
        wyh.q(l07Var.b == null || l07Var.a != null);
        Uri uri = (Uri) this.e;
        if (uri != null) {
            String str = (String) this.c;
            l07 l07Var2 = (l07) this.g;
            p07Var = new p07(uri, str, l07Var2.a != null ? new m07(l07Var2) : null, (g07) this.j, (List) this.h, (String) this.d, (fv5) this.i, this.a);
        } else {
            p07Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        i07 i07Var = (i07) this.f;
        i07Var.getClass();
        k07 k07Var = new k07(i07Var);
        n07 n07Var = (n07) this.l;
        n07Var.getClass();
        o07 o07Var = new o07(n07Var);
        c17 c17Var = (c17) this.k;
        if (c17Var == null) {
            c17Var = c17.M;
        }
        return new u07(str3, k07Var, p07Var, o07Var, c17Var, (q07) this.m);
    }

    public final void c() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((xgi) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((yi9) this.i).removeCallbacks((s04) this.j);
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
        ryh.e("Must be called from the main thread.");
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
        sj9 sj9Var = (sj9) this.c;
        sj9Var.getClass();
        ryh.e("Must be called from the main thread.");
        if (sj9Var.w()) {
            dcg dcgVar = new dcg(sj9Var);
            sj9.x(dcgVar);
            basePendingResult2 = dcgVar;
        } else {
            basePendingResult2 = sj9.t();
        }
        this.l = basePendingResult2;
        basePendingResult2.i(new fbi(this, (byte) 0));
    }

    public final long e() {
        v77 e = ((sj9) this.c).e();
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
