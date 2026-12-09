// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class et7 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new et7());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        int i;
        jp6 jp6Var = (jp6) view;
        long j = sgcVar.y;
        jp6Var.setDelegate(new q12((zkc) sgcVar.H, j, (byte) 10));
        TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(j));
        jp6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? kh6.M0(2131752281, null) : kh6.H(',', "Subscribers", i), z);
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.y == sgcVar2.y;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        jp6 jp6Var = new jp6(context, 6, 2, true, iwbVar);
        for (int i2 = 0; i2 < jp6Var.getChildCount(); i2++) {
            View childAt = jp6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && kh6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(kh6.a0 ? bm.M(2.7f) : -bm.M(2.7f));
                childAt.setBackground(nwb.f0(nwb.w0(nwb.i6, iwbVar), 1, -1));
            }
        }
        return jp6Var;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.y == sgcVar2.y;
    }

    @Override // rgc
    public final boolean f() {
        return true;
    }
}
