// default package

import android.graphics.Color;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qm0 extends om0 {
    public final /* synthetic */ wqb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm0(wqb wqbVar, wqb wqbVar2) {
        super(wqbVar);
        this.s = wqbVar2;
    }

    @Override // om0, bm0
    public final int X() {
        int a = a(this.c);
        wqb wqbVar = this.s;
        if (!brb.g1(wqbVar) || Color.alpha(brb.v0(brb.wa, wqbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // om0
    public final float b() {
        return brb.g1(this.s) ? hm.N(1.0f) : this.r;
    }

    @Override // om0
    public final float c() {
        return brb.g1(this.s) ? hm.N(2.25f) : this.n;
    }

    @Override // om0, bm0
    public final float m1() {
        return hm.N(0.6f);
    }

    @Override // om0, bm0
    public final int p0() {
        wqb wqbVar = this.s;
        if (brb.g1(wqbVar)) {
            return brb.v0(brb.wa, wqbVar);
        }
        return 0;
    }

    @Override // om0, bm0
    public final int p1() {
        wqb wqbVar = this.s;
        if (brb.g1(wqbVar)) {
            return brb.v0(brb.ya, wqbVar);
        }
        return 0;
    }

    @Override // om0, bm0
    public final int x0() {
        int a = a(this.d);
        wqb wqbVar = this.s;
        if (!brb.g1(wqbVar) || Color.alpha(brb.v0(brb.wa, wqbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // om0, bm0
    public final int x1() {
        wqb wqbVar = this.s;
        return brb.g1(wqbVar) ? brb.v0(brb.xa, wqbVar) : a(this.b);
    }
}
