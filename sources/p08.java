// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p08 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new p08());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        int i;
        qw6 qw6Var = (qw6) view;
        long j = zaeVar.y;
        qw6Var.setDelegate(new d32((xfe) zaeVar.H, j, (byte) 10));
        TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(j));
        qw6Var.c(O0, O0 != null ? O0.title : "", (O0 == null || (i = O0.participants_count) <= 0) ? oo6.M0(2131752247, null) : oo6.H(',', "Subscribers", i), z);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.y == zaeVar2.y;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        qw6 qw6Var = new qw6(6, 2, bqdVar, context, true);
        for (int i2 = 0; i2 < qw6Var.getChildCount(); i2++) {
            View childAt = qw6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && oo6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = an.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(oo6.a0 ? an.M(2.7f) : -an.M(2.7f));
                childAt.setBackground(fqd.d0(fqd.u0(fqd.c6, bqdVar), 1, -1));
            }
        }
        return qw6Var;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.y == zaeVar2.y;
    }

    @Override // yae
    public final boolean f() {
        return true;
    }
}
