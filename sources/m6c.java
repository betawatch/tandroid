// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m6c extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new m6c());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        n6c n6cVar = (n6c) view;
        boolean z2 = false;
        if (fdcVar.s) {
            n6cVar.e();
        } else {
            Object obj = fdcVar.H;
            if (obj == null) {
                if (fdcVar.C == -2) {
                    n6cVar.b(fdcVar.r, fdcVar.e);
                } else {
                    n6cVar.c((fdcVar.z & 1) != 0, fdcVar.r, fdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (fdcVar.J) {
                    n6cVar.a(fdcVar.y, (TLRPC.TL_forumTopic) obj, fdcVar.e);
                } else {
                    n6cVar.f((TLRPC.TL_forumTopic) obj, fdcVar.e);
                }
            }
        }
        if (tecVar != null && tecVar.k3 && n6cVar.F) {
            z2 = true;
        }
        n6cVar.setReorder(z2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new n6c(i, ysbVar, context);
    }
}
