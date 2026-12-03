// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class d7c extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new d7c());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        e7c e7cVar = (e7c) view;
        boolean z2 = false;
        if (cecVar.s) {
            e7cVar.f();
        } else {
            Object obj = cecVar.H;
            if (obj == null) {
                if (cecVar.d == -2) {
                    e7cVar.c();
                } else {
                    e7cVar.d((cecVar.z & 1) != 0, cecVar.r, cecVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = cecVar.J;
                long j = cecVar.y;
                if (z3) {
                    e7cVar.b(j, (TLRPC.TL_forumTopic) obj, cecVar.e);
                } else {
                    e7cVar.g(j, (TLRPC.TL_forumTopic) obj, cecVar.e);
                }
            }
        }
        e7cVar.M = a0e.a(cecVar.z, 8) ? pl.M(10.0f) : 0;
        if (qfcVar != null && qfcVar.k3 && e7cVar.s) {
            z2 = true;
        }
        e7cVar.setReorder(z2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new e7c(i, stbVar, context);
    }
}
