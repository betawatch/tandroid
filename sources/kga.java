// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kga implements x0a {
    public final x0a a;
    public final int b;
    public long c;
    public final /* synthetic */ lga d;

    public kga(lga lgaVar, x0a x0aVar, int i) {
        this.d = lgaVar;
        this.a = x0aVar;
        this.b = i;
    }

    @Override // x0a
    public final Surface a() {
        return this.a.a();
    }

    @Override // x0a
    public final wb3 b() {
        return this.a.b();
    }

    @Override // x0a
    public final int d() {
        return this.a.d();
    }

    @Override // x0a
    public final int e(Bitmap bitmap, jv2 jv2Var) {
        return this.a.e(bitmap, jv2Var.a());
    }

    @Override // x0a
    public final void f() {
        lga lgaVar = this.d;
        AtomicInteger atomicInteger = lgaVar.k;
        atomicInteger.decrementAndGet();
        if (lgaVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            lgaVar.f.f(new i7a(this, (byte) 14));
        }
    }

    @Override // x0a
    public final boolean g() {
        x0a x0aVar = this.a;
        wb3 b = x0aVar.b();
        b.getClass();
        if (b.isEndOfStream()) {
            lga lgaVar = this.d;
            lgaVar.k.decrementAndGet();
            if (!lgaVar.j()) {
                if (this.b == 1 && lgaVar.p) {
                    evh.q(x0aVar.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (lgaVar.k.get() == 0) {
                    lgaVar.f.f(new i7a(this, (byte) 14));
                }
                return true;
            }
        }
        evh.q(x0aVar.g());
        return true;
    }

    @Override // x0a
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
