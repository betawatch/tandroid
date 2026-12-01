// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i6c extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new i6c());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        j6c j6cVar = (j6c) view;
        boolean z2 = false;
        if (fdcVar.s) {
            j6cVar.f();
        } else {
            Object obj = fdcVar.H;
            if (obj == null) {
                if (fdcVar.d == -2) {
                    j6cVar.c();
                } else {
                    j6cVar.d((fdcVar.z & 1) != 0, fdcVar.r, fdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = fdcVar.J;
                long j = fdcVar.y;
                if (z3) {
                    j6cVar.b(j, (TLRPC.TL_forumTopic) obj, fdcVar.e);
                } else {
                    j6cVar.g(j, (TLRPC.TL_forumTopic) obj, fdcVar.e);
                }
            }
        }
        j6cVar.M = azd.a(fdcVar.z, 8) ? gl.M(10.0f) : 0;
        if (tecVar != null && tecVar.k3 && j6cVar.s) {
            z2 = true;
        }
        j6cVar.setReorder(z2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new j6c(i, ysbVar, context);
    }
}
