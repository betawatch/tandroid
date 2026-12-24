// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class do6 extends dm6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ uya f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do6(fo6 fo6Var, Context context, byte b) {
        super(fo6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = fo6Var;
                super(fo6Var.v0, context);
                break;
            default:
                this.f = fo6Var;
                break;
        }
    }

    @Override // dm6
    public final boolean a() {
        byte b = this.e;
        uya uyaVar = this.f;
        switch (b) {
            case 0:
                return ((fo6) uyaVar).l0;
            case 1:
                return ((fo6) uyaVar).l0;
            default:
                return ((cn6) uyaVar).N;
        }
    }

    @Override // dm6
    public final boolean b() {
        byte b = this.e;
        uya uyaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    fo6 fo6Var = (fo6) uyaVar;
                    if (fo6Var.b0 <= 0 || fo6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                fo6 fo6Var2 = (fo6) uyaVar;
                if (isClickable() && getVisibility() == 0 && !fo6Var2.g0) {
                    do6 do6Var = fo6Var2.w;
                    if ((do6Var == null || do6Var.getVisibility() == 8) && !fo6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    cn6 cn6Var = (cn6) uyaVar;
                    if (cn6Var.Q <= 0 || cn6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do6(cn6 cn6Var, Context context) {
        super(cn6Var.b0, context);
        this.e = (byte) 2;
        this.f = cn6Var;
    }
}
