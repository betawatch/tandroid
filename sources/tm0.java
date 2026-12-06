// default package

import android.graphics.Color;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tm0 extends rm0 {
    public final /* synthetic */ nvb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm0(nvb nvbVar, nvb nvbVar2) {
        super(nvbVar);
        this.s = nvbVar2;
    }

    @Override // rm0, dm0
    public final int D0() {
        int a = a(this.d);
        nvb nvbVar = this.s;
        if (!svb.i1(nvbVar) || Color.alpha(svb.w0(svb.wa, nvbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // rm0, dm0
    public final int D1() {
        nvb nvbVar = this.s;
        return svb.i1(nvbVar) ? svb.w0(svb.xa, nvbVar) : a(this.b);
    }

    @Override // rm0, dm0
    public final int U() {
        int a = a(this.c);
        nvb nvbVar = this.s;
        if (!svb.i1(nvbVar) || Color.alpha(svb.w0(svb.wa, nvbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // rm0, om0
    public final float h1() {
        return svb.i1(this.s) ? ul.O(2.25f) : this.n;
    }

    @Override // rm0, dm0
    public final float q1() {
        return ul.O(0.6f);
    }

    @Override // rm0, dm0
    public final int r1() {
        nvb nvbVar = this.s;
        if (svb.i1(nvbVar)) {
            return svb.w0(svb.ya, nvbVar);
        }
        return 0;
    }

    @Override // rm0, dm0
    public final int s0() {
        nvb nvbVar = this.s;
        if (svb.i1(nvbVar)) {
            return svb.w0(svb.wa, nvbVar);
        }
        return 0;
    }

    @Override // rm0, om0
    public final float u0() {
        return svb.i1(this.s) ? ul.O(1.0f) : this.r;
    }
}
