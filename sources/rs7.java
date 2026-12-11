// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rs7 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new rs7());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        int i;
        ip6 ip6Var = (ip6) view;
        long j = ggcVar.y;
        ip6Var.setDelegate(new m12((qkc) ggcVar.H, j, (byte) 10));
        TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(j));
        ip6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? jh6.M0(2131752282, null) : jh6.H(',', "Subscribers", i), z);
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.y == ggcVar2.y;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        ip6 ip6Var = new ip6(context, 6, 2, true, ewbVar);
        for (int i2 = 0; i2 < ip6Var.getChildCount(); i2++) {
            View childAt = ip6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && jh6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = am.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(jh6.a0 ? am.M(2.7f) : -am.M(2.7f));
                childAt.setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 1, -1));
            }
        }
        return ip6Var;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.y == ggcVar2.y;
    }

    @Override // fgc
    public final boolean f() {
        return true;
    }
}
