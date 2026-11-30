// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bj6 extends dh6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ xqa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj6(dj6 dj6Var, Context context, byte b) {
        super(dj6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = dj6Var;
                super(dj6Var.v0, context);
                break;
            default:
                this.f = dj6Var;
                break;
        }
    }

    @Override // dh6
    public final boolean a() {
        byte b = this.e;
        xqa xqaVar = this.f;
        switch (b) {
            case 0:
                return ((dj6) xqaVar).l0;
            case 1:
                return ((dj6) xqaVar).l0;
            default:
                return ((ci6) xqaVar).N;
        }
    }

    @Override // dh6
    public final boolean b() {
        byte b = this.e;
        xqa xqaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    dj6 dj6Var = (dj6) xqaVar;
                    if (dj6Var.b0 <= 0 || dj6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                dj6 dj6Var2 = (dj6) xqaVar;
                if (isClickable() && getVisibility() == 0 && !dj6Var2.g0) {
                    bj6 bj6Var = dj6Var2.w;
                    if ((bj6Var == null || bj6Var.getVisibility() == 8) && !dj6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    ci6 ci6Var = (ci6) xqaVar;
                    if (ci6Var.Q <= 0 || ci6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj6(ci6 ci6Var, Context context) {
        super(ci6Var.b0, context);
        this.e = (byte) 2;
        this.f = ci6Var;
    }
}
