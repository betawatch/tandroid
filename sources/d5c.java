// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d5c extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new d5c());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        e5c e5cVar = (e5c) view;
        boolean z2 = false;
        if (accVar.s) {
            e5cVar.f();
        } else {
            Object obj = accVar.H;
            if (obj == null) {
                if (accVar.d == -2) {
                    e5cVar.c();
                } else {
                    e5cVar.d((accVar.z & 1) != 0, accVar.r, accVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = accVar.J;
                long j = accVar.y;
                if (z3) {
                    e5cVar.b(j, (TLRPC.TL_forumTopic) obj, accVar.e);
                } else {
                    e5cVar.g(j, (TLRPC.TL_forumTopic) obj, accVar.e);
                }
            }
        }
        e5cVar.M = uxd.a(accVar.z, 8) ? hl.M(10.0f) : 0;
        if (odcVar != null && odcVar.k3 && e5cVar.s) {
            z2 = true;
        }
        e5cVar.setReorder(z2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new e5c(i, trbVar, context);
    }
}
