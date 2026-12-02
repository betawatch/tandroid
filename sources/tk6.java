// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tk6 extends vi6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ vsa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk6(vk6 vk6Var, Context context, byte b) {
        super(vk6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = vk6Var;
                super(vk6Var.v0, context);
                break;
            default:
                this.f = vk6Var;
                break;
        }
    }

    @Override // vi6
    public final boolean a() {
        byte b = this.e;
        vsa vsaVar = this.f;
        switch (b) {
            case 0:
                return ((vk6) vsaVar).l0;
            case 1:
                return ((vk6) vsaVar).l0;
            default:
                return ((uj6) vsaVar).N;
        }
    }

    @Override // vi6
    public final boolean b() {
        byte b = this.e;
        vsa vsaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    vk6 vk6Var = (vk6) vsaVar;
                    if (vk6Var.b0 <= 0 || vk6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                vk6 vk6Var2 = (vk6) vsaVar;
                if (isClickable() && getVisibility() == 0 && !vk6Var2.g0) {
                    tk6 tk6Var = vk6Var2.w;
                    if ((tk6Var == null || tk6Var.getVisibility() == 8) && !vk6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    uj6 uj6Var = (uj6) vsaVar;
                    if (uj6Var.Q <= 0 || uj6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk6(uj6 uj6Var, Context context) {
        super(uj6Var.b0, context);
        this.e = (byte) 2;
        this.f = uj6Var;
    }
}
