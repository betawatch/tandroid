// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gn7 extends g61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ rz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gn7(rz0 rz0Var, Context context, nvb nvbVar, byte b) {
        super(nvbVar, context, true);
        this.m0 = b;
        this.n0 = rz0Var;
    }

    @Override // g61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        rz0 rz0Var = this.n0;
        switch (b) {
            case 0:
                in7 in7Var = (in7) rz0Var;
                z = in7Var.e2 == 0.0f;
                in7Var.e2 = f;
                if (z) {
                    in7Var.f2 = new oi2(in7Var, (byte) 2);
                    in7Var.U0(false);
                    break;
                }
                break;
            default:
                pjc pjcVar = (pjc) rz0Var;
                z = pjcVar.j2 == 0.0f;
                pjcVar.j2 = f;
                if (z) {
                    pjcVar.k2 = new oi2(pjcVar, (byte) 4);
                    pjcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
