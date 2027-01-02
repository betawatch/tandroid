// default package

import android.graphics.Color;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hn0 extends en0 {
    public final /* synthetic */ ave s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn0(ave aveVar, ave aveVar2) {
        super(aveVar);
        this.s = aveVar2;
    }

    @Override // en0, rm0
    public final float R0() {
        return pm.O(0.6f);
    }

    @Override // en0, rm0
    public final int T() {
        int a = a(this.c);
        ave aveVar = this.s;
        if (!eve.h1(aveVar) || Color.alpha(eve.u0(eve.qa, aveVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // en0, rm0
    public final int a1() {
        ave aveVar = this.s;
        if (eve.h1(aveVar)) {
            return eve.u0(eve.sa, aveVar);
        }
        return 0;
    }

    @Override // en0
    public final float b() {
        return eve.h1(this.s) ? pm.O(1.0f) : this.r;
    }

    @Override // en0
    public final float c() {
        return eve.h1(this.s) ? pm.O(2.25f) : this.n;
    }

    @Override // en0, rm0
    public final int l0() {
        ave aveVar = this.s;
        if (eve.h1(aveVar)) {
            return eve.u0(eve.qa, aveVar);
        }
        return 0;
    }

    @Override // en0, rm0
    public final int r0() {
        int a = a(this.d);
        ave aveVar = this.s;
        if (!eve.h1(aveVar) || Color.alpha(eve.u0(eve.qa, aveVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // en0, rm0
    public final int w1() {
        ave aveVar = this.s;
        return eve.h1(aveVar) ? eve.u0(eve.ra, aveVar) : a(this.b);
    }
}
