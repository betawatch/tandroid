// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uz7 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new uz7());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        int i;
        ov6 ov6Var = (ov6) view;
        long j = zqcVar.y;
        ov6Var.setDelegate(new o22((rvc) zqcVar.H, j, (byte) 11));
        TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(j));
        ov6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? on6.M0(2131752282, null) : on6.H(',', "Subscribers", i), z);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.y == zqcVar2.y;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        ov6 ov6Var = new ov6(context, 6, 2, true, f6cVar);
        for (int i2 = 0; i2 < ov6Var.getChildCount(); i2++) {
            View childAt = ov6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && on6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = cm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(on6.a0 ? cm.M(2.7f) : -cm.M(2.7f));
                childAt.setBackground(j6c.c0(j6c.u0(j6c.c6, f6cVar), 1, -1));
            }
        }
        return ov6Var;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.y == zqcVar2.y;
    }

    @Override // yqc
    public final boolean f() {
        return true;
    }
}
