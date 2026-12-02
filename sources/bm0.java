// default package

import android.graphics.Color;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bm0 extends zl0 {
    public final /* synthetic */ atb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm0(atb atbVar, atb atbVar2) {
        super(atbVar);
        this.s = atbVar2;
    }

    @Override // zl0, ml0
    public final int V() {
        int a = a(this.c);
        atb atbVar = this.s;
        if (!etb.g1(atbVar) || Color.alpha(etb.v0(etb.wa, atbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // zl0
    public final float b() {
        return etb.g1(this.s) ? gl.O(1.0f) : this.r;
    }

    @Override // zl0
    public final float c() {
        return etb.g1(this.s) ? gl.O(2.25f) : this.n;
    }

    @Override // zl0, ml0
    public final int g0() {
        atb atbVar = this.s;
        if (etb.g1(atbVar)) {
            return etb.v0(etb.wa, atbVar);
        }
        return 0;
    }

    @Override // zl0, ml0
    public final float g1() {
        return gl.O(0.6f);
    }

    @Override // zl0, ml0
    public final int h1() {
        atb atbVar = this.s;
        if (etb.g1(atbVar)) {
            return etb.v0(etb.ya, atbVar);
        }
        return 0;
    }

    @Override // zl0, ml0
    public final int r1() {
        atb atbVar = this.s;
        return etb.g1(atbVar) ? etb.v0(etb.xa, atbVar) : a(this.b);
    }

    @Override // zl0, ml0
    public final int u0() {
        int a = a(this.d);
        atb atbVar = this.s;
        if (!etb.g1(atbVar) || Color.alpha(etb.v0(etb.wa, atbVar)) == 0) {
            return a;
        }
        return 0;
    }
}
