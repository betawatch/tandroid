// default package

import android.graphics.Color;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class po0 extends mo0 {
    public final /* synthetic */ z6c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po0(z6c z6cVar, z6c z6cVar2) {
        super(z6cVar);
        this.s = z6cVar2;
    }

    @Override // mo0, zn0
    public final int A1() {
        z6c z6cVar = this.s;
        return d7c.h1(z6cVar) ? d7c.u0(d7c.ra, z6cVar) : a(this.b);
    }

    @Override // mo0, zn0
    public final int E0() {
        int a = a(this.d);
        z6c z6cVar = this.s;
        if (!d7c.h1(z6cVar) || Color.alpha(d7c.u0(d7c.qa, z6cVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // mo0
    public final float b() {
        return d7c.h1(this.s) ? cn.O(1.0f) : this.r;
    }

    @Override // mo0
    public final float c() {
        return d7c.h1(this.s) ? cn.O(2.25f) : this.n;
    }

    @Override // mo0, zn0
    public final int j0() {
        int a = a(this.c);
        z6c z6cVar = this.s;
        if (!d7c.h1(z6cVar) || Color.alpha(d7c.u0(d7c.qa, z6cVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // mo0, zn0
    public final float k1() {
        return cn.O(0.6f);
    }

    @Override // mo0, zn0
    public final int l1() {
        z6c z6cVar = this.s;
        if (d7c.h1(z6cVar)) {
            return d7c.u0(d7c.sa, z6cVar);
        }
        return 0;
    }

    @Override // mo0, zn0
    public final int x0() {
        z6c z6cVar = this.s;
        if (d7c.h1(z6cVar)) {
            return d7c.u0(d7c.qa, z6cVar);
        }
        return 0;
    }
}
