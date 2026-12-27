// default package

import android.graphics.Color;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mo0 extends jo0 {
    public final /* synthetic */ krd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo0(krd krdVar, krd krdVar2) {
        super(krdVar);
        this.s = krdVar2;
    }

    @Override // jo0, wn0
    public final int E1() {
        krd krdVar = this.s;
        return ord.h1(krdVar) ? ord.u0(ord.ra, krdVar) : a(this.b);
    }

    @Override // jo0, wn0
    public final int G0() {
        int a = a(this.d);
        krd krdVar = this.s;
        if (!ord.h1(krdVar) || Color.alpha(ord.u0(ord.qa, krdVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // jo0
    public final float b() {
        return ord.h1(this.s) ? an.O(1.0f) : this.r;
    }

    @Override // jo0
    public final float c() {
        return ord.h1(this.s) ? an.O(2.25f) : this.n;
    }

    @Override // jo0, wn0
    public final int m0() {
        int a = a(this.c);
        krd krdVar = this.s;
        if (!ord.h1(krdVar) || Color.alpha(ord.u0(ord.qa, krdVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // jo0, wn0
    public final float o1() {
        return an.O(0.6f);
    }

    @Override // jo0, wn0
    public final int p1() {
        krd krdVar = this.s;
        if (ord.h1(krdVar)) {
            return ord.u0(ord.sa, krdVar);
        }
        return 0;
    }

    @Override // jo0, wn0
    public final int z0() {
        krd krdVar = this.s;
        if (ord.h1(krdVar)) {
            return ord.u0(ord.qa, krdVar);
        }
        return 0;
    }
}
