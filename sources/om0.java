// default package

import android.graphics.Color;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class om0 extends mm0 {
    public final /* synthetic */ hvb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om0(hvb hvbVar, hvb hvbVar2) {
        super(hvbVar);
        this.s = hvbVar2;
    }

    @Override // mm0, zl0
    public final int V() {
        int a = a(this.c);
        hvb hvbVar = this.s;
        if (!lvb.g1(hvbVar) || Color.alpha(lvb.v0(lvb.wa, hvbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // mm0
    public final float b() {
        return lvb.g1(this.s) ? pl.O(1.0f) : this.r;
    }

    @Override // mm0
    public final float c() {
        return lvb.g1(this.s) ? pl.O(2.25f) : this.n;
    }

    @Override // mm0, zl0
    public final int m0() {
        hvb hvbVar = this.s;
        if (lvb.g1(hvbVar)) {
            return lvb.v0(lvb.wa, hvbVar);
        }
        return 0;
    }

    @Override // mm0, zl0
    public final float n1() {
        return pl.O(0.6f);
    }

    @Override // mm0, zl0
    public final int q1() {
        hvb hvbVar = this.s;
        if (lvb.g1(hvbVar)) {
            return lvb.v0(lvb.ya, hvbVar);
        }
        return 0;
    }

    @Override // mm0, zl0
    public final int t1() {
        hvb hvbVar = this.s;
        return lvb.g1(hvbVar) ? lvb.v0(lvb.xa, hvbVar) : a(this.b);
    }

    @Override // mm0, zl0
    public final int w0() {
        int a = a(this.d);
        hvb hvbVar = this.s;
        if (!lvb.g1(hvbVar) || Color.alpha(lvb.v0(lvb.wa, hvbVar)) == 0) {
            return a;
        }
        return 0;
    }
}
