// default package

import android.graphics.Color;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nm0 extends lm0 {
    public final /* synthetic */ rtb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm0(rtb rtbVar, rtb rtbVar2) {
        super(rtbVar);
        this.s = rtbVar2;
    }

    @Override // lm0, yl0
    public final int V() {
        int a = a(this.c);
        rtb rtbVar = this.s;
        if (!wtb.g1(rtbVar) || Color.alpha(wtb.v0(wtb.wa, rtbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // lm0
    public final float b() {
        return wtb.g1(this.s) ? ol.O(1.0f) : this.r;
    }

    @Override // lm0
    public final float c() {
        return wtb.g1(this.s) ? ol.O(2.25f) : this.n;
    }

    @Override // lm0, yl0
    public final int m0() {
        rtb rtbVar = this.s;
        if (wtb.g1(rtbVar)) {
            return wtb.v0(wtb.wa, rtbVar);
        }
        return 0;
    }

    @Override // lm0, yl0
    public final float m1() {
        return ol.O(0.6f);
    }

    @Override // lm0, yl0
    public final int p1() {
        rtb rtbVar = this.s;
        if (wtb.g1(rtbVar)) {
            return wtb.v0(wtb.ya, rtbVar);
        }
        return 0;
    }

    @Override // lm0, yl0
    public final int v0() {
        int a = a(this.d);
        rtb rtbVar = this.s;
        if (!wtb.g1(rtbVar) || Color.alpha(wtb.v0(wtb.wa, rtbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // lm0, yl0
    public final int x1() {
        rtb rtbVar = this.s;
        return wtb.g1(rtbVar) ? wtb.v0(wtb.xa, rtbVar) : a(this.b);
    }
}
