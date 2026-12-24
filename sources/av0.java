// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class av0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, vu0 vu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j2));
            str = moc.l(Z1);
            chat = Z1;
        } else {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j2));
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
        int i2 = p0c.Li;
        ShapeDrawable a0 = p0c.a0(M, M2, p0c.v0(null, i2, false));
        n1c M3 = r1c.M(i2);
        frameLayout2.setBackground(a0);
        r1c.j(frameLayout2, a0, M3, null, null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(chat);
        mf0Var.g(chat, ad0Var);
        frameLayout2.addView(mf0Var, o6f.e(28, 28, 51));
        mf0 mf0Var2 = new mf0(activity);
        mf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.t9, false), PorterDuff.Mode.SRC_IN));
        mf0Var2.setAnimatedEmojiDrawable(qm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(mf0Var2, o6f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        xxa xxaVar = new xxa(activity);
        r1c.W(xxaVar, p0c.d5, null);
        xxaVar.setTextSize(13);
        xxaVar.setEllipsizeByGradient(true);
        xxaVar.l(str, false);
        xxaVar.setWidthWrapContent(true);
        frameLayout2.addView(xxaVar, o6f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, o6f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = wi6.M0(2131752972, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        deVar.U = wi6.M0(j2 >= 0 ? 2131752973 : 2131752974, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.j(wi6.M0(2131745913, null), new yu0(zArr, i, j, j2, vu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
