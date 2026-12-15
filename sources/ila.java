// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ila extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new ila());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        Object obj = gicVar.H;
        if (obj instanceof i19) {
            i19 i19Var = (i19) obj;
            ((kla) view).b(gicVar.m, i19Var.d, i19Var.e, z);
        } else if (obj instanceof xi7) {
            ((kla) view).a(gicVar.m, ((xi7) obj).b, true, z);
        }
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new kla(context);
    }
}
