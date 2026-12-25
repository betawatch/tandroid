// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class qw0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, lw0 lw0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j2));
            str = lvc.l(b2);
            chat = b2;
        } else {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j2));
            if (O0 == null) {
                str = "";
                chat = O0;
            } else {
                str = O0.title;
                chat = O0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = cn.M(28.0f);
        int M2 = cn.M(28.0f);
        int i2 = d7c.Li;
        ShapeDrawable a0 = d7c.a0(M, M2, d7c.v0(null, i2, false));
        b8c M3 = f8c.M(i2);
        frameLayout2.setBackground(a0);
        f8c.j(frameLayout2, a0, M3, null, null);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        le0 le0Var = new le0((z6c) null);
        le0Var.k(chat);
        yg0Var.g(chat, le0Var);
        frameLayout2.addView(yg0Var, eff.e(28, 28, 51));
        yg0 yg0Var2 = new yg0(activity);
        yg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.t9, false), PorterDuff.Mode.SRC_IN));
        yg0Var2.setAnimatedEmojiDrawable(rn.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(yg0Var2, eff.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        q4b q4bVar = new q4b(activity);
        f8c.W(q4bVar, d7c.d5, null);
        q4bVar.setTextSize(13);
        q4bVar.setEllipsizeByGradient(true);
        q4bVar.l(str, false);
        q4bVar.setWidthWrapContent(true);
        frameLayout2.addView(q4bVar, eff.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, eff.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = uo6.M0(2131752940, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(j2 >= 0 ? 2131752941 : 2131752942, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131745885, null), new ow0(zArr, i, j, j2, lw0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
