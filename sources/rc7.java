// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rc7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;
    public final /* synthetic */ long o;
    public final /* synthetic */ int p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ int r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean t;

    public /* synthetic */ rc7(gg7 gg7Var, int i, int i2, long j, long j2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3) {
        this.b = gg7Var;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.g = i3;
        this.h = i4;
        this.i = i5;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = j3;
        this.p = i11;
        this.q = z;
        this.r = i12;
        this.s = z2;
        this.t = z3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        switch (this.a) {
            case 0:
                gg7 gg7Var = this.b;
                long j = this.e;
                long j2 = this.f;
                int i2 = this.c;
                int i3 = this.d;
                int i4 = this.g;
                int i5 = this.h;
                int i6 = this.i;
                int i7 = this.j;
                int i8 = this.k;
                int i9 = this.l;
                int i10 = this.m;
                int i11 = this.n;
                long j3 = this.o;
                int i12 = this.p;
                boolean z = this.q;
                int i13 = this.r;
                boolean z2 = this.s;
                boolean z3 = this.t;
                if (tLObject == null) {
                    if (jxbVar != null && "SHORTCUT_INVALID".equals(jxbVar.text)) {
                        gg7Var.Z3(new rnd(), 0, j, j2, i2, i3, i4, false, i5, i6, i7, i8, i9, i10, false, i11, j3, i12, z, i13, z2, z3, null);
                        break;
                    }
                } else {
                    pnd pndVar = (pnd) tLObject;
                    if (!(pndVar instanceof snd)) {
                        gg7Var.Z3(pndVar, pndVar.messages.size(), j, j2, i2, i3, i4, false, i5, i6, i7, i8, i9, i10, false, i11, j3, i12, z, i13, z2, z3, null);
                        break;
                    }
                }
                break;
            default:
                if (tLObject != null) {
                    pnd pndVar2 = (pnd) tLObject;
                    if (!(pndVar2 instanceof snd)) {
                        int i14 = this.d;
                        if (i14 == 0 || pndVar2.messages.isEmpty()) {
                            i = this.c;
                        } else {
                            i = ((fac) c50.g(1, pndVar2.messages)).id;
                            int size = pndVar2.messages.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    fac facVar = pndVar2.messages.get(size);
                                    if (facVar.date > i14) {
                                        i = facVar.id;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        this.b.Z3(pndVar2, pndVar2.messages.size(), this.e, this.f, this.g, i, i14, false, this.h, this.i, this.j, this.k, this.l, this.m, false, this.n, this.o, this.p, this.q, this.r, this.s, this.t, null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rc7(gg7 gg7Var, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j3, int i11, boolean z, int i12, boolean z2, boolean z3) {
        this.b = gg7Var;
        this.e = j;
        this.f = j2;
        this.c = i;
        this.d = i2;
        this.g = i3;
        this.h = i4;
        this.i = i5;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = j3;
        this.p = i11;
        this.q = z;
        this.r = i12;
        this.s = z2;
        this.t = z3;
    }
}
