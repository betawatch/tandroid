// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
