// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rr7 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new rr7());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        int i;
        wn6 wn6Var = (wn6) view;
        long j = rfcVar.y;
        wn6Var.setDelegate(new h12((yjc) rfcVar.H, j, (byte) 10));
        TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(j));
        wn6Var.c(M0, M0 != null ? M0.title : "", (M0 == null || (i = M0.participants_count) <= 0) ? ag6.M0(2131752280, null) : ag6.H(',', "Subscribers", i), z);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.y == rfcVar2.y;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        wn6 wn6Var = new wn6(context, 6, 2, true, hvbVar);
        for (int i2 = 0; i2 < wn6Var.getChildCount(); i2++) {
            View childAt = wn6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && ag6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = pl.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(ag6.a0 ? pl.M(2.7f) : -pl.M(2.7f));
                childAt.setBackground(lvb.f0(lvb.v0(lvb.i6, hvbVar), 1, -1));
            }
        }
        return wn6Var;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.y == rfcVar2.y;
    }

    @Override // qfc
    public final boolean f() {
        return true;
    }
}
