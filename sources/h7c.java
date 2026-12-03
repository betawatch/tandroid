// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class h7c extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new h7c());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        i7c i7cVar = (i7c) view;
        boolean z2 = false;
        if (cecVar.s) {
            i7cVar.e();
        } else {
            Object obj = cecVar.H;
            if (obj == null) {
                if (cecVar.C == -2) {
                    i7cVar.b(cecVar.r, cecVar.e);
                } else {
                    i7cVar.c((cecVar.z & 1) != 0, cecVar.r, cecVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (cecVar.J) {
                    i7cVar.a(cecVar.y, (TLRPC.TL_forumTopic) obj, cecVar.e);
                } else {
                    i7cVar.f((TLRPC.TL_forumTopic) obj, cecVar.e);
                }
            }
        }
        if (qfcVar != null && qfcVar.k3 && i7cVar.F) {
            z2 = true;
        }
        i7cVar.setReorder(z2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new i7c(i, stbVar, context);
    }
}
