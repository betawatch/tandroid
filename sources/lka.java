// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lka extends rla {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lka(tla tlaVar, Context context, byte b) {
        super(tlaVar, context, 0, false);
        this.K = b;
        switch (b) {
            case 1:
                this.L = tlaVar;
                super(tlaVar, context, 0, true);
                break;
            default:
                this.L = tlaVar;
                break;
        }
    }

    @Override // rla, vb9
    public final void f() {
        byte b = this.K;
        boolean z = false;
        Object obj = this.L;
        switch (b) {
            case 0:
                super.f();
                tla tlaVar = (tla) obj;
                wka R = tlaVar.R(8);
                if (R != null) {
                    l32 l32Var = R.r;
                    l8b l8bVar = this.s;
                    if (l8bVar != null && (l8bVar.k() || (tlaVar.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    l32Var.e(z, true);
                    break;
                }
                break;
            case 1:
                super.f();
                tla tlaVar2 = (tla) obj;
                wka R2 = tlaVar2.R(9);
                if (R2 != null) {
                    l32 l32Var2 = R2.r;
                    l8b l8bVar2 = this.s;
                    if (l8bVar2 != null && (l8bVar2.k() || (tlaVar2.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    l32Var2.e(z, true);
                    break;
                }
                break;
            default:
                super.f();
                sla slaVar = (sla) obj;
                tla tlaVar3 = slaVar.d;
                int i = slaVar.a;
                int[] iArr = tla.i2;
                wka R3 = tlaVar3.R(i);
                if (R3 != null) {
                    l32 l32Var3 = R3.r;
                    l8b l8bVar3 = this.s;
                    if (l8bVar3 != null && (l8bVar3.k() || (tlaVar3.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    l32Var3.e(z, true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lka(sla slaVar, Context context, int i) {
        super(slaVar.d, context, i, false);
        this.K = (byte) 2;
        this.L = slaVar;
    }
}
