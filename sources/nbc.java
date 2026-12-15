// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nbc extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new nbc());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        obc obcVar = (obc) view;
        boolean z2 = false;
        if (iicVar.s) {
            obcVar.f();
        } else {
            Object obj = iicVar.H;
            if (obj == null) {
                if (iicVar.d == -2) {
                    obcVar.c();
                } else {
                    obcVar.d((iicVar.z & 1) != 0, iicVar.r, iicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z3 = iicVar.J;
                long j = iicVar.y;
                if (z3) {
                    obcVar.b(j, (TLRPC.TL_forumTopic) obj, iicVar.e);
                } else {
                    obcVar.g(j, (TLRPC.TL_forumTopic) obj, iicVar.e);
                }
            }
        }
        obcVar.M = l4e.a(iicVar.z, 8) ? bm.M(10.0f) : 0;
        if (yjcVar != null && yjcVar.l3 && obcVar.s) {
            z2 = true;
        }
        obcVar.setReorder(z2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new obc(i, aybVar, context);
    }
}
