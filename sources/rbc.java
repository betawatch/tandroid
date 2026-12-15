// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rbc extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new rbc());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        sbc sbcVar = (sbc) view;
        boolean z2 = false;
        if (iicVar.s) {
            sbcVar.e();
        } else {
            Object obj = iicVar.H;
            if (obj == null) {
                if (iicVar.C == -2) {
                    sbcVar.b(iicVar.r, iicVar.e);
                } else {
                    sbcVar.c((iicVar.z & 1) != 0, iicVar.r, iicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (iicVar.J) {
                    sbcVar.a(iicVar.y, (TLRPC.TL_forumTopic) obj, iicVar.e);
                } else {
                    sbcVar.f((TLRPC.TL_forumTopic) obj, iicVar.e);
                }
            }
        }
        if (yjcVar != null && yjcVar.l3 && sbcVar.F) {
            z2 = true;
        }
        sbcVar.setReorder(z2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new sbc(i, aybVar, context);
    }
}
