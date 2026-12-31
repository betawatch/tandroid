// default package

import android.graphics.Color;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kn0 extends hn0 {
    public final /* synthetic */ wue s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn0(wue wueVar, wue wueVar2) {
        super(wueVar);
        this.s = wueVar2;
    }

    @Override // hn0, um0
    public final int C0() {
        int a = a(this.d);
        wue wueVar = this.s;
        if (!ave.h1(wueVar) || Color.alpha(ave.u0(ave.qa, wueVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // hn0, um0
    public final int a0() {
        int a = a(this.c);
        wue wueVar = this.s;
        if (!ave.h1(wueVar) || Color.alpha(ave.u0(ave.qa, wueVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // hn0
    public final float b() {
        return ave.h1(this.s) ? pm.O(1.0f) : this.r;
    }

    @Override // hn0
    public final float c() {
        return ave.h1(this.s) ? pm.O(2.25f) : this.n;
    }

    @Override // hn0, um0
    public final float c1() {
        return pm.O(0.6f);
    }

    @Override // hn0, um0
    public final int f1() {
        wue wueVar = this.s;
        if (ave.h1(wueVar)) {
            return ave.u0(ave.sa, wueVar);
        }
        return 0;
    }

    @Override // hn0, um0
    public final int o1() {
        wue wueVar = this.s;
        return ave.h1(wueVar) ? ave.u0(ave.ra, wueVar) : a(this.b);
    }

    @Override // hn0, um0
    public final int y0() {
        wue wueVar = this.s;
        if (ave.h1(wueVar)) {
            return ave.u0(ave.qa, wueVar);
        }
        return 0;
    }
}
