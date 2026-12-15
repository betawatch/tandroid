// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class ev0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, zu0 zu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j2));
            str = klc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j2));
            if (M0 == null) {
                str = "";
                chat = M0;
            } else {
                str = M0.title;
                chat = M0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(28.0f);
        int M2 = bm.M(28.0f);
        int i2 = vxb.Li;
        ShapeDrawable Z = vxb.Z(M, M2, vxb.v0(null, i2, false));
        tyb M3 = xyb.M(i2);
        frameLayout2.setBackground(Z);
        xyb.j(frameLayout2, Z, M3, null, null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((rxb) null);
        ad0Var.k(chat);
        mf0Var.g(chat, ad0Var);
        frameLayout2.addView(mf0Var, x2f.e(28, 28, 51));
        mf0 mf0Var2 = new mf0(activity);
        mf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.t9, false), PorterDuff.Mode.SRC_IN));
        mf0Var2.setAnimatedEmojiDrawable(qm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(mf0Var2, x2f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        sva svaVar = new sva(activity);
        xyb.W(svaVar, vxb.d5, null);
        svaVar.setTextSize(13);
        svaVar.setEllipsizeByGradient(true);
        svaVar.l(str, false);
        svaVar.setWidthWrapContent(true);
        frameLayout2.addView(svaVar, x2f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, x2f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = fi6.M0(2131752972, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        deVar.U = fi6.M0(j2 >= 0 ? 2131752973 : 2131752974, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.j(fi6.M0(2131745963, null), new cv0(zArr, i, j, j2, zu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
