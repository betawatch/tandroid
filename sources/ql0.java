// default package

import android.graphics.Color;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ql0 extends ol0 {
    public final /* synthetic */ trb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql0(trb trbVar, trb trbVar2) {
        super(trbVar);
        this.s = trbVar2;
    }

    @Override // ol0, bl0
    public final int X() {
        int a = a(this.c);
        trb trbVar = this.s;
        if (!xrb.g1(trbVar) || Color.alpha(xrb.v0(xrb.wa, trbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // ol0
    public final float b() {
        return xrb.g1(this.s) ? hl.O(1.0f) : this.r;
    }

    @Override // ol0
    public final float c() {
        return xrb.g1(this.s) ? hl.O(2.25f) : this.n;
    }

    @Override // ol0, bl0
    public final float m1() {
        return hl.O(0.6f);
    }

    @Override // ol0, bl0
    public final int p0() {
        trb trbVar = this.s;
        if (xrb.g1(trbVar)) {
            return xrb.v0(xrb.wa, trbVar);
        }
        return 0;
    }

    @Override // ol0, bl0
    public final int p1() {
        trb trbVar = this.s;
        if (xrb.g1(trbVar)) {
            return xrb.v0(xrb.ya, trbVar);
        }
        return 0;
    }

    @Override // ol0, bl0
    public final int x0() {
        int a = a(this.d);
        trb trbVar = this.s;
        if (!xrb.g1(trbVar) || Color.alpha(xrb.v0(xrb.wa, trbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // ol0, bl0
    public final int x1() {
        trb trbVar = this.s;
        return xrb.g1(trbVar) ? xrb.v0(xrb.xa, trbVar) : a(this.b);
    }
}
