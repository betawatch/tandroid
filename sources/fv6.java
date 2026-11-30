// default package

import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fv6 {
    public long b;
    public final dc9 c;
    public final qif f;
    public BasePendingResult k;
    public BasePendingResult l;
    public final Set m = DesugarCollections.synchronizedSet(new HashSet());
    public final mf6 a = new mf6("MediaQueue", null);
    public ArrayList d = new ArrayList();
    public final SparseIntArray e = new SparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayDeque h = new ArrayDeque(20);
    public final jb9 i = new jb9(Looper.getMainLooper(), (byte) 3);
    public final ex3 j = new ex3(this, 4);

    public fv6(dc9 dc9Var) {
        this.c = dc9Var;
        dc9Var.p(new pif(this, (byte) 1));
        this.f = new qif(this);
        this.b = d();
        c();
    }

    public static /* bridge */ /* synthetic */ void a(fv6 fv6Var) {
        SparseIntArray sparseIntArray = fv6Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < fv6Var.d.size(); i++) {
            sparseIntArray.put(((Integer) fv6Var.d.get(i)).intValue(), i);
        }
    }

    public final void b() {
        h();
        this.d.clear();
        this.e.clear();
        this.f.evictAll();
        this.g.clear();
        this.i.removeCallbacks(this.j);
        this.h.clear();
        BasePendingResult basePendingResult = this.l;
        if (basePendingResult != null) {
            basePendingResult.c();
            this.l = null;
        }
        BasePendingResult basePendingResult2 = this.k;
        if (basePendingResult2 != null) {
            basePendingResult2.c();
            this.k = null;
        }
        f();
        e();
    }

    public final void c() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        vye.e("Must be called from the main thread.");
        if (this.b == 0 || (basePendingResult = this.l) != null) {
            return;
        }
        if (basePendingResult != null) {
            basePendingResult.c();
            this.l = null;
        }
        BasePendingResult basePendingResult3 = this.k;
        if (basePendingResult3 != null) {
            basePendingResult3.c();
            this.k = null;
        }
        dc9 dc9Var = this.c;
        dc9Var.getClass();
        vye.e("Must be called from the main thread.");
        if (dc9Var.w()) {
            ndd nddVar = new ndd(dc9Var);
            dc9.x(nddVar);
            basePendingResult2 = nddVar;
        } else {
            basePendingResult2 = dc9.t();
        }
        this.l = basePendingResult2;
        basePendingResult2.i(new ycf(this, (byte) 0));
    }

    public final long d() {
        n17 e = this.c.e();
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

    public final void e() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void f() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void g() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void h() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }
}
