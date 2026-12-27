// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class opa implements n9a {
    public final n9a a;
    public final int b;
    public long c;
    public final /* synthetic */ ppa d;

    public opa(ppa ppaVar, n9a n9aVar, int i) {
        this.d = ppaVar;
        this.a = n9aVar;
        this.b = i;
    }

    @Override // n9a
    public final Surface a() {
        return this.a.a();
    }

    @Override // n9a
    public final se3 b() {
        return this.a.b();
    }

    @Override // n9a
    public final int d() {
        return this.a.d();
    }

    @Override // n9a
    public final int e(Bitmap bitmap, ay2 ay2Var) {
        return this.a.e(bitmap, ay2Var.a());
    }

    @Override // n9a
    public final void f() {
        ppa ppaVar = this.d;
        AtomicInteger atomicInteger = ppaVar.k;
        atomicInteger.decrementAndGet();
        if (ppaVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            ppaVar.f.f(new xia(this, (byte) 11));
        }
    }

    @Override // n9a
    public final boolean g() {
        n9a n9aVar = this.a;
        se3 b = n9aVar.b();
        b.getClass();
        if (b.isEndOfStream()) {
            ppa ppaVar = this.d;
            ppaVar.k.decrementAndGet();
            if (!ppaVar.j()) {
                if (this.b == 1 && ppaVar.p) {
                    v2h.q(n9aVar.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (ppaVar.k.get() == 0) {
                    ppaVar.f.f(new xia(this, (byte) 11));
                }
                return true;
            }
        }
        v2h.q(n9aVar.g());
        return true;
    }

    @Override // n9a
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
