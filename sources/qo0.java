// default package

import android.graphics.Color;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qo0 extends no0 {
    public final /* synthetic */ h8c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo0(h8c h8cVar, h8c h8cVar2) {
        super(h8cVar);
        this.s = h8cVar2;
    }

    @Override // no0, ao0
    public final int B1() {
        h8c h8cVar = this.s;
        return l8c.h1(h8cVar) ? l8c.u0(l8c.ra, h8cVar) : a(this.b);
    }

    @Override // no0, ao0
    public final int F0() {
        int a = a(this.d);
        h8c h8cVar = this.s;
        if (!l8c.h1(h8cVar) || Color.alpha(l8c.u0(l8c.qa, h8cVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // no0
    public final float b() {
        return l8c.h1(this.s) ? cn.O(1.0f) : this.r;
    }

    @Override // no0
    public final float c() {
        return l8c.h1(this.s) ? cn.O(2.25f) : this.n;
    }

    @Override // no0, ao0
    public final int k0() {
        int a = a(this.c);
        h8c h8cVar = this.s;
        if (!l8c.h1(h8cVar) || Color.alpha(l8c.u0(l8c.qa, h8cVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // no0, ao0
    public final float l1() {
        return cn.O(0.6f);
    }

    @Override // no0, ao0
    public final int m1() {
        h8c h8cVar = this.s;
        if (l8c.h1(h8cVar)) {
            return l8c.u0(l8c.sa, h8cVar);
        }
        return 0;
    }

    @Override // no0, ao0
    public final int y0() {
        h8c h8cVar = this.s;
        if (l8c.h1(h8cVar)) {
            return l8c.u0(l8c.qa, h8cVar);
        }
        return 0;
    }
}
