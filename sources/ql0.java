// default package

import android.graphics.Color;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ql0 extends ol0 {
    public final /* synthetic */ kqb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql0(kqb kqbVar, kqb kqbVar2) {
        super(kqbVar);
        this.s = kqbVar2;
    }

    @Override // ol0, bl0
    public final int X() {
        int a = a(this.c);
        kqb kqbVar = this.s;
        if (!pqb.g1(kqbVar) || Color.alpha(pqb.v0(pqb.wa, kqbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // ol0
    public final float b() {
        return pqb.g1(this.s) ? gl.O(1.0f) : this.r;
    }

    @Override // ol0
    public final float c() {
        return pqb.g1(this.s) ? gl.O(2.25f) : this.n;
    }

    @Override // ol0, bl0
    public final int m0() {
        kqb kqbVar = this.s;
        if (pqb.g1(kqbVar)) {
            return pqb.v0(pqb.wa, kqbVar);
        }
        return 0;
    }

    @Override // ol0, bl0
    public final float m1() {
        return gl.O(0.6f);
    }

    @Override // ol0, bl0
    public final int o1() {
        kqb kqbVar = this.s;
        if (pqb.g1(kqbVar)) {
            return pqb.v0(pqb.ya, kqbVar);
        }
        return 0;
    }

    @Override // ol0, bl0
    public final int x0() {
        int a = a(this.d);
        kqb kqbVar = this.s;
        if (!pqb.g1(kqbVar) || Color.alpha(pqb.v0(pqb.wa, kqbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // ol0, bl0
    public final int x1() {
        kqb kqbVar = this.s;
        return pqb.g1(kqbVar) ? pqb.v0(pqb.xa, kqbVar) : a(this.b);
    }
}
