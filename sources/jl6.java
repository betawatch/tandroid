// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jl6 extends lj6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ qua f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl6(ll6 ll6Var, Context context, byte b) {
        super(ll6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = ll6Var;
                super(ll6Var.v0, context);
                break;
            default:
                this.f = ll6Var;
                break;
        }
    }

    @Override // lj6
    public final boolean a() {
        byte b = this.e;
        qua quaVar = this.f;
        switch (b) {
            case 0:
                return ((ll6) quaVar).l0;
            case 1:
                return ((ll6) quaVar).l0;
            default:
                return ((kk6) quaVar).N;
        }
    }

    @Override // lj6
    public final boolean b() {
        byte b = this.e;
        qua quaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    ll6 ll6Var = (ll6) quaVar;
                    if (ll6Var.b0 <= 0 || ll6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                ll6 ll6Var2 = (ll6) quaVar;
                if (isClickable() && getVisibility() == 0 && !ll6Var2.g0) {
                    jl6 jl6Var = ll6Var2.w;
                    if ((jl6Var == null || jl6Var.getVisibility() == 8) && !ll6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    kk6 kk6Var = (kk6) quaVar;
                    if (kk6Var.Q <= 0 || kk6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl6(kk6 kk6Var, Context context) {
        super(kk6Var.b0, context);
        this.e = (byte) 2;
        this.f = kk6Var;
    }
}
