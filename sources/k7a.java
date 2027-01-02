// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k7a implements ks9 {
    public final ks9 a;
    public final int b;
    public long c;
    public final /* synthetic */ l7a d;

    public k7a(l7a l7aVar, ks9 ks9Var, int i) {
        this.d = l7aVar;
        this.a = ks9Var;
        this.b = i;
    }

    @Override // ks9
    public final Surface a() {
        return this.a.a();
    }

    @Override // ks9
    public final d93 b() {
        return this.a.b();
    }

    @Override // ks9
    public final int d() {
        return this.a.d();
    }

    @Override // ks9
    public final int e(Bitmap bitmap, ys2 ys2Var) {
        return this.a.e(bitmap, ys2Var.a());
    }

    @Override // ks9
    public final void f() {
        l7a l7aVar = this.d;
        AtomicInteger atomicInteger = l7aVar.k;
        atomicInteger.decrementAndGet();
        if (l7aVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            l7aVar.f.f(new j1a(this, (byte) 12));
        }
    }

    @Override // ks9
    public final boolean g() {
        ks9 ks9Var = this.a;
        d93 b = ks9Var.b();
        b.getClass();
        if (b.isEndOfStream()) {
            l7a l7aVar = this.d;
            l7aVar.k.decrementAndGet();
            if (!l7aVar.j()) {
                if (this.b == 1 && l7aVar.p) {
                    d7i.q(ks9Var.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (l7aVar.k.get() == 0) {
                    l7aVar.f.f(new j1a(this, (byte) 12));
                }
                return true;
            }
        }
        d7i.q(ks9Var.g());
        return true;
    }

    @Override // ks9
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
