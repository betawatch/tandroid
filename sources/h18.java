// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h18 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new h18());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        int i;
        yw6 yw6Var = (yw6) view;
        long j = htcVar.y;
        yw6Var.setDelegate(new l32((dyc) htcVar.H, j, (byte) 11));
        TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(j));
        yw6Var.c(N0, N0 != null ? N0.title : "", (N0 == null || (i = N0.participants_count) <= 0) ? xo6.M0(2131752247, null) : xo6.H(',', "Subscribers", i), z);
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.y == htcVar2.y;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        yw6 yw6Var = new yw6(6, 2, h8cVar, context, true);
        for (int i2 = 0; i2 < yw6Var.getChildCount(); i2++) {
            View childAt = yw6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && xo6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = cn.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(xo6.a0 ? cn.M(2.7f) : -cn.M(2.7f));
                childAt.setBackground(l8c.d0(l8c.u0(l8c.c6, h8cVar), 1, -1));
            }
        }
        return yw6Var;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.y == htcVar2.y;
    }

    @Override // gtc
    public final boolean f() {
        return true;
    }
}
