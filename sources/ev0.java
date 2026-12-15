// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class ev0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, zu0 zu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(j2));
            str = rlc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j2));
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
        int i2 = cyb.Li;
        ShapeDrawable Z = cyb.Z(M, M2, cyb.v0(null, i2, false));
        azb M3 = ezb.M(i2);
        frameLayout2.setBackground(Z);
        ezb.j(frameLayout2, Z, M3, null, null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.k(chat);
        mf0Var.g(chat, ad0Var);
        frameLayout2.addView(mf0Var, h3f.e(28, 28, 51));
        mf0 mf0Var2 = new mf0(activity);
        mf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(cyb.v0(null, cyb.t9, false), PorterDuff.Mode.SRC_IN));
        mf0Var2.setAnimatedEmojiDrawable(qm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(mf0Var2, h3f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        vva vvaVar = new vva(activity);
        ezb.W(vvaVar, cyb.d5, null);
        vvaVar.setTextSize(13);
        vvaVar.setEllipsizeByGradient(true);
        vvaVar.l(str, false);
        vvaVar.setWidthWrapContent(true);
        frameLayout2.addView(vvaVar, h3f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, h3f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = hi6.M0(2131752972, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        deVar.U = hi6.M0(j2 >= 0 ? 2131752973 : 2131752974, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.j(hi6.M0(2131745963, null), new cv0(zArr, i, j, j2, zu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
