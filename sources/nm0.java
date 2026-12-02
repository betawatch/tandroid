// default package

import android.graphics.Color;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nm0 extends lm0 {
    public final /* synthetic */ stb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm0(stb stbVar, stb stbVar2) {
        super(stbVar);
        this.s = stbVar2;
    }

    @Override // lm0, yl0
    public final int V() {
        int a = a(this.c);
        stb stbVar = this.s;
        if (!xtb.g1(stbVar) || Color.alpha(xtb.v0(xtb.wa, stbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // lm0
    public final float b() {
        return xtb.g1(this.s) ? ol.O(1.0f) : this.r;
    }

    @Override // lm0
    public final float c() {
        return xtb.g1(this.s) ? ol.O(2.25f) : this.n;
    }

    @Override // lm0, yl0
    public final int m0() {
        stb stbVar = this.s;
        if (xtb.g1(stbVar)) {
            return xtb.v0(xtb.wa, stbVar);
        }
        return 0;
    }

    @Override // lm0, yl0
    public final float m1() {
        return ol.O(0.6f);
    }

    @Override // lm0, yl0
    public final int p1() {
        stb stbVar = this.s;
        if (xtb.g1(stbVar)) {
            return xtb.v0(xtb.ya, stbVar);
        }
        return 0;
    }

    @Override // lm0, yl0
    public final int v0() {
        int a = a(this.d);
        stb stbVar = this.s;
        if (!xtb.g1(stbVar) || Color.alpha(xtb.v0(xtb.wa, stbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // lm0, yl0
    public final int x1() {
        stb stbVar = this.s;
        return xtb.g1(stbVar) ? xtb.v0(xtb.xa, stbVar) : a(this.b);
    }
}
