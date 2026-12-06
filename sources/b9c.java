// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b9c extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new b9c());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        c9c c9cVar = (c9c) view;
        boolean z2 = false;
        if (yfcVar.s) {
            c9cVar.e();
        } else {
            Object obj = yfcVar.H;
            if (obj == null) {
                if (yfcVar.C == -2) {
                    c9cVar.b(yfcVar.r, yfcVar.e);
                } else {
                    c9cVar.c((yfcVar.z & 1) != 0, yfcVar.r, yfcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (yfcVar.J) {
                    c9cVar.a(yfcVar.y, (TLRPC.TL_forumTopic) obj, yfcVar.e);
                } else {
                    c9cVar.f((TLRPC.TL_forumTopic) obj, yfcVar.e);
                }
            }
        }
        if (mhcVar != null && mhcVar.l3 && c9cVar.F) {
            z2 = true;
        }
        c9cVar.setReorder(z2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new c9c(i, nvbVar, context);
    }
}
