// default package

import android.graphics.Color;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class om0 extends mm0 {
    public final /* synthetic */ stb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om0(stb stbVar, stb stbVar2) {
        super(stbVar);
        this.s = stbVar2;
    }

    @Override // mm0, zl0
    public final int V() {
        int a = a(this.c);
        stb stbVar = this.s;
        if (!wtb.g1(stbVar) || Color.alpha(wtb.v0(wtb.wa, stbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // mm0
    public final float b() {
        return wtb.g1(this.s) ? pl.O(1.0f) : this.r;
    }

    @Override // mm0
    public final float c() {
        return wtb.g1(this.s) ? pl.O(2.25f) : this.n;
    }

    @Override // mm0, zl0
    public final int m0() {
        stb stbVar = this.s;
        if (wtb.g1(stbVar)) {
            return wtb.v0(wtb.wa, stbVar);
        }
        return 0;
    }

    @Override // mm0, zl0
    public final float m1() {
        return pl.O(0.6f);
    }

    @Override // mm0, zl0
    public final int p1() {
        stb stbVar = this.s;
        if (wtb.g1(stbVar)) {
            return wtb.v0(wtb.ya, stbVar);
        }
        return 0;
    }

    @Override // mm0, zl0
    public final int v0() {
        int a = a(this.d);
        stb stbVar = this.s;
        if (!wtb.g1(stbVar) || Color.alpha(wtb.v0(wtb.wa, stbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // mm0, zl0
    public final int x1() {
        stb stbVar = this.s;
        return wtb.g1(stbVar) ? wtb.v0(wtb.xa, stbVar) : a(this.b);
    }
}
