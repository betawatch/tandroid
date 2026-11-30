// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h5c extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new h5c());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        i5c i5cVar = (i5c) view;
        boolean z2 = false;
        if (accVar.s) {
            i5cVar.e();
        } else {
            Object obj = accVar.H;
            if (obj == null) {
                if (accVar.C == -2) {
                    i5cVar.b(accVar.r, accVar.e);
                } else {
                    i5cVar.c((accVar.z & 1) != 0, accVar.r, accVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (accVar.J) {
                    i5cVar.a(accVar.y, (TLRPC.TL_forumTopic) obj, accVar.e);
                } else {
                    i5cVar.f((TLRPC.TL_forumTopic) obj, accVar.e);
                }
            }
        }
        if (odcVar != null && odcVar.k3 && i5cVar.F) {
            z2 = true;
        }
        i5cVar.setReorder(z2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new i5c(i, trbVar, context);
    }
}
