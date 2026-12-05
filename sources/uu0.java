// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class uu0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, pu0 pu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j2));
            str = bjc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j2));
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
        int M = pl.M(28.0f);
        int M2 = pl.M(28.0f);
        int i2 = lvb.Ti;
        ShapeDrawable c0 = lvb.c0(M, M2, lvb.w0(null, i2, false));
        fwb M3 = jwb.M(i2);
        frameLayout2.setBackground(c0);
        jwb.j(frameLayout2, c0, M3, null, null);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(28.0f));
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(chat);
        bf0Var.g(chat, pc0Var);
        frameLayout2.addView(bf0Var, j0f.e(28, 28, 51));
        bf0 bf0Var2 = new bf0(activity);
        bf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.z9, false), PorterDuff.Mode.SRC_IN));
        bf0Var2.setAnimatedEmojiDrawable(em.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(bf0Var2, j0f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        gta gtaVar = new gta(activity);
        jwb.W(gtaVar, lvb.j5, null);
        gtaVar.setTextSize(13);
        gtaVar.setEllipsizeByGradient(true);
        gtaVar.l(str, false);
        gtaVar.setWidthWrapContent(true);
        frameLayout2.addView(gtaVar, j0f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, j0f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = ag6.M0(2131752970, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M02;
        qdVar.U = ag6.M0(j2 >= 0 ? 2131752971 : 2131752972, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        alertDialog$Builder.j(ag6.M0(2131745995, null), new su0(zArr, i, j, j2, pu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
