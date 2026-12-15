// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bod implements et2, sv3 {
    @Override // et2
    public final Object H(mo2 mo2Var) {
        return new m84(mo2Var.e(ym7.class));
    }

    @Override // sv3
    public final ae0 a(Context context, String str, rv3 rv3Var) {
        ae0 ae0Var = new ae0();
        int a = rv3Var.a(context, str, true);
        ae0Var.b = a;
        if (a != 0) {
            ae0Var.c = 1;
            return ae0Var;
        }
        int b = rv3Var.b(context, str);
        ae0Var.a = b;
        if (b != 0) {
            ae0Var.c = -1;
        }
        return ae0Var;
    }
}
