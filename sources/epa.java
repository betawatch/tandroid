// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class epa implements g9a {
    public final g9a a;
    public final int b;
    public long c;
    public final /* synthetic */ fpa d;

    public epa(fpa fpaVar, g9a g9aVar, int i) {
        this.d = fpaVar;
        this.a = g9aVar;
        this.b = i;
    }

    @Override // g9a
    public final Surface a() {
        return this.a.a();
    }

    @Override // g9a
    public final xd3 b() {
        return this.a.b();
    }

    @Override // g9a
    public final int d() {
        return this.a.d();
    }

    @Override // g9a
    public final int e(Bitmap bitmap, gx2 gx2Var) {
        return this.a.e(bitmap, gx2Var.a());
    }

    @Override // g9a
    public final void f() {
        fpa fpaVar = this.d;
        AtomicInteger atomicInteger = fpaVar.k;
        atomicInteger.decrementAndGet();
        if (fpaVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            fpaVar.f.f(new cla(this, (byte) 7));
        }
    }

    @Override // g9a
    public final boolean g() {
        g9a g9aVar = this.a;
        xd3 b = g9aVar.b();
        b.getClass();
        if (b.isEndOfStream()) {
            fpa fpaVar = this.d;
            fpaVar.k.decrementAndGet();
            if (!fpaVar.j()) {
                if (this.b == 1 && fpaVar.p) {
                    nif.q(g9aVar.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (fpaVar.k.get() == 0) {
                    fpaVar.f.f(new cla(this, (byte) 7));
                }
                return true;
            }
        }
        nif.q(g9aVar.g());
        return true;
    }

    @Override // g9a
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
