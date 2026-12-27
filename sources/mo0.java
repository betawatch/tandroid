// default package

import android.graphics.Color;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mo0 extends jo0 {
    public final /* synthetic */ bqd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo0(bqd bqdVar, bqd bqdVar2) {
        super(bqdVar);
        this.s = bqdVar2;
    }

    @Override // jo0, wn0
    public final int D1() {
        bqd bqdVar = this.s;
        return fqd.h1(bqdVar) ? fqd.u0(fqd.ra, bqdVar) : a(this.b);
    }

    @Override // jo0, wn0
    public final int F0() {
        int a = a(this.d);
        bqd bqdVar = this.s;
        if (!fqd.h1(bqdVar) || Color.alpha(fqd.u0(fqd.qa, bqdVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // jo0
    public final float b() {
        return fqd.h1(this.s) ? an.O(1.0f) : this.r;
    }

    @Override // jo0
    public final float c() {
        return fqd.h1(this.s) ? an.O(2.25f) : this.n;
    }

    @Override // jo0, wn0
    public final int l0() {
        int a = a(this.c);
        bqd bqdVar = this.s;
        if (!fqd.h1(bqdVar) || Color.alpha(fqd.u0(fqd.qa, bqdVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // jo0, wn0
    public final float n1() {
        return an.O(0.6f);
    }

    @Override // jo0, wn0
    public final int o1() {
        bqd bqdVar = this.s;
        if (fqd.h1(bqdVar)) {
            return fqd.u0(fqd.sa, bqdVar);
        }
        return 0;
    }

    @Override // jo0, wn0
    public final int y0() {
        bqd bqdVar = this.s;
        if (fqd.h1(bqdVar)) {
            return fqd.u0(fqd.qa, bqdVar);
        }
        return 0;
    }
}
