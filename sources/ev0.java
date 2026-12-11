// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class ev0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, zu0 zu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j2));
            str = rjc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j2));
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
        int M = am.M(28.0f);
        int M2 = am.M(28.0f);
        int i2 = jwb.Ri;
        ShapeDrawable c0 = jwb.c0(M, M2, jwb.x0(null, i2, false));
        dxb M3 = hxb.M(i2);
        frameLayout2.setBackground(c0);
        hxb.j(frameLayout2, c0, M3, null, null);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(am.M(28.0f));
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.k(chat);
        lf0Var.g(chat, zc0Var);
        frameLayout2.addView(lf0Var, b1f.e(28, 28, 51));
        lf0 lf0Var2 = new lf0(activity);
        lf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.z9, false), PorterDuff.Mode.SRC_IN));
        lf0Var2.setAnimatedEmojiDrawable(pm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(lf0Var2, b1f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        kua kuaVar = new kua(activity);
        hxb.W(kuaVar, jwb.j5, null);
        kuaVar.setTextSize(13);
        kuaVar.setEllipsizeByGradient(true);
        kuaVar.l(str, false);
        kuaVar.setWidthWrapContent(true);
        frameLayout2.addView(kuaVar, b1f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, b1f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = jh6.M0(2131752972, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M02;
        ceVar.U = jh6.M0(j2 >= 0 ? 2131752973 : 2131752974, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131745979, null), new cv0(zArr, i, j, j2, zu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
