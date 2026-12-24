// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class rw0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, mw0 mw0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j2));
            str = uwc.l(a2);
            chat = a2;
        } else {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j2));
            if (N0 == null) {
                str = "";
                chat = N0;
            } else {
                str = N0.title;
                chat = N0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = cn.M(28.0f);
        int M2 = cn.M(28.0f);
        int i2 = l8c.Li;
        ShapeDrawable a0 = l8c.a0(M, M2, l8c.v0(null, i2, false));
        j9c M3 = n9c.M(i2);
        frameLayout2.setBackground(a0);
        n9c.j(frameLayout2, a0, M3, null, null);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        le0 le0Var = new le0((h8c) null);
        le0Var.k(chat);
        yg0Var.g(chat, le0Var);
        frameLayout2.addView(yg0Var, mgf.e(28, 28, 51));
        yg0 yg0Var2 = new yg0(activity);
        yg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.t9, false), PorterDuff.Mode.SRC_IN));
        yg0Var2.setAnimatedEmojiDrawable(rn.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(yg0Var2, mgf.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        p5b p5bVar = new p5b(activity);
        n9c.W(p5bVar, l8c.d5, null);
        p5bVar.setTextSize(13);
        p5bVar.setEllipsizeByGradient(true);
        p5bVar.l(str, false);
        p5bVar.setWidthWrapContent(true);
        frameLayout2.addView(p5bVar, mgf.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, mgf.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = xo6.M0(2131752940, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(j2 >= 0 ? 2131752941 : 2131752942, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131745882, null), new pw0(zArr, i, j, j2, mw0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
