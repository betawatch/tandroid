// default package

import android.graphics.Color;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bm0 extends zl0 {
    public final /* synthetic */ ysb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm0(ysb ysbVar, ysb ysbVar2) {
        super(ysbVar);
        this.s = ysbVar2;
    }

    @Override // zl0, ml0
    public final int V() {
        int a = a(this.c);
        ysb ysbVar = this.s;
        if (!ctb.g1(ysbVar) || Color.alpha(ctb.v0(ctb.wa, ysbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // zl0
    public final float b() {
        return ctb.g1(this.s) ? gl.O(1.0f) : this.r;
    }

    @Override // zl0
    public final float c() {
        return ctb.g1(this.s) ? gl.O(2.25f) : this.n;
    }

    @Override // zl0, ml0
    public final int g0() {
        ysb ysbVar = this.s;
        if (ctb.g1(ysbVar)) {
            return ctb.v0(ctb.wa, ysbVar);
        }
        return 0;
    }

    @Override // zl0, ml0
    public final float g1() {
        return gl.O(0.6f);
    }

    @Override // zl0, ml0
    public final int h1() {
        ysb ysbVar = this.s;
        if (ctb.g1(ysbVar)) {
            return ctb.v0(ctb.ya, ysbVar);
        }
        return 0;
    }

    @Override // zl0, ml0
    public final int r1() {
        ysb ysbVar = this.s;
        return ctb.g1(ysbVar) ? ctb.v0(ctb.xa, ysbVar) : a(this.b);
    }

    @Override // zl0, ml0
    public final int u0() {
        int a = a(this.d);
        ysb ysbVar = this.s;
        if (!ctb.g1(ysbVar) || Color.alpha(ctb.v0(ctb.wa, ysbVar)) == 0) {
            return a;
        }
        return 0;
    }
}
