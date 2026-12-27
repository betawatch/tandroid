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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k57 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f = new l57();
    public Object g = new o57();
    public Object h = Collections.EMPTY_LIST;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public k57() {
        uv4 uv4Var = r06.b;
        this.i = up9.e;
        this.l = new q57();
        this.m = t57.d;
        this.a = -9223372036854775807L;
    }

    public static /* bridge */ /* synthetic */ void b(k57 k57Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) k57Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) k57Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) k57Var.d).get(i)).intValue(), i);
        }
    }

    public final x57 a() {
        s57 s57Var;
        o57 o57Var = (o57) this.g;
        v2h.q(o57Var.b == null || o57Var.a != null);
        Uri uri = (Uri) this.e;
        if (uri != null) {
            String str = (String) this.c;
            o57 o57Var2 = (o57) this.g;
            s57Var = new s57(uri, str, o57Var2.a != null ? new p57(o57Var2) : null, (j57) this.j, (List) this.h, (String) this.d, (r06) this.i, this.a);
        } else {
            s57Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        l57 l57Var = (l57) this.f;
        l57Var.getClass();
        n57 n57Var = new n57(l57Var);
        q57 q57Var = (q57) this.l;
        q57Var.getClass();
        r57 r57Var = new r57(q57Var);
        f67 f67Var = (f67) this.k;
        if (f67Var == null) {
            f67Var = f67.M;
        }
        return new x57(str3, n57Var, s57Var, r57Var, f67Var, (t57) this.m);
    }

    public final void c() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((glh) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((mp9) this.i).removeCallbacks((t34) this.j);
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
        t2h.e("Must be called from the main thread.");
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
        gq9 gq9Var = (gq9) this.c;
        gq9Var.getClass();
        t2h.e("Must be called from the main thread.");
        if (gq9Var.w()) {
            ngf ngfVar = new ngf(gq9Var);
            gq9.x(ngfVar);
            basePendingResult2 = ngfVar;
        } else {
            basePendingResult2 = gq9.t();
        }
        this.l = basePendingResult2;
        basePendingResult2.i(new pfh(this, (byte) 0));
    }

    public final long e() {
        xc7 e = ((gq9) this.c).e();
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
