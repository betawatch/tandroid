// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class h26 extends cz3 {
    public final /* synthetic */ t26 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h26(t26 t26Var, Context context, u16 u16Var) {
        super(u16Var, context, false, false);
        this.z1 = t26Var;
    }

    @Override // cz3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        fd1 fd1Var = this.z1.T1;
        return fd1Var != null && fd1Var.c();
    }
}
